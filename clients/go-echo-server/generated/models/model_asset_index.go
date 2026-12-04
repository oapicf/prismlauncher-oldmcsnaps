package models

// AssetIndex - Reference to the Minecraft asset index used by the version.
type AssetIndex struct {

	Id string `json:"id,omitempty"`

	Sha1 string `json:"sha1,omitempty" validate:"regexp=^[0-9a-fA-F]{40}$"`

	Size int64 `json:"size,omitempty"`

	TotalSize int64 `json:"totalSize,omitempty"`

	Url string `json:"url,omitempty"`
}
