(ns prism-launcher-old-minecraft-snapshots.specs.library
  (:require [clojure.spec.alpha :as s]
            [spec-tools.data-spec :as ds]
            [prism-launcher-old-minecraft-snapshots.specs.any-type :refer :all]
            [prism-launcher-old-minecraft-snapshots.specs.any-type :refer :all]
            )
  (:import (java.io File)))


(def library-data
  {
   (ds/opt :name) string?
   (ds/opt :downloads) (s/map-of string? s/any?)
   (ds/opt :natives) (s/map-of string? string?)
   (ds/opt :extract) (s/map-of string? s/any?)
   (ds/opt :rules) (s/coll-of (s/map-of string? s/any?))
   })

(def library-spec
  (ds/spec
    {:name ::library
     :spec library-data}))
