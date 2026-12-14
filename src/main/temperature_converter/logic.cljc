(ns temperature-converter.logic
  "Pure temperature conversion logic shared between CLJ tests and the CLJS UI.")

(defn celsius->fahrenheit
  [c]
  (+ (* c (/ 9 5)) 32))

(defn fahrenheit->celsius
  [f]
  (* (- f 32) (/ 5 9)))
