#include <map>
#include <cstdlib>
#include <glib-object.h>
#include <json-glib/json-glib.h>
#include "Helpers.h"


#include "Library.h"

using namespace std;
using namespace Tizen::ArtikCloud;

Library::Library()
{
	//__init();
}

Library::~Library()
{
	//__cleanup();
}

void
Library::__init()
{
	//name = std::string();
	//new std::map()std::map> downloads;
	//new std::map()std::map> natives;
	//new std::map()std::map> extract;
	//new std::list()std::list> rules;
}

void
Library::__cleanup()
{
	//if(name != NULL) {
	//
	//delete name;
	//name = NULL;
	//}
	//if(downloads != NULL) {
	//downloads.RemoveAll(true);
	//delete downloads;
	//downloads = NULL;
	//}
	//if(natives != NULL) {
	//natives.RemoveAll(true);
	//delete natives;
	//natives = NULL;
	//}
	//if(extract != NULL) {
	//extract.RemoveAll(true);
	//delete extract;
	//extract = NULL;
	//}
	//if(rules != NULL) {
	//rules.RemoveAll(true);
	//delete rules;
	//rules = NULL;
	//}
	//
}

void
Library::fromJson(char* jsonStr)
{
	JsonObject *pJsonObject = json_node_get_object(json_from_string(jsonStr,NULL));
	JsonNode *node;
	const gchar *nameKey = "name";
	node = json_object_get_member(pJsonObject, nameKey);
	if (node !=NULL) {
	

		if (isprimitive("std::string")) {
			jsonToValue(&name, node, "std::string", "");
		} else {
			
		}
	}
	const gchar *downloadsKey = "downloads";
	node = json_object_get_member(pJsonObject, downloadsKey);
	if (node !=NULL) {
	
		{
			JsonObject* json_obj = json_node_get_object(node);
			map<string,string> new_map;
			json_object_foreach_member(json_obj,helper_func,&new_map);
			downloads = new_map;
		}
		
	}
	const gchar *nativesKey = "natives";
	node = json_object_get_member(pJsonObject, nativesKey);
	if (node !=NULL) {
	
		{
			JsonObject* json_obj = json_node_get_object(node);
			map<string,string> new_map;
			json_object_foreach_member(json_obj,helper_func,&new_map);
			natives = new_map;
		}
		
	}
	const gchar *extractKey = "extract";
	node = json_object_get_member(pJsonObject, extractKey);
	if (node !=NULL) {
	
		{
			JsonObject* json_obj = json_node_get_object(node);
			map<string,string> new_map;
			json_object_foreach_member(json_obj,helper_func,&new_map);
			extract = new_map;
		}
		
	}
	const gchar *rulesKey = "rules";
	node = json_object_get_member(pJsonObject, rulesKey);
	if (node !=NULL) {
	
		{
			JsonArray* arr = json_node_get_array(node);
			JsonNode*  temp_json;
			list<std::map> new_list;
			std::map inst;
			for (guint i=0;i<json_array_get_length(arr);i++) {
				temp_json = json_array_get_element(arr,i);
				if (isprimitive("std::map")) {
					jsonToValue(&inst, temp_json, "std::map", "");
				} else {
					
					inst.fromJson(json_to_string(temp_json, false));
					
				}
				new_list.push_back(inst);
			}
			rules = new_list;
		}
		
	}
}

Library::Library(char* json)
{
	this->fromJson(json);
}

char*
Library::toJson()
{
	JsonObject *pJsonObject = json_object_new();
	JsonNode *node;
	if (isprimitive("std::string")) {
		std::string obj = getName();
		node = converttoJson(&obj, "std::string", "");
	}
	else {
		
	}
	const gchar *nameKey = "name";
	json_object_set_member(pJsonObject, nameKey, node);


	{
		JsonObject* json_obj;
		map<string, string> new_list = static_cast<map <string, string> > (getDownloads());
		json_obj = json_object_new();
		for (map<string, string>::iterator it = new_list.begin(); it != new_list.end(); it++) {
			string obj = (*it).first;
			string obj2 = (*it).second;
			JsonNode* tempnode = json_from_string(obj2.c_str(),NULL);
			json_object_set_member(json_obj, obj.c_str(), tempnode);
		}
	node = json_node_alloc();
	json_node_init_object(node, json_obj);
	json_object_unref(json_obj);
	}

	const gchar *downloadsKey = "downloads";
	json_object_set_member(pJsonObject, downloadsKey, node);


	{
		JsonObject* json_obj;
		map<string, string> new_list = static_cast<map <string, string> > (getNatives());
		json_obj = json_object_new();
		for (map<string, string>::iterator it = new_list.begin(); it != new_list.end(); it++) {
			string obj = (*it).first;
			string obj2 = (*it).second;
			JsonNode* tempnode = json_from_string(obj2.c_str(),NULL);
			json_object_set_member(json_obj, obj.c_str(), tempnode);
		}
	node = json_node_alloc();
	json_node_init_object(node, json_obj);
	json_object_unref(json_obj);
	}

	const gchar *nativesKey = "natives";
	json_object_set_member(pJsonObject, nativesKey, node);


	{
		JsonObject* json_obj;
		map<string, string> new_list = static_cast<map <string, string> > (getExtract());
		json_obj = json_object_new();
		for (map<string, string>::iterator it = new_list.begin(); it != new_list.end(); it++) {
			string obj = (*it).first;
			string obj2 = (*it).second;
			JsonNode* tempnode = json_from_string(obj2.c_str(),NULL);
			json_object_set_member(json_obj, obj.c_str(), tempnode);
		}
	node = json_node_alloc();
	json_node_init_object(node, json_obj);
	json_object_unref(json_obj);
	}

	const gchar *extractKey = "extract";
	json_object_set_member(pJsonObject, extractKey, node);
	if (isprimitive("std::map")) {
		list<std::map> new_list = static_cast<list <std::map> > (getRules());
		node = converttoJson(&new_list, "std::map", "array");
	} else {
		node = json_node_alloc();
		list<std::map> new_list = static_cast<list <std::map> > (getRules());
		JsonArray* json_array = json_array_new();
		GError *mygerror;
		
		for (list<std::map>::iterator it = new_list.begin(); it != new_list.end(); it++) {
			mygerror = NULL;
			std::map obj = *it;
			JsonNode *node_temp = json_from_string(obj.toJson(), &mygerror);
			json_array_add_element(json_array, node_temp);
			g_clear_error(&mygerror);
		}
		json_node_init_array(node, json_array);
		json_array_unref(json_array);
		
	}


	
	const gchar *rulesKey = "rules";
	json_object_set_member(pJsonObject, rulesKey, node);
	node = json_node_alloc();
	json_node_init(node, JSON_NODE_OBJECT);
	json_node_take_object(node, pJsonObject);
	char * ret = json_to_string(node, false);
	json_node_free(node);
	return ret;
}

std::string
Library::getName()
{
	return name;
}

void
Library::setName(std::string  name)
{
	this->name = name;
}

std::map<string, string>
Library::getDownloads()
{
	return downloads;
}

void
Library::setDownloads(std::map <string, string> downloads)
{
	this->downloads = downloads;
}

std::map<string, string>
Library::getNatives()
{
	return natives;
}

void
Library::setNatives(std::map <string, string> natives)
{
	this->natives = natives;
}

std::map<string, string>
Library::getExtract()
{
	return extract;
}

void
Library::setExtract(std::map <string, string> extract)
{
	this->extract = extract;
}

std::list<std::map>
Library::getRules()
{
	return rules;
}

void
Library::setRules(std::list <std::map> rules)
{
	this->rules = rules;
}


