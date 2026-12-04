#include <map>
#include <cstdlib>
#include <glib-object.h>
#include <json-glib/json-glib.h>
#include "Helpers.h"


#include "OldSnapshot.h"

using namespace std;
using namespace Tizen::ArtikCloud;

OldSnapshot::OldSnapshot()
{
	//__init();
}

OldSnapshot::~OldSnapshot()
{
	//__cleanup();
}

void
OldSnapshot::__init()
{
	//id = std::string();
	//wiki = std::string();
	//url = std::string();
	//sha1 = std::string();
	//size = long(0);
	//jar = std::string();
}

void
OldSnapshot::__cleanup()
{
	//if(id != NULL) {
	//
	//delete id;
	//id = NULL;
	//}
	//if(wiki != NULL) {
	//
	//delete wiki;
	//wiki = NULL;
	//}
	//if(url != NULL) {
	//
	//delete url;
	//url = NULL;
	//}
	//if(sha1 != NULL) {
	//
	//delete sha1;
	//sha1 = NULL;
	//}
	//if(size != NULL) {
	//
	//delete size;
	//size = NULL;
	//}
	//if(jar != NULL) {
	//
	//delete jar;
	//jar = NULL;
	//}
	//
}

void
OldSnapshot::fromJson(char* jsonStr)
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
	const gchar *wikiKey = "wiki";
	node = json_object_get_member(pJsonObject, wikiKey);
	if (node !=NULL) {
	

		if (isprimitive("std::string")) {
			jsonToValue(&wiki, node, "std::string", "");
		} else {
			
		}
	}
	const gchar *urlKey = "url";
	node = json_object_get_member(pJsonObject, urlKey);
	if (node !=NULL) {
	

		if (isprimitive("std::string")) {
			jsonToValue(&url, node, "std::string", "");
		} else {
			
		}
	}
	const gchar *sha1Key = "sha1";
	node = json_object_get_member(pJsonObject, sha1Key);
	if (node !=NULL) {
	

		if (isprimitive("std::string")) {
			jsonToValue(&sha1, node, "std::string", "");
		} else {
			
		}
	}
	const gchar *sizeKey = "size";
	node = json_object_get_member(pJsonObject, sizeKey);
	if (node !=NULL) {
	

		if (isprimitive("long long")) {
			jsonToValue(&size, node, "long long", "");
		} else {
			
		}
	}
	const gchar *jarKey = "jar";
	node = json_object_get_member(pJsonObject, jarKey);
	if (node !=NULL) {
	

		if (isprimitive("std::string")) {
			jsonToValue(&jar, node, "std::string", "");
		} else {
			
		}
	}
}

OldSnapshot::OldSnapshot(char* json)
{
	this->fromJson(json);
}

char*
OldSnapshot::toJson()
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
		std::string obj = getWiki();
		node = converttoJson(&obj, "std::string", "");
	}
	else {
		
	}
	const gchar *wikiKey = "wiki";
	json_object_set_member(pJsonObject, wikiKey, node);
	if (isprimitive("std::string")) {
		std::string obj = getUrl();
		node = converttoJson(&obj, "std::string", "");
	}
	else {
		
	}
	const gchar *urlKey = "url";
	json_object_set_member(pJsonObject, urlKey, node);
	if (isprimitive("std::string")) {
		std::string obj = getSha1();
		node = converttoJson(&obj, "std::string", "");
	}
	else {
		
	}
	const gchar *sha1Key = "sha1";
	json_object_set_member(pJsonObject, sha1Key, node);
	if (isprimitive("long long")) {
		long long obj = getSize();
		node = converttoJson(&obj, "long long", "");
	}
	else {
		
	}
	const gchar *sizeKey = "size";
	json_object_set_member(pJsonObject, sizeKey, node);
	if (isprimitive("std::string")) {
		std::string obj = getJar();
		node = converttoJson(&obj, "std::string", "");
	}
	else {
		
	}
	const gchar *jarKey = "jar";
	json_object_set_member(pJsonObject, jarKey, node);
	node = json_node_alloc();
	json_node_init(node, JSON_NODE_OBJECT);
	json_node_take_object(node, pJsonObject);
	char * ret = json_to_string(node, false);
	json_node_free(node);
	return ret;
}

std::string
OldSnapshot::getId()
{
	return id;
}

void
OldSnapshot::setId(std::string  id)
{
	this->id = id;
}

std::string
OldSnapshot::getWiki()
{
	return wiki;
}

void
OldSnapshot::setWiki(std::string  wiki)
{
	this->wiki = wiki;
}

std::string
OldSnapshot::getUrl()
{
	return url;
}

void
OldSnapshot::setUrl(std::string  url)
{
	this->url = url;
}

std::string
OldSnapshot::getSha1()
{
	return sha1;
}

void
OldSnapshot::setSha1(std::string  sha1)
{
	this->sha1 = sha1;
}

long long
OldSnapshot::getSize()
{
	return size;
}

void
OldSnapshot::setSize(long long  size)
{
	this->size = size;
}

std::string
OldSnapshot::getJar()
{
	return jar;
}

void
OldSnapshot::setJar(std::string  jar)
{
	this->jar = jar;
}


