package org.openapitools.vertxweb.server.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.vertxweb.server.model.OldSnapshot;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class OldSnapshotsManifest   {
  
  private List<OldSnapshot> oldSnapshots = new ArrayList<>();

  public OldSnapshotsManifest () {

  }

  public OldSnapshotsManifest (List<OldSnapshot> oldSnapshots) {
    this.oldSnapshots = oldSnapshots;
  }

    
  @JsonProperty("old_snapshots")
  public List<OldSnapshot> getOldSnapshots() {
    return oldSnapshots;
  }
  public void setOldSnapshots(List<OldSnapshot> oldSnapshots) {
    this.oldSnapshots = oldSnapshots;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OldSnapshotsManifest oldSnapshotsManifest = (OldSnapshotsManifest) o;
    return Objects.equals(oldSnapshots, oldSnapshotsManifest.oldSnapshots);
  }

  @Override
  public int hashCode() {
    return Objects.hash(oldSnapshots);
  }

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
  private String toIndentedString(Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}
