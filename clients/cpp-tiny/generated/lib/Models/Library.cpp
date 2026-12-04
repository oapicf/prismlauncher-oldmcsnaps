

#include "Library.h"

using namespace Tiny;

Library::Library()
{
	name = std::string();
	downloads = null<AnyType>();
	natives = null<std::string>();
	extract = null<AnyType>();
	rules = std::list<std::map>();
}

Library::Library(std::string jsonString)
{
	this->fromJson(jsonString);
}

Library::~Library()
{

}

void
Library::fromJson(std::string jsonObj)
{
    bourne::json object = bourne::json::parse(jsonObj);

    const char *nameKey = "name";

    if(object.has_key(nameKey))
    {
        bourne::json value = object[nameKey];



        jsonToValue(&name, value, "std::string");


    }

    const char *downloadsKey = "downloads";

    if(object.has_key(downloadsKey))
    {
        bourne::json value = object[downloadsKey];


    }

    const char *nativesKey = "natives";

    if(object.has_key(nativesKey))
    {
        bourne::json value = object[nativesKey];


    }

    const char *extractKey = "extract";

    if(object.has_key(extractKey))
    {
        bourne::json value = object[extractKey];


    }

    const char *rulesKey = "rules";

    if(object.has_key(rulesKey))
    {
        bourne::json value = object[rulesKey];


        std::list<std::map&lt;std::string, AnyType&gt;> rules_list;
        std::map&lt;std::string, AnyType&gt; element;
        for(auto& var : value.array_range())
        {


            element.fromJson(var.dump());

            rules_list.push_back(element);
        }
        rules = rules_list;


    }


}

bourne::json
Library::toJson()
{
    bourne::json object = bourne::json::object();





    object["name"] = getName();














    std::list<std::map&lt;std::string, AnyType&gt;> rules_list = getRules();
    bourne::json rules_arr = bourne::json::array();

    for(auto& var : rules_list)
    {
        std::map&lt;std::string, AnyType&gt; obj = var;
        rules_arr.append(obj.toJson());
    }
    object["rules"] = rules_arr;




    return object;

}

std::string
Library::getName()
{
	return name;
}

void
Library::setName(std::string name)
{
	this->name = name;
}

std::map<std::string, AnyType>
Library::getDownloads()
{
	return downloads;
}

void
Library::setDownloads(std::map<std::string, AnyType> downloads)
{
	this->downloads = downloads;
}

std::map<std::string, std::string>
Library::getNatives()
{
	return natives;
}

void
Library::setNatives(std::map<std::string, std::string> natives)
{
	this->natives = natives;
}

std::map<std::string, AnyType>
Library::getExtract()
{
	return extract;
}

void
Library::setExtract(std::map<std::string, AnyType> extract)
{
	this->extract = extract;
}

std::list<std::map&lt;std::string, AnyType&gt;>
Library::getRules()
{
	return rules;
}

void
Library::setRules(std::list<std::map&lt;std::string, AnyType&gt;> rules)
{
	this->rules = rules;
}



