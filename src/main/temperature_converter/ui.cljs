(ns temperature-converter.ui
  (:require
   [reagent.core :as r]
   [temperature-converter.logic :as logic]))

(defonce app-state
  (r/atom {:celsius nil
           :fahrenheit nil}))

(defn e->value
  [e]
  (let [v (-> e .-target .-value js/parseFloat)]
    (and (not (js/Number.isNaN v))
         v)))

(defn celsius-on-change
  [e]
  (if-let [c (e->value e)]
    (swap! app-state assoc
           :celsius c
           :fahrenheit (logic/celsius->fahrenheit c))
    (swap! app-state assoc :celsius nil)))

(defn fahrenheit-on-change
  [e]
  (if-let [f (e->value e)]
    (swap! app-state assoc
           :fahrenheit f
           :celsius (logic/fahrenheit->celsius f))
    (swap! app-state assoc :fahrenheit nil)))

(defn converter []
  [:div.converter
   [:input#temperature-celsius
    {:type "number"
     :step "any"
     :value (:celsius @app-state)
     :on-change celsius-on-change}]
   [:span "Celsius ="]
   [:input#temperature-fahrenheit
    {:type "number"
     :step "any"
     :value (:fahrenheit @app-state)
     :on-change fahrenheit-on-change}]
   [:span "Fahrenheit"]])
