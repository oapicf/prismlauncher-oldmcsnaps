(ns prism-launcher-old-minecraft-snapshots.specs.archived-minecraft-version-info
  (:require [clojure.spec.alpha :as s]
            [spec-tools.data-spec :as ds]
            [prism-launcher-old-minecraft-snapshots.specs.asset-index :refer :all]
            [prism-launcher-old-minecraft-snapshots.specs.library :refer :all]
            )
  (:import (java.io File)))


(def archived-minecraft-version-info-data
  {
   (ds/opt :id) string?
   (ds/opt :type) string?
   (ds/opt :time) string?
   (ds/opt :releaseTime) string?
   (ds/opt :assets) string?
   (ds/opt :assetIndex) asset-index-spec
   (ds/opt :mainClass) string?
   (ds/opt :minecraftArguments) string?
   (ds/opt :minimumLauncherVersion) int?
   (ds/opt :libraries) (s/coll-of library-spec)
   })

(def archived-minecraft-version-info-spec
  (ds/spec
    {:name ::archived-minecraft-version-info
     :spec archived-minecraft-version-info-data}))
