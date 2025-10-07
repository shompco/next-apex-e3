(ns electric-starter-app.next-apex
  (:require [hyperfiddle.electric3 :as e]
            [hyperfiddle.electric-dom3 :as dom]
            #?(:clj  [electric-starter-app.xtdb-contrib :as db])
            [cljs.js :as js]
            ;[contrib.str :refer [empty->nil]]
            #?(:clj  [cryptohash-clj.api :as ch :refer [hash-with verify-with]])
            #?(:clj  [clj-time.core :as time])
            #?(:cljs [cljs.core :refer [js->clj clj->js]])
            #?(:cljs [ajax.core :as ajax :refer [PUT POST]])
            #?(:clj  [clj-http.client :as httpclient])
            #?(:clj  [postal.core :as postal])
            [xtdb.api #?(:clj :as :cljs :as-alias) xt]))

#?(:cljs (defn set-scroll-position [x y] (.scrollTo js/window x y)))
#?(:cljs (defn open-url [url] (.open js/window url)))
#?(:cljs (defn get-current-path [] (.-pathname js/location)))
#?(:cljs (defn replace-state [state title url] (.replaceState js/history state title url)))
#?(:cljs (defn update-url [url] (replace-state nil "" url)))

(defn nid "Mints a new nid." [] (subs (str (random-uuid)) 4 13))



(e/defn NextApex []
  (e/client
    (let [s (e/server (e/System-time-ms))
          c (e/client (e/System-time-ms))]
      (dom/div (dom/text "NextApex server time: " s))
      (dom/div (dom/text "NextApex client time: " c))
      (dom/div (dom/text "skew: " (- s c))))))