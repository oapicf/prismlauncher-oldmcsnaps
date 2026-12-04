# OldSnapshot

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Id** | **string** | PrismLauncher&#39;s identifier for the Minecraft version. | 
**Wiki** | **string** | Minecraft Wiki page for the version. | 
**Url** | **string** | URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from &#x60;id&#x60;. | 
**Sha1** | **string** | SHA-1 digest of the archived client JAR. | 
**Size** | **int64** | Size of the archived client JAR in bytes. | 
**Jar** | **string** | Direct URL of the archived Minecraft client JAR. | 

## Methods

### NewOldSnapshot

`func NewOldSnapshot(id string, wiki string, url string, sha1 string, size int64, jar string, ) *OldSnapshot`

NewOldSnapshot instantiates a new OldSnapshot object
This constructor will assign default values to properties that have it defined,
and makes sure properties required by API are set, but the set of arguments
will change when the set of required properties is changed

### NewOldSnapshotWithDefaults

`func NewOldSnapshotWithDefaults() *OldSnapshot`

NewOldSnapshotWithDefaults instantiates a new OldSnapshot object
This constructor will only assign default values to properties that have it defined,
but it doesn't guarantee that properties required by API are set

### GetId

`func (o *OldSnapshot) GetId() string`

GetId returns the Id field if non-nil, zero value otherwise.

### GetIdOk

`func (o *OldSnapshot) GetIdOk() (*string, bool)`

GetIdOk returns a tuple with the Id field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetId

`func (o *OldSnapshot) SetId(v string)`

SetId sets Id field to given value.


### GetWiki

`func (o *OldSnapshot) GetWiki() string`

GetWiki returns the Wiki field if non-nil, zero value otherwise.

### GetWikiOk

`func (o *OldSnapshot) GetWikiOk() (*string, bool)`

GetWikiOk returns a tuple with the Wiki field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetWiki

`func (o *OldSnapshot) SetWiki(v string)`

SetWiki sets Wiki field to given value.


### GetUrl

`func (o *OldSnapshot) GetUrl() string`

GetUrl returns the Url field if non-nil, zero value otherwise.

### GetUrlOk

`func (o *OldSnapshot) GetUrlOk() (*string, bool)`

GetUrlOk returns a tuple with the Url field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetUrl

`func (o *OldSnapshot) SetUrl(v string)`

SetUrl sets Url field to given value.


### GetSha1

`func (o *OldSnapshot) GetSha1() string`

GetSha1 returns the Sha1 field if non-nil, zero value otherwise.

### GetSha1Ok

`func (o *OldSnapshot) GetSha1Ok() (*string, bool)`

GetSha1Ok returns a tuple with the Sha1 field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetSha1

`func (o *OldSnapshot) SetSha1(v string)`

SetSha1 sets Sha1 field to given value.


### GetSize

`func (o *OldSnapshot) GetSize() int64`

GetSize returns the Size field if non-nil, zero value otherwise.

### GetSizeOk

`func (o *OldSnapshot) GetSizeOk() (*int64, bool)`

GetSizeOk returns a tuple with the Size field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetSize

`func (o *OldSnapshot) SetSize(v int64)`

SetSize sets Size field to given value.


### GetJar

`func (o *OldSnapshot) GetJar() string`

GetJar returns the Jar field if non-nil, zero value otherwise.

### GetJarOk

`func (o *OldSnapshot) GetJarOk() (*string, bool)`

GetJarOk returns a tuple with the Jar field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetJar

`func (o *OldSnapshot) SetJar(v string)`

SetJar sets Jar field to given value.



[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


