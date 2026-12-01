;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
;;  
;; By agreeing to this license you and any business entity you represent are 
;; legally bound to the AllBinary Open License Version 1 legal agreement. 
;;  
;; You may obtain the AllBinary Open License Version 1 legal agreement from 
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
;;  
;; Created By: Travis Berthelot 
;;   
;; Generated Code Do Not Modify
;; package org.allbinary.emulator.device

(ns TrueTypeFontUtilBase (:require [JR]))

(JR/register 'TrueTypeFontUtilBase nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :shortPattern nil)
  (JR/fdefault this :patternAsBytes nil)
  (JR/fdefault this :pattern nil)
  (JR/fdefault this :charArray nil)
  (JR/fdefault this :_characterWidth nil)
  (JR/fdefault this :characterArray nil)
  (JR/fdefault this :size 0)
  (JR/fdefault this :lastCapIndex 0)
  (JR/fdefault this :currentFont nil)
  (JR/fdefault this :scale 0)
  (JR/fdefault this :CELLS_PER_ROW 0)
  (JR/fdefault this :fontSize 0)
  (JR/fdefault this :baseCharWidth 0)
  (JR/fdefault this :cellSize 0)
  (JR/fdefault this :textureSize 0)
  (JR/fdefault this :actualCellsPerRow 0)
    (JR/fset this :patternAsBytes (JR/afrom "BYTE" 1 [32 48 49 50 51 52 53 54 55 56 57 65 66 32 32 32 67 68 69 70 71 72 73 74 75 76 77 78 79 32 32 32 80 81 82 83 84 85 86 87 88 89 90 97 98 32 32 32 99 100 101 102 103 104 105 106 107 108 109 110 111 32 32 32 112 113 114 115 116 117 118 119 120 121 122 46 63 32 32 32 33 36 37 96 (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 62)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 84)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 62)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 84)))) 34 (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 62)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 93)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 62)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 93)))) 94 38 42 40 32 32 32 41 95 43 45 61 91 93 123 125 59 39 35 58 32 32 32 64 126 44 47 60 62 92 124 (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 62)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 82)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 62)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 82)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 62)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 87)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 62)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 87))))]))
    (JR/fset this :pattern (JR/new-string (JR/fget this :patternAsBytes)))
    (JR/fset this :charArray (JR/afrom "SHORT" 1 [(JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x6f) (JR/i32w 0x50) (JR/i32w 0x56) (JR/i32w 0x6b) (JR/i32w 0x51) (JR/i32w 0x52) (JR/i32w 0x5a) (JR/i32w 0x6a) (JR/i32w 0x5c) (JR/i32w 0x60) (JR/i32w 0x5b) (JR/i32w 0x62) (JR/i32w 0x72) (JR/i32w 0x63) (JR/i32w 0x4b) (JR/i32w 0x73) (JR/i32w 0x1) (JR/i32w 0x2) (JR/i32w 0x3) (JR/i32w 0x4) (JR/i32w 0x5) (JR/i32w 0x6) (JR/i32w 0x7) (JR/i32w 0x8) (JR/i32w 0x9) (JR/i32w 0xa) (JR/i32w 0x6c) (JR/i32w 0x69) (JR/i32w 0x74) (JR/i32w 0x64) (JR/i32w 0x75) (JR/i32w 0x4c) (JR/i32w 0x70) (JR/i32w 0xb) (JR/i32w 0xc) (JR/i32w 0x10) (JR/i32w 0x11) (JR/i32w 0x12) (JR/i32w 0x13) (JR/i32w 0x14) (JR/i32w 0x15) (JR/i32w 0x16) (JR/i32w 0x17) (JR/i32w 0x18) (JR/i32w 0x19) (JR/i32w 0x1a) (JR/i32w 0x1b) (JR/i32w 0x1c) (JR/i32w 0x20) (JR/i32w 0x21) (JR/i32w 0x22) (JR/i32w 0x23) (JR/i32w 0x24) (JR/i32w 0x25) (JR/i32w 0x26) (JR/i32w 0x27) (JR/i32w 0x28) (JR/i32w 0x29) (JR/i32w 0x2a) (JR/i32w 0x65) (JR/i32w 0x76) (JR/i32w 0x66) (JR/i32w 0x59) (JR/i32w 0x61) (JR/i32w 0x53) (JR/i32w 0x2b) (JR/i32w 0x2c) (JR/i32w 0x30) (JR/i32w 0x31) (JR/i32w 0x32) (JR/i32w 0x33) (JR/i32w 0x34) (JR/i32w 0x35) (JR/i32w 0x36) (JR/i32w 0x37) (JR/i32w 0x38) (JR/i32w 0x39) (JR/i32w 0x3a) (JR/i32w 0x3b) (JR/i32w 0x3c) (JR/i32w 0x40) (JR/i32w 0x41) (JR/i32w 0x42) (JR/i32w 0x43) (JR/i32w 0x44) (JR/i32w 0x45) (JR/i32w 0x46) (JR/i32w 0x47) (JR/i32w 0x48) (JR/i32w 0x49) (JR/i32w 0x4a) (JR/i32w 0x67) (JR/i32w 0x77) (JR/i32w 0x68) (JR/i32w 0x71) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x58) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x7b) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x55) (JR/i32w 0x0) (JR/i32w 0x79) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0) (JR/i32w 0x0)]))
    (JR/fset this :_characterWidth (JR/anew "INT" 1 (JR/slength (JR/fget this :pattern))))
    (JR/fset this :characterArray (JR/anew "CHAR" 1 1))
    (JR/fset this :size (JR/slength (JR/fget this :pattern)))
    (JR/fset this :lastCapIndex (JR/invoke (JR/fget this :pattern) :jm_indexOf_1 \Z))
    (JR/fset this :currentFont (JR/scall 'Font :jm_getDefaultFont_0))
  this)

    
(defn jinit_1 [this p_scale]
  (let [ l_scale (volatile! p_scale) l_shortPattern (volatile! nil) l_shortPatterAsByteArray (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_shortPattern (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
        (if (JR/scall 'AvianUtil :jm_isAvian_0)
            (do
            (vreset! l_shortPatterAsByteArray (JR/afrom "BYTE" 1 [32 48 49 50 51 52 53 54 55 56 57 65 66 67 68 69 70 71 72 73 74 75 76 77 78 79 80 81 82 83 84 85 86 87 88 89 90 97 98 99 100 101 102 103 104 105 106 107 108 109 110 111 112 113 114 115 116 117 118 119 120 121 122 46 63 33 36 37 96 (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 62)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 84)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 62)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 84)))) 34 (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 62)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 93)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 62)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 93)))) 94 38 42 40 41 95 43 45 61 91 93 123 125 59 39 35 58 64 126 44 47 60 62 92 124 (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 62)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 82)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 62)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 82)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 62)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 87)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 62)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 87))))]))
            (vreset! l_shortPattern (JR/new-string @l_shortPatterAsByteArray)))
            (do
            (vreset! l_shortPatterAsByteArray (JR/afrom "BYTE" 1 [32 48 49 50 51 52 53 54 55 56 57 65 66 67 68 69 70 71 72 73 74 75 76 77 78 79 80 81 82 83 84 85 86 87 88 89 90 97 98 99 100 101 102 103 104 105 106 107 108 109 110 111 112 113 114 115 116 117 118 119 120 121 122 46 63 33 36 37 96 (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 62)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 84)))) 34 (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 62)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 93)))) 94 38 42 40 41 95 43 45 61 91 93 123 125 59 39 35 58 64 126 44 47 60 62 92 124 (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 62)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 82)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 62)))) (JR/i8 (JR/i32w (unchecked-negate (JR/c2i 87))))]))
            (vreset! l_shortPattern (JR/new-string @l_shortPatterAsByteArray))))
        (JR/fset this :shortPattern @l_shortPattern)
        (JR/fset this :scale @l_scale)
        (JR/fset this :CELLS_PER_ROW 16)
        (JR/fset this :fontSize (JR/i32w (unchecked-multiply (JR/i32w (unchecked-add 20 6)) (JR/fget this :scale))))
        (JR/fset this :baseCharWidth (JR/i32w (unchecked-add (JR/fget this :fontSize) (JR/i32w (unchecked-multiply 6 (JR/fget this :scale))))))
        (JR/fset this :cellSize (JR/i32w (unchecked-add (JR/fget this :fontSize) (JR/i32w (unchecked-multiply 6 (JR/fget this :scale))))))
        (JR/fset this :textureSize (JR/invoke this :jm_getAsTextureSize_1 (JR/i32w (unchecked-multiply (JR/fget this :CELLS_PER_ROW) (JR/fget this :cellSize)))))
        (JR/fset this :actualCellsPerRow (JR/idiv (JR/fget this :textureSize) (JR/fget this :cellSize))))
  this)

(defn jnew_1 [p_scale ]
  (let [o (JR/alloc 'TrueTypeFontUtilBase)] (jinit_1 o p_scale) o))

    
(defn jm_getAsTextureSize_1 [this p_textureSize]
  (let [ l_textureSize (volatile! p_textureSize)]
        (if (<= @l_textureSize 64)
            (do
            (vreset! l_textureSize 64))
            (if (<= @l_textureSize 128)
            (do
            (vreset! l_textureSize 128))
            (if (<= @l_textureSize 256)
            (do
            (vreset! l_textureSize 256))
            (if (<= @l_textureSize 512)
            (do
            (vreset! l_textureSize 512))
            (if (<= @l_textureSize 1024)
            (do
            (vreset! l_textureSize 1024)))))))
        @l_textureSize))
(JR/signature 'TrueTypeFontUtilBase :jm_getAsTextureSize_1 "I" 'jm_getAsTextureSize_1)

    
(defn jm_getCellSize_1 [this p_cellSize]
  (let [ l_cellSize (volatile! p_cellSize)]
        (if (<= @l_cellSize 16)
            (do
            (vreset! l_cellSize 16))
            (if (<= @l_cellSize 32)
            (do
            (vreset! l_cellSize 32))
            (if (<= @l_cellSize 64)
            (do
            (vreset! l_cellSize 64))
            (if (<= @l_cellSize 128)
            (do
            (vreset! l_cellSize 128))
            (if (<= @l_cellSize 256)
            (do
            (vreset! l_cellSize 256)))))))
        @l_cellSize))
(JR/signature 'TrueTypeFontUtilBase :jm_getCellSize_1 "I" 'jm_getCellSize_1)

    
(defn jm_getYOffset_0 [this]
  (let []
        (JR/i32w (unchecked-multiply (JR/i32w (unchecked-subtract (JR/fget this :scale) 1)) (JR/fget this :cellSize)))))



