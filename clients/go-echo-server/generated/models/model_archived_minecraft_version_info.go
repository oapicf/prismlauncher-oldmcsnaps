package models

// ArchivedMinecraftVersionInfo - Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
type ArchivedMinecraftVersionInfo struct {

	Id string `json:"id,omitempty"`

	Type string `json:"type,omitempty"`

	// Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
	Time string `json:"time,omitempty"`

	// Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
	ReleaseTime string `json:"releaseTime,omitempty"`

	Assets string `json:"assets,omitempty"`

	AssetIndex AssetIndex `json:"assetIndex,omitempty"`

	MainClass string `json:"mainClass,omitempty"`

	// Legacy launcher argument template used by older version JSON files.
	MinecraftArguments string `json:"minecraftArguments,omitempty"`

	MinimumLauncherVersion int32 `json:"minimumLauncherVersion,omitempty"`

	Libraries []Library `json:"libraries,omitempty"`
}
