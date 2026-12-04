# ArchivedMinecraftVersionInfo

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Id** | Pointer to **string** |  | [optional] 
**Type** | Pointer to **string** |  | [optional] 
**Time** | Pointer to **string** | Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] 
**ReleaseTime** | Pointer to **string** | Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] 
**Assets** | Pointer to **string** |  | [optional] 
**AssetIndex** | Pointer to [**AssetIndex**](AssetIndex.md) |  | [optional] 
**MainClass** | Pointer to **string** |  | [optional] 
**MinecraftArguments** | Pointer to **string** | Legacy launcher argument template used by older version JSON files. | [optional] 
**MinimumLauncherVersion** | Pointer to **int32** |  | [optional] 
**Libraries** | Pointer to [**[]Library**](Library.md) |  | [optional] 

## Methods

### NewArchivedMinecraftVersionInfo

`func NewArchivedMinecraftVersionInfo() *ArchivedMinecraftVersionInfo`

NewArchivedMinecraftVersionInfo instantiates a new ArchivedMinecraftVersionInfo object
This constructor will assign default values to properties that have it defined,
and makes sure properties required by API are set, but the set of arguments
will change when the set of required properties is changed

### NewArchivedMinecraftVersionInfoWithDefaults

`func NewArchivedMinecraftVersionInfoWithDefaults() *ArchivedMinecraftVersionInfo`

NewArchivedMinecraftVersionInfoWithDefaults instantiates a new ArchivedMinecraftVersionInfo object
This constructor will only assign default values to properties that have it defined,
but it doesn't guarantee that properties required by API are set

### GetId

`func (o *ArchivedMinecraftVersionInfo) GetId() string`

GetId returns the Id field if non-nil, zero value otherwise.

### GetIdOk

`func (o *ArchivedMinecraftVersionInfo) GetIdOk() (*string, bool)`

GetIdOk returns a tuple with the Id field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetId

`func (o *ArchivedMinecraftVersionInfo) SetId(v string)`

SetId sets Id field to given value.

### HasId

`func (o *ArchivedMinecraftVersionInfo) HasId() bool`

HasId returns a boolean if a field has been set.

### GetType

`func (o *ArchivedMinecraftVersionInfo) GetType() string`

GetType returns the Type field if non-nil, zero value otherwise.

### GetTypeOk

`func (o *ArchivedMinecraftVersionInfo) GetTypeOk() (*string, bool)`

GetTypeOk returns a tuple with the Type field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetType

`func (o *ArchivedMinecraftVersionInfo) SetType(v string)`

SetType sets Type field to given value.

### HasType

`func (o *ArchivedMinecraftVersionInfo) HasType() bool`

HasType returns a boolean if a field has been set.

### GetTime

`func (o *ArchivedMinecraftVersionInfo) GetTime() string`

GetTime returns the Time field if non-nil, zero value otherwise.

### GetTimeOk

`func (o *ArchivedMinecraftVersionInfo) GetTimeOk() (*string, bool)`

GetTimeOk returns a tuple with the Time field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetTime

`func (o *ArchivedMinecraftVersionInfo) SetTime(v string)`

SetTime sets Time field to given value.

### HasTime

`func (o *ArchivedMinecraftVersionInfo) HasTime() bool`

HasTime returns a boolean if a field has been set.

### GetReleaseTime

`func (o *ArchivedMinecraftVersionInfo) GetReleaseTime() string`

GetReleaseTime returns the ReleaseTime field if non-nil, zero value otherwise.

### GetReleaseTimeOk

`func (o *ArchivedMinecraftVersionInfo) GetReleaseTimeOk() (*string, bool)`

GetReleaseTimeOk returns a tuple with the ReleaseTime field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetReleaseTime

`func (o *ArchivedMinecraftVersionInfo) SetReleaseTime(v string)`

SetReleaseTime sets ReleaseTime field to given value.

### HasReleaseTime

`func (o *ArchivedMinecraftVersionInfo) HasReleaseTime() bool`

HasReleaseTime returns a boolean if a field has been set.

### GetAssets

`func (o *ArchivedMinecraftVersionInfo) GetAssets() string`

GetAssets returns the Assets field if non-nil, zero value otherwise.

### GetAssetsOk

`func (o *ArchivedMinecraftVersionInfo) GetAssetsOk() (*string, bool)`

GetAssetsOk returns a tuple with the Assets field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetAssets

`func (o *ArchivedMinecraftVersionInfo) SetAssets(v string)`

SetAssets sets Assets field to given value.

### HasAssets

`func (o *ArchivedMinecraftVersionInfo) HasAssets() bool`

HasAssets returns a boolean if a field has been set.

### GetAssetIndex

`func (o *ArchivedMinecraftVersionInfo) GetAssetIndex() AssetIndex`

GetAssetIndex returns the AssetIndex field if non-nil, zero value otherwise.

### GetAssetIndexOk

`func (o *ArchivedMinecraftVersionInfo) GetAssetIndexOk() (*AssetIndex, bool)`

GetAssetIndexOk returns a tuple with the AssetIndex field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetAssetIndex

`func (o *ArchivedMinecraftVersionInfo) SetAssetIndex(v AssetIndex)`

SetAssetIndex sets AssetIndex field to given value.

### HasAssetIndex

`func (o *ArchivedMinecraftVersionInfo) HasAssetIndex() bool`

HasAssetIndex returns a boolean if a field has been set.

### GetMainClass

`func (o *ArchivedMinecraftVersionInfo) GetMainClass() string`

GetMainClass returns the MainClass field if non-nil, zero value otherwise.

### GetMainClassOk

`func (o *ArchivedMinecraftVersionInfo) GetMainClassOk() (*string, bool)`

GetMainClassOk returns a tuple with the MainClass field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetMainClass

`func (o *ArchivedMinecraftVersionInfo) SetMainClass(v string)`

SetMainClass sets MainClass field to given value.

### HasMainClass

`func (o *ArchivedMinecraftVersionInfo) HasMainClass() bool`

HasMainClass returns a boolean if a field has been set.

### GetMinecraftArguments

`func (o *ArchivedMinecraftVersionInfo) GetMinecraftArguments() string`

GetMinecraftArguments returns the MinecraftArguments field if non-nil, zero value otherwise.

### GetMinecraftArgumentsOk

`func (o *ArchivedMinecraftVersionInfo) GetMinecraftArgumentsOk() (*string, bool)`

GetMinecraftArgumentsOk returns a tuple with the MinecraftArguments field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetMinecraftArguments

`func (o *ArchivedMinecraftVersionInfo) SetMinecraftArguments(v string)`

SetMinecraftArguments sets MinecraftArguments field to given value.

### HasMinecraftArguments

`func (o *ArchivedMinecraftVersionInfo) HasMinecraftArguments() bool`

HasMinecraftArguments returns a boolean if a field has been set.

### GetMinimumLauncherVersion

`func (o *ArchivedMinecraftVersionInfo) GetMinimumLauncherVersion() int32`

GetMinimumLauncherVersion returns the MinimumLauncherVersion field if non-nil, zero value otherwise.

### GetMinimumLauncherVersionOk

`func (o *ArchivedMinecraftVersionInfo) GetMinimumLauncherVersionOk() (*int32, bool)`

GetMinimumLauncherVersionOk returns a tuple with the MinimumLauncherVersion field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetMinimumLauncherVersion

`func (o *ArchivedMinecraftVersionInfo) SetMinimumLauncherVersion(v int32)`

SetMinimumLauncherVersion sets MinimumLauncherVersion field to given value.

### HasMinimumLauncherVersion

`func (o *ArchivedMinecraftVersionInfo) HasMinimumLauncherVersion() bool`

HasMinimumLauncherVersion returns a boolean if a field has been set.

### GetLibraries

`func (o *ArchivedMinecraftVersionInfo) GetLibraries() []Library`

GetLibraries returns the Libraries field if non-nil, zero value otherwise.

### GetLibrariesOk

`func (o *ArchivedMinecraftVersionInfo) GetLibrariesOk() (*[]Library, bool)`

GetLibrariesOk returns a tuple with the Libraries field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetLibraries

`func (o *ArchivedMinecraftVersionInfo) SetLibraries(v []Library)`

SetLibraries sets Libraries field to given value.

### HasLibraries

`func (o *ArchivedMinecraftVersionInfo) HasLibraries() bool`

HasLibraries returns a boolean if a field has been set.


[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


