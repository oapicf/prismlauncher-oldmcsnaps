package models

type OldSnapshot struct {

	// PrismLauncher's identifier for the Minecraft version.
	Id string `json:"id"`

	// Minecraft Wiki page for the version.
	Wiki string `json:"wiki"`

	// URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.
	Url string `json:"url"`

	// SHA-1 digest of the archived client JAR.
	Sha1 string `json:"sha1" validate:"regexp=^[0-9a-fA-F]{40}$"`

	// Size of the archived client JAR in bytes.
	Size int64 `json:"size"`

	// Direct URL of the archived Minecraft client JAR.
	Jar string `json:"jar"`
}
