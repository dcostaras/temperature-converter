(ns temperature-converter.core
  (:require
   [reagent.core :as r]
   [reagent.dom.client :as rdc]
   [temperature-converter.ui :as ui]))

(defonce app-state (r/atom nil))

(defn app []
  [:main
   [:h1 "Temperature Converter"]
   [ui/converter]])

(defonce root (rdc/create-root (js/document.getElementById "app")))

(defn ^:dev/after-load mount-root []
  (rdc/render root [app]))

(defn init []
  (mount-root))
