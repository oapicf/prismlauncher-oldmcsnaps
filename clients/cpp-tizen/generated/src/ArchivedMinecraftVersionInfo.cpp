#include <map>
#include <cstdlib>
#include <glib-object.h>
#include <json-glib/json-glib.h>
#include "Helpers.h"


#include "ArchivedMinecraftVersionInfo.h"

using namespace std;
using namespace Tizen::ArtikCloud;

ArchivedMinecraftVersionInfo::ArchivedMinecraftVersionInfo()
{
	//__init();
}

ArchivedMinecraftVersionInfo::~ArchivedMinecraftVersionInfo()
{
	//__cleanup();
}

void
ArchivedMinecraftVersionInfo::__init()
{
	//id = std::string();
	//type = std::string();
	//time = std::string();
	//releaseTime = std::string();
	//assets = std::string();
	//assetIndex = new AssetIndex();
	//mainClass = std::string();
	//minecraftArguments = std::string();
	//minimumLauncherVersion = int(0);
	//new std::list()std::list> libraries;
}

void
ArchivedMinecraftVersionInfo::__cleanup()
{
	//if(id != NULL) {
	//
	//delete id;
	//id = NULL;
	//}
	//if(type != NULL) {
	//
	//delete type;
	//type = NULL;
	//}
	//if(time != NULL) {
	//
	//delete time;
	//time = NULL;
	//}
	//if(releaseTime != NULL) {
	//
	//delete releaseTime;
	//releaseTime = NULL;
	//}
	//if(assets != NULL) {
	//
	//delete assets;
	//assets = NULL;
	//}
	//if(assetIndex != NULL) {
	//
	//delete assetIndex;
	//assetIndex = NULL;
	//}
	//if(mainClass != NULL) {
	//
	//delete mainClass;
	//mainClass = NULL;
	//}
	//if(minecraftArguments != NULL) {
	//
	//delete minecraftArguments;
	//minecraftArguments = NULL;
	//}
	//if(minimumLauncherVersion != NULL) {
	//
	//delete minimumLauncherVersion;
	//minimumLauncherVersion = NULL;
	//}
	//if(libraries != NULL) {
	//libraries.RemoveAll(true);
	//delete libraries;
	//libraries = NULL;
	//}
	//
}

void
ArchivedMinecraftVersionInfo::fromJson(char* jsonStr)
{
	JsonObject *pJsonObject = json_node_get_object(json_from_string(jsonStr,NULL));
	JsonNode *node;
	const gchar *idKey = "id";
	node = json_object_get_member(pJsonObject, idKey);
	if (node !=NULL) {
	

		if (isprimitive("std::string")) {
			jsonToValue(&id, node, "std::string", "");
		} else {
			
		}
	}
	const gchar *typeKey = "type";
	node = json_object_get_member(pJsonObject, typeKey);
	if (node !=NULL) {
	

		if (isprimitive("std::string")) {
			jsonToValue(&type, node, "std::string", "");
		} else {
			
		}
	}
	const gchar *timeKey = "time";
	node = json_object_get_member(pJsonObject, timeKey);
	if (node !=NULL) {
	

		if (isprimitive("std::string")) {
			jsonToValue(&time, node, "std::string", "");
		} else {
			
		}
	}
	const gchar *releaseTimeKey = "releaseTime";
	node = json_object_get_member(pJsonObject, releaseTimeKey);
	if (node !=NULL) {
	

		if (isprimitive("std::string")) {
			jsonToValue(&releaseTime, node, "std::string", "");
		} else {
			
		}
	}
	const gchar *assetsKey = "assets";
	node = json_object_get_member(pJsonObject, assetsKey);
	if (node !=NULL) {
	

		if (isprimitive("std::string")) {
			jsonToValue(&assets, node, "std::string", "");
		} else {
			
		}
	}
	const gchar *assetIndexKey = "assetIndex";
	node = json_object_get_member(pJsonObject, assetIndexKey);
	if (node !=NULL) {
	

		if (isprimitive("AssetIndex")) {
			jsonToValue(&assetIndex, node, "AssetIndex", "AssetIndex");
		} else {
			
			AssetIndex* obj = static_cast<AssetIndex*> (&assetIndex);
			obj->fromJson(json_to_string(node, false));
			
		}
	}
	const gchar *mainClassKey = "mainClass";
	node = json_object_get_member(pJsonObject, mainClassKey);
	if (node !=NULL) {
	

		if (isprimitive("std::string")) {
			jsonToValue(&mainClass, node, "std::string", "");
		} else {
			
		}
	}
	const gchar *minecraftArgumentsKey = "minecraftArguments";
	node = json_object_get_member(pJsonObject, minecraftArgumentsKey);
	if (node !=NULL) {
	

		if (isprimitive("std::string")) {
			jsonToValue(&minecraftArguments, node, "std::string", "");
		} else {
			
		}
	}
	const gchar *minimumLauncherVersionKey = "minimumLauncherVersion";
	node = json_object_get_member(pJsonObject, minimumLauncherVersionKey);
	if (node !=NULL) {
	

		if (isprimitive("int")) {
			jsonToValue(&minimumLauncherVersion, node, "int", "");
		} else {
			
		}
	}
	const gchar *librariesKey = "libraries";
	node = json_object_get_member(pJsonObject, librariesKey);
	if (node !=NULL) {
	
		{
			JsonArray* arr = json_node_get_array(node);
			JsonNode*  temp_json;
			list<Library> new_list;
			Library inst;
			for (guint i=0;i<json_array_get_length(arr);i++) {
				temp_json = json_array_get_element(arr,i);
				if (isprimitive("Library")) {
					jsonToValue(&inst, temp_json, "Library", "");
				} else {
					
					inst.fromJson(json_to_string(temp_json, false));
					
				}
				new_list.push_back(inst);
			}
			libraries = new_list;
		}
		
	}
}

ArchivedMinecraftVersionInfo::ArchivedMinecraftVersionInfo(char* json)
{
	this->fromJson(json);
}

char*
ArchivedMinecraftVersionInfo::toJson()
{
	JsonObject *pJsonObject = json_object_new();
	JsonNode *node;
	if (isprimitive("std::string")) {
		std::string obj = getId();
		node = converttoJson(&obj, "std::string", "");
	}
	else {
		
	}
	const gchar *idKey = "id";
	json_object_set_member(pJsonObject, idKey, node);
	if (isprimitive("std::string")) {
		std::string obj = getType();
		node = converttoJson(&obj, "std::string", "");
	}
	else {
		
	}
	const gchar *typeKey = "type";
	json_object_set_member(pJsonObject, typeKey, node);
	if (isprimitive("std::string")) {
		std::string obj = getTime();
		node = converttoJson(&obj, "std::string", "");
	}
	else {
		
	}
	const gchar *timeKey = "time";
	json_object_set_member(pJsonObject, timeKey, node);
	if (isprimitive("std::string")) {
		std::string obj = getReleaseTime();
		node = converttoJson(&obj, "std::string", "");
	}
	else {
		
	}
	const gchar *releaseTimeKey = "releaseTime";
	json_object_set_member(pJsonObject, releaseTimeKey, node);
	if (isprimitive("std::string")) {
		std::string obj = getAssets();
		node = converttoJson(&obj, "std::string", "");
	}
	else {
		
	}
	const gchar *assetsKey = "assets";
	json_object_set_member(pJsonObject, assetsKey, node);
	if (isprimitive("AssetIndex")) {
		AssetIndex obj = getAssetIndex();
		node = converttoJson(&obj, "AssetIndex", "");
	}
	else {
		
		AssetIndex obj = static_cast<AssetIndex> (getAssetIndex());
		GError *mygerror;
		mygerror = NULL;
		node = json_from_string(obj.toJson(), &mygerror);
		
	}
	const gchar *assetIndexKey = "assetIndex";
	json_object_set_member(pJsonObject, assetIndexKey, node);
	if (isprimitive("std::string")) {
		std::string obj = getMainClass();
		node = converttoJson(&obj, "std::string", "");
	}
	else {
		
	}
	const gchar *mainClassKey = "mainClass";
	json_object_set_member(pJsonObject, mainClassKey, node);
	if (isprimitive("std::string")) {
		std::string obj = getMinecraftArguments();
		node = converttoJson(&obj, "std::string", "");
	}
	else {
		
	}
	const gchar *minecraftArgumentsKey = "minecraftArguments";
	json_object_set_member(pJsonObject, minecraftArgumentsKey, node);
	if (isprimitive("int")) {
		int obj = getMinimumLauncherVersion();
		node = converttoJson(&obj, "int", "");
	}
	else {
		
	}
	const gchar *minimumLauncherVersionKey = "minimumLauncherVersion";
	json_object_set_member(pJsonObject, minimumLauncherVersionKey, node);
	if (isprimitive("Library")) {
		list<Library> new_list = static_cast<list <Library> > (getLibraries());
		node = converttoJson(&new_list, "Library", "array");
	} else {
		node = json_node_alloc();
		list<Library> new_list = static_cast<list <Library> > (getLibraries());
		JsonArray* json_array = json_array_new();
		GError *mygerror;
		
		for (list<Library>::iterator it = new_list.begin(); it != new_list.end(); it++) {
			mygerror = NULL;
			Library obj = *it;
			JsonNode *node_temp = json_from_string(obj.toJson(), &mygerror);
			json_array_add_element(json_array, node_temp);
			g_clear_error(&mygerror);
		}
		json_node_init_array(node, json_array);
		json_array_unref(json_array);
		
	}


	
	const gchar *librariesKey = "libraries";
	json_object_set_member(pJsonObject, librariesKey, node);
	node = json_node_alloc();
	json_node_init(node, JSON_NODE_OBJECT);
	json_node_take_object(node, pJsonObject);
	char * ret = json_to_string(node, false);
	json_node_free(node);
	return ret;
}

std::string
ArchivedMinecraftVersionInfo::getId()
{
	return id;
}

void
ArchivedMinecraftVersionInfo::setId(std::string  id)
{
	this->id = id;
}

std::string
ArchivedMinecraftVersionInfo::getType()
{
	return type;
}

void
ArchivedMinecraftVersionInfo::setType(std::string  type)
{
	this->type = type;
}

std::string
ArchivedMinecraftVersionInfo::getTime()
{
	return time;
}

void
ArchivedMinecraftVersionInfo::setTime(std::string  time)
{
	this->time = time;
}

std::string
ArchivedMinecraftVersionInfo::getReleaseTime()
{
	return releaseTime;
}

void
ArchivedMinecraftVersionInfo::setReleaseTime(std::string  releaseTime)
{
	this->releaseTime = releaseTime;
}

std::string
ArchivedMinecraftVersionInfo::getAssets()
{
	return assets;
}

void
ArchivedMinecraftVersionInfo::setAssets(std::string  assets)
{
	this->assets = assets;
}

AssetIndex
ArchivedMinecraftVersionInfo::getAssetIndex()
{
	return assetIndex;
}

void
ArchivedMinecraftVersionInfo::setAssetIndex(AssetIndex  assetIndex)
{
	this->assetIndex = assetIndex;
}

std::string
ArchivedMinecraftVersionInfo::getMainClass()
{
	return mainClass;
}

void
ArchivedMinecraftVersionInfo::setMainClass(std::string  mainClass)
{
	this->mainClass = mainClass;
}

std::string
ArchivedMinecraftVersionInfo::getMinecraftArguments()
{
	return minecraftArguments;
}

void
ArchivedMinecraftVersionInfo::setMinecraftArguments(std::string  minecraftArguments)
{
	this->minecraftArguments = minecraftArguments;
}

int
ArchivedMinecraftVersionInfo::getMinimumLauncherVersion()
{
	return minimumLauncherVersion;
}

void
ArchivedMinecraftVersionInfo::setMinimumLauncherVersion(int  minimumLauncherVersion)
{
	this->minimumLauncherVersion = minimumLauncherVersion;
}

std::list<Library>
ArchivedMinecraftVersionInfo::getLibraries()
{
	return libraries;
}

void
ArchivedMinecraftVersionInfo::setLibraries(std::list <Library> libraries)
{
	this->libraries = libraries;
}


