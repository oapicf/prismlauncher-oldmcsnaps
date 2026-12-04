(ns prism-launcher-old-minecraft-snapshots.api.default
  (:require [prism-launcher-old-minecraft-snapshots.core :refer [call-api check-required-params with-collection-format *api-context*]]
            [clojure.spec.alpha :as s]
            [spec-tools.core :as st]
            [orchestra.core :refer [defn-spec]]
            [prism-launcher-old-minecraft-snapshots.specs.archived-minecraft-version-info :refer :all]
            [prism-launcher-old-minecraft-snapshots.specs.library :refer :all]
            [prism-launcher-old-minecraft-snapshots.specs.asset-index :refer :all]
            [prism-launcher-old-minecraft-snapshots.specs.old-snapshots-manifest :refer :all]
            [prism-launcher-old-minecraft-snapshots.specs.old-snapshot :refer :all]
            )
  (:import (java.io File)))


(defn-spec get-archived-minecraft-version-info-with-http-info any?
  "Get archived Minecraft version info
  Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical."
  [versionJsonId string?]
  (check-required-params versionJsonId)
  (call-api "/download/Minecraft-JSONs/{versionJsonId}.json" :get
            {:path-params   {"versionJsonId" versionJsonId }
             :header-params {}
             :query-params  {}
             :form-params   {}
             :content-types []
             :accepts       ["application/json"]
             :auth-names    []}))

(defn-spec get-archived-minecraft-version-info archived-minecraft-version-info-spec
  "Get archived Minecraft version info
  Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical."
  [versionJsonId string?]
  (let [res (:data (get-archived-minecraft-version-info-with-http-info versionJsonId))]
    (if (:decode-models *api-context*)
       (st/decode archived-minecraft-version-info-spec res st/string-transformer)
       res)))


(defn-spec get-old-minecraft-snapshots-with-http-info any?
  "Get old Minecraft snapshots manifest
  Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL."
  []
  (call-api "/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json" :get
            {:path-params   {}
             :header-params {}
             :query-params  {}
             :form-params   {}
             :content-types []
             :accepts       ["application/json"]
             :auth-names    []}))

(defn-spec get-old-minecraft-snapshots old-snapshots-manifest-spec
  "Get old Minecraft snapshots manifest
  Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL."
  []
  (let [res (:data (get-old-minecraft-snapshots-with-http-info))]
    (if (:decode-models *api-context*)
       (st/decode old-snapshots-manifest-spec res st/string-transformer)
       res)))


