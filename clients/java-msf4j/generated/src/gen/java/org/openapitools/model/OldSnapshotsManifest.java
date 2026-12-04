package org.openapitools.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.model.OldSnapshot;

/**
 * OldSnapshotsManifest
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaMSF4JServerCodegen", date = "2026-12-04T13:47:34.802083128Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class OldSnapshotsManifest   {
  @JsonProperty("old_snapshots")
  private List<@Valid OldSnapshot> oldSnapshots = new ArrayList<>();

  public OldSnapshotsManifest oldSnapshots(List<@Valid OldSnapshot> oldSnapshots) {
    this.oldSnapshots = oldSnapshots;
    return this;
  }

  public OldSnapshotsManifest addOldSnapshotsItem(OldSnapshot oldSnapshotsItem) {
    this.oldSnapshots.add(oldSnapshotsItem);
    return this;
  }

   /**
   * Get oldSnapshots
   * @return oldSnapshots
  **/
  @ApiModelProperty(required = true, value = "")
  public List<@Valid OldSnapshot> getOldSnapshots() {
    return oldSnapshots;
  }

  public void setOldSnapshots(List<@Valid OldSnapshot> oldSnapshots) {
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
    return Objects.equals(this.oldSnapshots, oldSnapshotsManifest.oldSnapshots);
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

