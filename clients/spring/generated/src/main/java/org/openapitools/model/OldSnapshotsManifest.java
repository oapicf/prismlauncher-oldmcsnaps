package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.model.OldSnapshot;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * OldSnapshotsManifest
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-04T13:49:29.750648925Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class OldSnapshotsManifest {

  private List<@Valid OldSnapshot> oldSnapshots = new ArrayList<>();

  public OldSnapshotsManifest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public OldSnapshotsManifest(List<@Valid OldSnapshot> oldSnapshots) {
    this.oldSnapshots = oldSnapshots;
  }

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
   */
  @NotNull 
  @Schema(name = "old_snapshots", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("old_snapshots")
  public List<@Valid OldSnapshot> getOldSnapshots() {
    return oldSnapshots;
  }

  @JsonProperty("old_snapshots")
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
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

