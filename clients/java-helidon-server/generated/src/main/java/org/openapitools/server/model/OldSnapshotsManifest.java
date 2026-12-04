package org.openapitools.server.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.server.model.OldSnapshot;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;



public class OldSnapshotsManifest   {

    private List<@Valid OldSnapshot> oldSnapshots = new ArrayList<>();

    /**
     * Default constructor.
     */
    public OldSnapshotsManifest() {
    // JSON-B / Jackson
    }

    /**
     * Create OldSnapshotsManifest.
     *
     * @param oldSnapshots oldSnapshots
     */
    public OldSnapshotsManifest(
        List<@Valid OldSnapshot> oldSnapshots
    ) {
        this.oldSnapshots = oldSnapshots;
    }



    /**
     * Get oldSnapshots
     * @return oldSnapshots
     */
    public List<@Valid OldSnapshot> getOldSnapshots() {
        return oldSnapshots;
    }

    public void setOldSnapshots(List<@Valid OldSnapshot> oldSnapshots) {
        this.oldSnapshots = oldSnapshots;
    }

    /**
      * Create a string representation of this pojo.
    **/
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class OldSnapshotsManifest {\n");
        
        sb.append("    oldSnapshots: ").append(toIndentedString(oldSnapshots)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
    */
    private static String toIndentedString(Object o) {
        return o == null ? "null" : o.toString().replace("\n", "\n    ");
    }
}

