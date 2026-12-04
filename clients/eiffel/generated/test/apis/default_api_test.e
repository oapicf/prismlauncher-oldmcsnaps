note
    description: "API tests for DEFAULT_API"
    date: "$Date$"
    revision: "$Revision$"


class DEFAULT_API_TEST

inherit

    EQA_TEST_SET

feature -- Test routines


    test_archived_minecraft_version_info
            -- Get archived Minecraft version info
            --
            -- Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical.
        local
            l_response: ARCHIVED_MINECRAFT_VERSION_INFO
            l_version_json_id: STRING_32
        do
            -- TODO: Initialize required params.
            -- l_version_json_id

            -- l_response := api.archived_minecraft_version_info(l_version_json_id)
            assert ("not_implemented", False)
        end

    test_old_minecraft_snapshots
            -- Get old Minecraft snapshots manifest
            --
            -- Returns PrismLauncher&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
        local
            l_response: OLD_SNAPSHOTS_MANIFEST
        do
            -- TODO: Initialize required params.

            -- l_response := api.old_minecraft_snapshots
            assert ("not_implemented", False)
        end

feature {NONE} -- Implementation

    api: DEFAULT_API
            -- Create an object instance of `DEFAULT_API'.
        once
            create { DEFAULT_API } Result
        end

end
