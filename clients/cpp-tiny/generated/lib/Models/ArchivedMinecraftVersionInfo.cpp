

#include "ArchivedMinecraftVersionInfo.h"

using namespace Tiny;

ArchivedMinecraftVersionInfo::ArchivedMinecraftVersionInfo()
{
	id = std::string();
	type = std::string();
	time = std::string();
	releaseTime = std::string();
	assets = std::string();
	assetIndex = AssetIndex();
	mainClass = std::string();
	minecraftArguments = std::string();
	minimumLauncherVersion = int(0);
	libraries = std::list<Library>();
}

ArchivedMinecraftVersionInfo::ArchivedMinecraftVersionInfo(std::string jsonString)
{
	this->fromJson(jsonString);
}

ArchivedMinecraftVersionInfo::~ArchivedMinecraftVersionInfo()
{

}

void
ArchivedMinecraftVersionInfo::fromJson(std::string jsonObj)
{
    bourne::json object = bourne::json::parse(jsonObj);

    const char *idKey = "id";

    if(object.has_key(idKey))
    {
        bourne::json value = object[idKey];



        jsonToValue(&id, value, "std::string");


    }

    const char *typeKey = "type";

    if(object.has_key(typeKey))
    {
        bourne::json value = object[typeKey];



        jsonToValue(&type, value, "std::string");


    }

    const char *timeKey = "time";

    if(object.has_key(timeKey))
    {
        bourne::json value = object[timeKey];



        jsonToValue(&time, value, "std::string");


    }

    const char *releaseTimeKey = "releaseTime";

    if(object.has_key(releaseTimeKey))
    {
        bourne::json value = object[releaseTimeKey];



        jsonToValue(&releaseTime, value, "std::string");


    }

    const char *assetsKey = "assets";

    if(object.has_key(assetsKey))
    {
        bourne::json value = object[assetsKey];



        jsonToValue(&assets, value, "std::string");


    }

    const char *assetIndexKey = "assetIndex";

    if(object.has_key(assetIndexKey))
    {
        bourne::json value = object[assetIndexKey];




        AssetIndex* obj = &assetIndex;
		obj->fromJson(value.dump());

    }

    const char *mainClassKey = "mainClass";

    if(object.has_key(mainClassKey))
    {
        bourne::json value = object[mainClassKey];



        jsonToValue(&mainClass, value, "std::string");


    }

    const char *minecraftArgumentsKey = "minecraftArguments";

    if(object.has_key(minecraftArgumentsKey))
    {
        bourne::json value = object[minecraftArgumentsKey];



        jsonToValue(&minecraftArguments, value, "std::string");


    }

    const char *minimumLauncherVersionKey = "minimumLauncherVersion";

    if(object.has_key(minimumLauncherVersionKey))
    {
        bourne::json value = object[minimumLauncherVersionKey];



        jsonToValue(&minimumLauncherVersion, value, "int");


    }

    const char *librariesKey = "libraries";

    if(object.has_key(librariesKey))
    {
        bourne::json value = object[librariesKey];


        std::list<Library&lt;std::string, AnyType&gt;> libraries_list;
        Library&lt;std::string, AnyType&gt; element;
        for(auto& var : value.array_range())
        {


            element.fromJson(var.dump());

            libraries_list.push_back(element);
        }
        libraries = libraries_list;


    }


}

bourne::json
ArchivedMinecraftVersionInfo::toJson()
{
    bourne::json object = bourne::json::object();





    object["id"] = getId();






    object["type"] = getType();






    object["time"] = getTime();






    object["releaseTime"] = getReleaseTime();






    object["assets"] = getAssets();







	object["assetIndex"] = getAssetIndex().toJson();





    object["mainClass"] = getMainClass();






    object["minecraftArguments"] = getMinecraftArguments();






    object["minimumLauncherVersion"] = getMinimumLauncherVersion();





    std::list<Library&lt;std::string, AnyType&gt;> libraries_list = getLibraries();
    bourne::json libraries_arr = bourne::json::array();

    for(auto& var : libraries_list)
    {
        Library&lt;std::string, AnyType&gt; obj = var;
        libraries_arr.append(obj.toJson());
    }
    object["libraries"] = libraries_arr;




    return object;

}

std::string
ArchivedMinecraftVersionInfo::getId()
{
	return id;
}

void
ArchivedMinecraftVersionInfo::setId(std::string id)
{
	this->id = id;
}

std::string
ArchivedMinecraftVersionInfo::getType()
{
	return type;
}

void
ArchivedMinecraftVersionInfo::setType(std::string type)
{
	this->type = type;
}

std::string
ArchivedMinecraftVersionInfo::getTime()
{
	return time;
}

void
ArchivedMinecraftVersionInfo::setTime(std::string time)
{
	this->time = time;
}

std::string
ArchivedMinecraftVersionInfo::getReleaseTime()
{
	return releaseTime;
}

void
ArchivedMinecraftVersionInfo::setReleaseTime(std::string releaseTime)
{
	this->releaseTime = releaseTime;
}

std::string
ArchivedMinecraftVersionInfo::getAssets()
{
	return assets;
}

void
ArchivedMinecraftVersionInfo::setAssets(std::string assets)
{
	this->assets = assets;
}

AssetIndex&lt;std::string, AnyType&gt;
ArchivedMinecraftVersionInfo::getAssetIndex()
{
	return assetIndex;
}

void
ArchivedMinecraftVersionInfo::setAssetIndex(AssetIndex&lt;std::string, AnyType&gt; assetIndex)
{
	this->assetIndex = assetIndex;
}

std::string
ArchivedMinecraftVersionInfo::getMainClass()
{
	return mainClass;
}

void
ArchivedMinecraftVersionInfo::setMainClass(std::string mainClass)
{
	this->mainClass = mainClass;
}

std::string
ArchivedMinecraftVersionInfo::getMinecraftArguments()
{
	return minecraftArguments;
}

void
ArchivedMinecraftVersionInfo::setMinecraftArguments(std::string minecraftArguments)
{
	this->minecraftArguments = minecraftArguments;
}

int
ArchivedMinecraftVersionInfo::getMinimumLauncherVersion()
{
	return minimumLauncherVersion;
}

void
ArchivedMinecraftVersionInfo::setMinimumLauncherVersion(int minimumLauncherVersion)
{
	this->minimumLauncherVersion = minimumLauncherVersion;
}

std::list<Library&lt;std::string, AnyType&gt;>
ArchivedMinecraftVersionInfo::getLibraries()
{
	return libraries;
}

void
ArchivedMinecraftVersionInfo::setLibraries(std::list<Library&lt;std::string, AnyType&gt;> libraries)
{
	this->libraries = libraries;
}



