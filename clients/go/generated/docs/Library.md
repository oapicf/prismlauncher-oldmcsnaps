# Library

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Name** | Pointer to **string** | Maven-style coordinate of the library. | [optional] 
**Downloads** | Pointer to **map[string]interface{}** |  | [optional] 
**Natives** | Pointer to **map[string]string** |  | [optional] 
**Extract** | Pointer to **map[string]interface{}** |  | [optional] 
**Rules** | Pointer to **[]map[string]interface{}** |  | [optional] 

## Methods

### NewLibrary

`func NewLibrary() *Library`

NewLibrary instantiates a new Library object
This constructor will assign default values to properties that have it defined,
and makes sure properties required by API are set, but the set of arguments
will change when the set of required properties is changed

### NewLibraryWithDefaults

`func NewLibraryWithDefaults() *Library`

NewLibraryWithDefaults instantiates a new Library object
This constructor will only assign default values to properties that have it defined,
but it doesn't guarantee that properties required by API are set

### GetName

`func (o *Library) GetName() string`

GetName returns the Name field if non-nil, zero value otherwise.

### GetNameOk

`func (o *Library) GetNameOk() (*string, bool)`

GetNameOk returns a tuple with the Name field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetName

`func (o *Library) SetName(v string)`

SetName sets Name field to given value.

### HasName

`func (o *Library) HasName() bool`

HasName returns a boolean if a field has been set.

### GetDownloads

`func (o *Library) GetDownloads() map[string]interface{}`

GetDownloads returns the Downloads field if non-nil, zero value otherwise.

### GetDownloadsOk

`func (o *Library) GetDownloadsOk() (*map[string]interface{}, bool)`

GetDownloadsOk returns a tuple with the Downloads field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetDownloads

`func (o *Library) SetDownloads(v map[string]interface{})`

SetDownloads sets Downloads field to given value.

### HasDownloads

`func (o *Library) HasDownloads() bool`

HasDownloads returns a boolean if a field has been set.

### GetNatives

`func (o *Library) GetNatives() map[string]string`

GetNatives returns the Natives field if non-nil, zero value otherwise.

### GetNativesOk

`func (o *Library) GetNativesOk() (*map[string]string, bool)`

GetNativesOk returns a tuple with the Natives field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetNatives

`func (o *Library) SetNatives(v map[string]string)`

SetNatives sets Natives field to given value.

### HasNatives

`func (o *Library) HasNatives() bool`

HasNatives returns a boolean if a field has been set.

### GetExtract

`func (o *Library) GetExtract() map[string]interface{}`

GetExtract returns the Extract field if non-nil, zero value otherwise.

### GetExtractOk

`func (o *Library) GetExtractOk() (*map[string]interface{}, bool)`

GetExtractOk returns a tuple with the Extract field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetExtract

`func (o *Library) SetExtract(v map[string]interface{})`

SetExtract sets Extract field to given value.

### HasExtract

`func (o *Library) HasExtract() bool`

HasExtract returns a boolean if a field has been set.

### GetRules

`func (o *Library) GetRules() []map[string]interface{}`

GetRules returns the Rules field if non-nil, zero value otherwise.

### GetRulesOk

`func (o *Library) GetRulesOk() (*[]map[string]interface{}, bool)`

GetRulesOk returns a tuple with the Rules field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetRules

`func (o *Library) SetRules(v []map[string]interface{})`

SetRules sets Rules field to given value.

### HasRules

`func (o *Library) HasRules() bool`

HasRules returns a boolean if a field has been set.


[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


