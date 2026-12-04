package apimodels;

import apimodels.OldSnapshot;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import java.util.Objects;
import javax.validation.constraints.*;
import javax.validation.Valid;
/**
 * OldSnapshotsManifest
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaPlayFrameworkCodegen", date = "2026-12-04T13:47:37.535329474Z[Etc/UTC]", comments = "Generator version: 7.26.0")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class OldSnapshotsManifest   {
  @JsonProperty("old_snapshots")
  @NotNull
@Valid

  private List<@Valid OldSnapshot> oldSnapshots = new ArrayList<>();

  public OldSnapshotsManifest oldSnapshots(List<@Valid OldSnapshot> oldSnapshots) {
    this.oldSnapshots = oldSnapshots;
    return this;
  }

  public OldSnapshotsManifest addOldSnapshotsItem(OldSnapshot oldSnapshotsItem) {
    if (this.oldSnapshots == null) {
      this.oldSnapshots = new ArrayList<>();
    }
    this.oldSnapshots.add(oldSnapshotsItem);
    return this;
  }

   /**
   * Get oldSnapshots
   * @return oldSnapshots
  **/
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
    return Objects.equals(oldSnapshots, oldSnapshotsManifest.oldSnapshots);
  }

  @Override
  public int hashCode() {
    return Objects.hash(oldSnapshots);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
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

