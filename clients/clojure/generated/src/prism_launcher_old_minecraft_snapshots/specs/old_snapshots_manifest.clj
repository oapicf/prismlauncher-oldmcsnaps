(ns prism-launcher-old-minecraft-snapshots.specs.old-snapshots-manifest
  (:require [clojure.spec.alpha :as s]
            [spec-tools.data-spec :as ds]
            [prism-launcher-old-minecraft-snapshots.specs.old-snapshot :refer :all]
            )
  (:import (java.io File)))


(def old-snapshots-manifest-data
  {
   (ds/req :old_snapshots) (s/coll-of old-snapshot-spec)
   })

(def old-snapshots-manifest-spec
  (ds/spec
    {:name ::old-snapshots-manifest
     :spec old-snapshots-manifest-data}))
