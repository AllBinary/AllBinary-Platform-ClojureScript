#!/usr/bin/env bash

# Checks the ClojureScript files the ClojureScript converter (the Clojure converter output, ns forms requiring JR) generated
# with the ClojureScript compiler (cljs.jar, run by a JDK) and planned_language_build/clojurescript/jcheck.clj: the hand
# written runtime (JR ported to JavaScript and the java.* classes), the dependencies and this project are compiled in one
# cljs.build.api build (:nodejs target, no optimizations). A warning of a file of this project fails it (an undeclared var,
# a missing var of a known namespace, a wrong argument count, ...; a class of an optional dependency, which Maven does not
# add transitively, is a missing class like Clojure and Jolt). Then node loads every namespace (a load error fails it) and
# runs every static initializer of this project.
# Tier 3: an exception a static initializer leaves is reported ("ClojureScript static initializer X left exception
# <class> (message)", every such line is echoed to the Maven log) and reset, not an error.
# ClojureScript integration s1 (2026-12-25): the run check always runs and always fails the module (fail_on_error is
# ignored). node gets a random key; the last four non-empty lines of its output (jcheck.clj writes it to node.out) must be
# exactly the count line "ClojureScript static initializers run: N (K left an exception)", "jcheck init errors: 0", the
# coverage line "ClojureScript coverage: T namespaces, T loaded, N static initializers, N run" (every project namespace
# loaded, every initializer run) and the key line "ClojureScript static initializers key: <key>", with K = the reset lines
# and N = the project namespaces that have a static initializer (jcheck.clj counts their jclinit-state defs). A timeout
# fails it: jcheck.clj stops node after CLJS_NODE_TIMEOUT (default 1200 s), and the whole check runs under CLJS_RUN_TIMEOUT
# (default 1800 s).
# Dependencies: each dependency jar carries its files under META-INF/clojurescript/modules/<artifactId>/ (this script writes
# them); jcheck.clj chooses ONE copy of a file several modules have: the module first on the Java class path of this
# module's Java counterpart (java-classpath-order.txt in the module folder, written by LLMTools
# llmtools.clojurescript.ClojureScriptJavaClasspathOrderWriter from the real mvn class path; ClojureScript names match the
# Java names without the ClojureScript / -for-polyglotClojureScript suffix, case-insensitive); a duplicate none of whose
# copies is on the Java class path (language-only), or a module marked "# no Java counterpart": the superset copy (not a
# No/Null/None variant, else more defn forms, else the larger file, else the first by name). A missing order file, a
# marked file that lists artifacts, a duplicate with an empty or unresolved Java class path, or a dependency file without a
# module copy (old jar layout) fails the module ("ClojureScript duplicate fallback: ...").
# Memory (every tool under 4 GB): the compiler JVM runs with -Xmx3g, node with --max-old-space-size=3072 (jcheck.clj).
# This project's sources are written to <output>/src and again to <output>/modules/<artifactId>.
# Arguments: source_dir output_dir object_dir dependency_dir runtime_dir compiler "flags" artifactId fail_on_error
# The compiler is cljs.jar (CLJS_JAR in the environment overrides it); the flags are extra java arguments. CLJS_NODE in the
# environment overrides the node executable (default C:/node/node.exe); CLJS_PLB the folder of jcheck.clj.

set -uo pipefail

export PATH="/usr/local/bin:/usr/bin:/bin:$PATH"
export LC_ALL=C

source_dir="$(cygpath -u "$1")"
output_dir="$(cygpath -u "$2")"
object_dir="$(cygpath -u "$3")"
dependency_dir="$(cygpath -u "$4")"
runtime_dir="$(cygpath -u "$5")"
compiler="$(cygpath -u "${CLJS_JAR:-$6}")"
read -r -a compiler_flags <<< "$7"
artifact="$8"
node="${CLJS_NODE:-C:/node/node.exe}"
plb="${CLJS_PLB:-G:/mnt/bc/mydev/work/allbinary_src/JavaAsXmlToLanguageLibraryM/planned_language_build/clojurescript}"
jcheck="$plb/jcheck.clj"
run_timeout="${CLJS_RUN_TIMEOUT:-1800}"

if [ ! -d "$source_dir" ]; then
    echo "No ClojureScript sources: $source_dir"
    exit 0
fi

failed() {
    echo "ClojureScript build failures: $1"
    echo "ClojureScript build failed: $artifact" >&2
    exit 1
}

[ -f "$compiler" ] || failed "compiler not found: $compiler"
[ -f "$jcheck" ] || failed "jcheck.clj not found: $jcheck"

rm -rf "$output_dir" "$object_dir"
mkdir -p "$output_dir/src" "$output_dir/modules/$artifact" "$object_dir"
cp -R "$source_dir/." "$output_dir/src/"
cp -R "$source_dir/." "$output_dir/modules/$artifact/"
files="$(find "$source_dir" -type f -name '*.cljs' | wc -l)"
echo "ClojureScript files: $files"

# The order file of THIS module: <module folder>/java-classpath-order.txt, module folder = the parent of target
# (object_dir = <module>/target/clojurescript-objects; the sources may live in a sibling folder)
module_dir="$(dirname "$(dirname "$object_dir")")"
order_file="$module_dir/java-classpath-order.txt"
echo "ClojureScript order file: $( [ -f "$order_file" ] && echo own || echo missing ) $order_file"

# A deep project folder plus a deep package can pass the Windows 260 character path limit, so the check runs in a short
# temporary copy (the compiled JavaScript goes there too)
short_tree="$(mktemp -d /tmp/cljsXXXXXX)"
trap 'rm -rf "$short_tree"' EXIT
mkdir -p "$short_tree/runtime" "$short_tree/modules" "$short_tree/project" "$short_tree/out"
cp -R "$runtime_dir/." "$short_tree/runtime/"
if [ -d "$dependency_dir/modules" ]; then
    cp -R "$dependency_dir/modules/." "$short_tree/modules/"
fi
# A dependency file outside modules/ that no module copy has is a jar from before the per-module layout: jcheck.clj fails it
mkdir -p "$short_tree/depsrc"
if [ -d "$dependency_dir/src" ]; then
    cp -R "$dependency_dir/src/." "$short_tree/depsrc/"
fi
cp -R "$source_dir/." "$short_tree/project/"

key="$(head -c 12 /dev/urandom | od -An -tx1 | tr -d ' \n')"

# The runtime folder is on the class path for the JR macros (JR.clj). The compiled JavaScript goes to out/js relative to
# the working directory (the :nodejs main.js finds its files from the directory node runs in)
cd "$short_tree" || exit 1
output="$(timeout -k 10 "$run_timeout" java -Xss64m -Xmx3g "${compiler_flags[@]}" -cp "$(cygpath -w "$compiler");$(cygpath -w "$short_tree/runtime")" clojure.main "$jcheck" \
    "$(cygpath -w "$short_tree/runtime")" "$(cygpath -w "$short_tree/modules")" "$(cygpath -w "$short_tree/project")" \
    out "$node" "$(cygpath -w "$order_file")" "$key" "$(cygpath -w "$short_tree/depsrc")" 2>&1 < /dev/null)"
status=$?
# The Windows JVM writes CRLF lines
output="${output//$'\r'/}"
run_out=""
[ -f "$short_tree/out/node.out" ] && { run_out="$(tr -d '\r' < "$short_tree/out/node.out")"; cp "$short_tree/out/node.out" "$object_dir/node.out"; }
cd / || exit 1
echo "$output" | grep -E '^(jcheck|ClojureScript duplicate)' | head -300
# Every exception a static initializer left (reported and reset, Tier 3) reaches the Maven log
echo "$run_out" | grep -E '^ClojureScript static initializer [^ ]+ left exception '

failures=()
fallbacks="$(echo "$output" | grep -c -E '^ClojureScript duplicate fallback')"
[ "$fallbacks" != "0" ] && failures+=("$fallbacks duplicate fallbacks")
{ [ "$status" = "124" ] || [ "$status" = "137" ]; } && failures+=("timeout after $run_timeout s")
echo "$output" | grep -q -E '^jcheck error: node timeout after ' && failures+=("node timeout after ${CLJS_NODE_TIMEOUT:-1200} s")
[ "$status" != "0" ] && failures+=("jcheck exit $status")
summary="$(echo "$output" | grep -E '^jcheck errors: ' | tail -1)"
[ "$summary" = "jcheck errors: 0" ] || failures+=("jcheck summary '${summary:-missing}'")
resets="$(echo "$run_out" | grep -c -E '^ClojureScript static initializer [^ ]+ left exception ')"
mapfile -t last_four < <(echo "$run_out" | grep -v '^[[:space:]]*$' | tail -4)
expected="$(echo "$output" | grep -E '^jcheck expected static initializers: [0-9]+ of [0-9]+ namespaces$' | tail -1)"
coverage=""
initializers=""
left=""
if [ -z "$expected" ]; then
    failures+=("no expected initializer line")
elif [ "${#last_four[@]}" -ne 4 ] || [ "${last_four[3]}" != "ClojureScript static initializers key: $key" ]; then
    failures+=("key line missing or not the last line")
elif [ "${last_four[1]}" != "jcheck init errors: 0" ]; then
    failures+=("init errors line '${last_four[1]}'")
elif ! [[ "${last_four[0]}" =~ ^ClojureScript\ static\ initializers\ run:\ ([0-9]+)\ \(([0-9]+)\ left\ an\ exception\)$ ]]; then
    failures+=("count line missing or not the last but three line")
else
    initializers="${BASH_REMATCH[1]}"
    left="${BASH_REMATCH[2]}"
    [[ "$expected" =~ ^jcheck\ expected\ static\ initializers:\ ([0-9]+)\ of\ ([0-9]+)\ namespaces$ ]]
    want="${BASH_REMATCH[1]}"
    namespaces="${BASH_REMATCH[2]}"
    [ "$left" != "$resets" ] && failures+=("count line says $left left an exception, $resets reset lines")
    [ "$initializers" != "$want" ] && failures+=("count line says $initializers initializers, the project has $want")
    coverage="ClojureScript coverage: $namespaces namespaces, $namespaces loaded, $want static initializers, $want run"
    [ "${last_four[2]}" = "$coverage" ] || failures+=("coverage line '${last_four[2]}' is not '$coverage'")
fi

if [ "${#failures[@]}" -gt 0 ]; then
    echo "$output" | grep -v -E '^(jcheck|ClojureScript)' | head -30
    echo "$run_out" | grep -v -E '^ClojureScript static initializer [^ ]+ left exception ' | tail -15 | while IFS= read -r l; do echo "node: $l"; done
    failed "$(IFS=';'; echo "${failures[*]}")"
fi
echo "$coverage"
echo "ClojureScript static initializers key ok: $artifact"
echo "ClojureScript checked: $artifact ($files files, $initializers static initializers, $left left an exception)"
exit 0
