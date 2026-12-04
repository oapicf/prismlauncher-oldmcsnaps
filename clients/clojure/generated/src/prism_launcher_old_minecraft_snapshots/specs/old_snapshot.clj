(ns prism-launcher-old-minecraft-snapshots.specs.old-snapshot
  (:require [clojure.spec.alpha :as s]
            [spec-tools.data-spec :as ds]
            )
  (:import (java.io File)))


(def old-snapshot-data
  {
   (ds/req :id) string?
   (ds/req :wiki) string?
   (ds/req :url) string?
   (ds/req :sha1) string?
   (ds/req :size) int?
   (ds/req :jar) string?
   })

(def old-snapshot-spec
  (ds/spec
    {:name ::old-snapshot
     :spec old-snapshot-data}))
