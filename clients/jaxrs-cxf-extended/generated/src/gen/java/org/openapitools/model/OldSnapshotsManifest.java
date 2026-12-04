package org.openapitools.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.model.OldSnapshot;
import javax.validation.constraints.*;
import javax.validation.Valid;

import io.swagger.annotations.ApiModelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;


public class OldSnapshotsManifest  {
  
  @ApiModelProperty(required = true, value = "")
  private List<@Valid OldSnapshot> oldSnapshots = new ArrayList<>();
 /**
  * Get oldSnapshots
  * @return oldSnapshots
  */
  @JsonProperty("old_snapshots")
  @NotNull
  public List<@Valid OldSnapshot> getOldSnapshots() {
    return oldSnapshots;
  }

  /**
   * Sets the <code>oldSnapshots</code> property.
   */
 public void setOldSnapshots(List<@Valid OldSnapshot> oldSnapshots) {
    this.oldSnapshots = oldSnapshots;
  }

  /**
   * Sets the <code>oldSnapshots</code> property.
   */
  public OldSnapshotsManifest oldSnapshots(List<@Valid OldSnapshot> oldSnapshots) {
    this.oldSnapshots = oldSnapshots;
    return this;
  }

  /**
   * Adds a new item to the <code>oldSnapshots</code> list.
   */
  public OldSnapshotsManifest addOldSnapshotsItem(OldSnapshot oldSnapshotsItem) {
    this.oldSnapshots.add(oldSnapshotsItem);
    return this;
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
  private static String toIndentedString(Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

