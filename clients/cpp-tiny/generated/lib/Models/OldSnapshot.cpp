

#include "OldSnapshot.h"

using namespace Tiny;

OldSnapshot::OldSnapshot()
{
	id = std::string();
	wiki = std::string();
	url = std::string();
	sha1 = std::string();
	size = long(0);
	jar = std::string();
}

OldSnapshot::OldSnapshot(std::string jsonString)
{
	this->fromJson(jsonString);
}

OldSnapshot::~OldSnapshot()
{

}

void
OldSnapshot::fromJson(std::string jsonObj)
{
    bourne::json object = bourne::json::parse(jsonObj);

    const char *idKey = "id";

    if(object.has_key(idKey))
    {
        bourne::json value = object[idKey];



        jsonToValue(&id, value, "std::string");


    }

    const char *wikiKey = "wiki";

    if(object.has_key(wikiKey))
    {
        bourne::json value = object[wikiKey];



        jsonToValue(&wiki, value, "std::string");


    }

    const char *urlKey = "url";

    if(object.has_key(urlKey))
    {
        bourne::json value = object[urlKey];



        jsonToValue(&url, value, "std::string");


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

    const char *jarKey = "jar";

    if(object.has_key(jarKey))
    {
        bourne::json value = object[jarKey];



        jsonToValue(&jar, value, "std::string");


    }


}

bourne::json
OldSnapshot::toJson()
{
    bourne::json object = bourne::json::object();





    object["id"] = getId();






    object["wiki"] = getWiki();






    object["url"] = getUrl();






    object["sha1"] = getSha1();






    object["size"] = getSize();






    object["jar"] = getJar();



    return object;

}

std::string
OldSnapshot::getId()
{
	return id;
}

void
OldSnapshot::setId(std::string id)
{
	this->id = id;
}

std::string
OldSnapshot::getWiki()
{
	return wiki;
}

void
OldSnapshot::setWiki(std::string wiki)
{
	this->wiki = wiki;
}

std::string
OldSnapshot::getUrl()
{
	return url;
}

void
OldSnapshot::setUrl(std::string url)
{
	this->url = url;
}

std::string
OldSnapshot::getSha1()
{
	return sha1;
}

void
OldSnapshot::setSha1(std::string sha1)
{
	this->sha1 = sha1;
}

long
OldSnapshot::getSize()
{
	return size;
}

void
OldSnapshot::setSize(long size)
{
	this->size = size;
}

std::string
OldSnapshot::getJar()
{
	return jar;
}

void
OldSnapshot::setJar(std::string jar)
{
	this->jar = jar;
}



