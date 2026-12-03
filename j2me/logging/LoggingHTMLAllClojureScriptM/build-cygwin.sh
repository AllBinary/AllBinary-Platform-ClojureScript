#!/usr/bin/env bash

# Checks the ClojureScript files the ClojureScript converter (the Clojure converter output, ns forms requiring JR) generated
# with the ClojureScript compiler (cljs.jar, run by a JDK) and planned_language_build/clojurescript/jcheck.clj: the hand
# written runtime (JR ported to JavaScript and the java.* classes), the dependencies (META-INF/clojurescript/src of their
# jars) and this project are compiled in one cljs.build.api build (:nodejs target, no optimizations). A warning of a file
# of this project fails it (an undeclared var, a missing var of a known namespace, a wrong argument count, ...; a class of
# an optional dependency, which Maven does not add transitively, is a missing class like Clojure and Jolt). Then node
# loads every namespace (a load error fails it) and runs every static initializer of this project.
# Tier 3: an exception a static initializer leaves is reported ("ClojureScript static initializer X left exception
# <class> (message)", every such line is echoed to the Maven log) and reset, not an error; the check fails when the final
# count line "ClojureScript static initializers run: N (K left an exception)" is missing. Compile errors still fail.
# Memory (every tool under 4 GB): the compiler JVM runs with -Xmx3g, node with --max-old-space-size=3072 (jcheck.clj).
# This project's sources are written to <output>/src.
# Arguments: source_dir output_dir object_dir dependency_dir runtime_dir compiler "flags" artifactId fail_on_error
# The compiler is cljs.jar (CLJS_JAR in the environment overrides it); the flags are extra java arguments. CLJS_NODE in the
# environment overrides the node executable (default C:/node/node.exe).

set -uo pipefail

export PATH="/usr/local/bin:/usr/bin:/bin:$PATH"

source_dir="$(cygpath -u "$1")"
output_dir="$(cygpath -u "$2")"
object_dir="$(cygpath -u "$3")"
dependency_dir="$(cygpath -u "$4")"
runtime_dir="$(cygpath -u "$5")"
compiler="$(cygpath -u "${CLJS_JAR:-$6}")"
read -r -a compiler_flags <<< "$7"
artifact="$8"
fail_on_error="${9:-true}"
node="${CLJS_NODE:-C:/node/node.exe}"
jcheck="G:/mnt/bc/mydev/work/allbinary_src/JavaAsXmlToLanguageLibraryM/planned_language_build/clojurescript/jcheck.clj"

if [ ! -d "$source_dir" ]; then
    echo "No ClojureScript sources: $source_dir"
    exit 0
fi

if [ ! -f "$compiler" ]; then
    echo "ClojureScript compiler not found: $compiler" >&2
    exit 1
fi

rm -rf "$output_dir" "$object_dir"
mkdir -p "$output_dir/src" "$object_dir"
cp -R "$source_dir/." "$output_dir/src/"
files="$(find "$source_dir" -type f -name '*.cljs' | wc -l)"
echo "ClojureScript files: $files"

# A deep project folder plus a deep package can pass the Windows 260 character path limit, so the check runs in a short
# temporary copy (the compiled JavaScript goes there too)
short_tree="$(mktemp -d /tmp/cljsXXXXXX)"
trap 'rm -rf "$short_tree"' EXIT
mkdir -p "$short_tree/runtime" "$short_tree/dependencies" "$short_tree/project" "$short_tree/out"
cp -R "$runtime_dir/." "$short_tree/runtime/"
if [ -d "$dependency_dir/src" ]; then
    cp -R "$dependency_dir/src/." "$short_tree/dependencies/"
fi
cp -R "$source_dir/." "$short_tree/project/"

# The runtime folder is on the class path for the JR macros (JR.clj). The compiled JavaScript goes to out/js relative to
# the working directory (the :nodejs main.js finds its files from the directory node runs in)
cd "$short_tree" || exit 1
output="$(java -Xss64m -Xmx3g "${compiler_flags[@]}" -cp "$(cygpath -w "$compiler");$(cygpath -w "$short_tree/runtime")" clojure.main "$jcheck" \
    "$(cygpath -w "$short_tree/runtime")" "$(cygpath -w "$short_tree/dependencies")" "$(cygpath -w "$short_tree/project")" \
    out "$node" 2>&1 < /dev/null)"
status=$?
# The Windows JVM writes CRLF lines
output="${output//$'\r'/}"
cd / || exit 1
echo "$output" | grep -E '^jcheck' | head -200
# Every exception a static initializer left (reported and reset, Tier 3) reaches the Maven log, then the count line
echo "$output" | grep -E '^ClojureScript static initializer .* left exception '
counted="$(echo "$output" | grep -E '^ClojureScript static initializers run: [0-9]+ \([0-9]+ left an exception\)$' | tail -1)"
echo "${counted:-ClojureScript static initializer count line missing}"
summary="$(echo "$output" | grep -E '^jcheck errors: ' | tail -1)"
if [ "$status" = "0" ] && [ "$summary" = "jcheck errors: 0" ] && [ -n "$counted" ]; then
    echo "ClojureScript checked: $artifact ($files files)"
    exit 0
fi
echo "$output" | grep -v -E '^jcheck' | head -30
echo "ClojureScript build failed: $artifact (exit $status)" >&2
if [ "$fail_on_error" = "true" ]; then
    exit 1
fi
exit 0
