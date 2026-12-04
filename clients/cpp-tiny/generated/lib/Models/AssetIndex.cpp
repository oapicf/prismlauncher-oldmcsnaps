

#include "AssetIndex.h"

using namespace Tiny;

AssetIndex::AssetIndex()
{
	id = std::string();
	sha1 = std::string();
	size = long(0);
	totalSize = long(0);
	url = std::string();
}

AssetIndex::AssetIndex(std::string jsonString)
{
	this->fromJson(jsonString);
}

AssetIndex::~AssetIndex()
{

}

void
AssetIndex::fromJson(std::string jsonObj)
{
    bourne::json object = bourne::json::parse(jsonObj);

    const char *idKey = "id";

    if(object.has_key(idKey))
    {
        bourne::json value = object[idKey];



        jsonToValue(&id, value, "std::string");


    }

    const char *sha1Key = "sha1";

    if(object.has_key(sha1Key))
    {
        bourne::json value = object[sha1Key];



        jsonToValue(&sha1, value, "std::string");


    }

    const char *sizeKey = "size";

    if(object.has_key(sizeKey))
    {
        bourne::json value = object[sizeKey];



        jsonToValue(&size, value, "long");


    }

    const char *totalSizeKey = "totalSize";

    if(object.has_key(totalSizeKey))
    {
        bourne::json value = object[totalSizeKey];



        jsonToValue(&totalSize, value, "long");


    }

    const char *urlKey = "url";

    if(object.has_key(urlKey))
    {
        bourne::json value = object[urlKey];



        jsonToValue(&url, value, "std::string");


    }


}

bourne::json
AssetIndex::toJson()
{
    bourne::json object = bourne::json::object();





    object["id"] = getId();






    object["sha1"] = getSha1();






    object["size"] = getSize();






    object["totalSize"] = getTotalSize();






    object["url"] = getUrl();



    return object;

}

std::string
AssetIndex::getId()
{
	return id;
}

void
AssetIndex::setId(std::string id)
{
	this->id = id;
}

std::string
AssetIndex::getSha1()
{
	return sha1;
}

void
AssetIndex::setSha1(std::string sha1)
{
	this->sha1 = sha1;
}

long
AssetIndex::getSize()
{
	return size;
}

void
AssetIndex::setSize(long size)
{
	this->size = size;
}

long
AssetIndex::getTotalSize()
{
	return totalSize;
}

void
AssetIndex::setTotalSize(long totalSize)
{
	this->totalSize = totalSize;
}

std::string
AssetIndex::getUrl()
{
	return url;
}

void
AssetIndex::setUrl(std::string url)
{
	this->url = url;
}



