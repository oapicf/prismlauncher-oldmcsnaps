package models

// Library - Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.
type Library struct {

	// Maven-style coordinate of the library.
	Name string `json:"name,omitempty"`

	Downloads map[string]interface{} `json:"downloads,omitempty"`

	Natives map[string]string `json:"natives,omitempty"`

	Extract map[string]interface{} `json:"extract,omitempty"`

	Rules []map[string]interface{} `json:"rules,omitempty"`
}
