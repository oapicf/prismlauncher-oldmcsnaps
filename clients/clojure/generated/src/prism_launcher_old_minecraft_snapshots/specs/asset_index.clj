(ns prism-launcher-old-minecraft-snapshots.specs.asset-index
  (:require [clojure.spec.alpha :as s]
            [spec-tools.data-spec :as ds]
            )
  (:import (java.io File)))


(def asset-index-data
  {
   (ds/opt :id) string?
   (ds/opt :sha1) string?
   (ds/opt :size) int?
   (ds/opt :totalSize) int?
   (ds/opt :url) string?
   })

(def asset-index-spec
  (ds/spec
    {:name ::asset-index
     :spec asset-index-data}))
