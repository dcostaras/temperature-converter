(ns temperature-converter.logic-test
  (:require
   [clojure.test :refer [deftest is]]
   [temperature-converter.logic :as logic]))

(deftest fahrenheit->celsius
  (is (= 100 (logic/fahrenheit->celsius 212)))
  (is (= 0 (logic/fahrenheit->celsius 32)))
  (is (= -40 (logic/fahrenheit->celsius -40))))

(deftest calsius->fahrenheit
  (is (= 212 (logic/celsius->fahrenheit 100)))
  (is (= 32 (logic/celsius->fahrenheit 0)))
  (is (= -40 (logic/celsius->fahrenheit -40))))

