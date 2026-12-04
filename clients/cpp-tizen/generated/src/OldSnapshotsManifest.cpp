#include <map>
#include <cstdlib>
#include <glib-object.h>
#include <json-glib/json-glib.h>
#include "Helpers.h"


#include "OldSnapshotsManifest.h"

using namespace std;
using namespace Tizen::ArtikCloud;

OldSnapshotsManifest::OldSnapshotsManifest()
{
	//__init();
}

OldSnapshotsManifest::~OldSnapshotsManifest()
{
	//__cleanup();
}

void
OldSnapshotsManifest::__init()
{
	//new std::list()std::list> old_snapshots;
}

void
OldSnapshotsManifest::__cleanup()
{
	//if(old_snapshots != NULL) {
	//old_snapshots.RemoveAll(true);
	//delete old_snapshots;
	//old_snapshots = NULL;
	//}
	//
}

void
OldSnapshotsManifest::fromJson(char* jsonStr)
{
	JsonObject *pJsonObject = json_node_get_object(json_from_string(jsonStr,NULL));
	JsonNode *node;
	const gchar *old_snapshotsKey = "old_snapshots";
	node = json_object_get_member(pJsonObject, old_snapshotsKey);
	if (node !=NULL) {
	
		{
			JsonArray* arr = json_node_get_array(node);
			JsonNode*  temp_json;
			list<OldSnapshot> new_list;
			OldSnapshot inst;
			for (guint i=0;i<json_array_get_length(arr);i++) {
				temp_json = json_array_get_element(arr,i);
				if (isprimitive("OldSnapshot")) {
					jsonToValue(&inst, temp_json, "OldSnapshot", "");
				} else {
					
					inst.fromJson(json_to_string(temp_json, false));
					
				}
				new_list.push_back(inst);
			}
			old_snapshots = new_list;
		}
		
	}
}

OldSnapshotsManifest::OldSnapshotsManifest(char* json)
{
	this->fromJson(json);
}

char*
OldSnapshotsManifest::toJson()
{
	JsonObject *pJsonObject = json_object_new();
	JsonNode *node;
	if (isprimitive("OldSnapshot")) {
		list<OldSnapshot> new_list = static_cast<list <OldSnapshot> > (getOldSnapshots());
		node = converttoJson(&new_list, "OldSnapshot", "array");
	} else {
		node = json_node_alloc();
		list<OldSnapshot> new_list = static_cast<list <OldSnapshot> > (getOldSnapshots());
		JsonArray* json_array = json_array_new();
		GError *mygerror;
		
		for (list<OldSnapshot>::iterator it = new_list.begin(); it != new_list.end(); it++) {
			mygerror = NULL;
			OldSnapshot obj = *it;
			JsonNode *node_temp = json_from_string(obj.toJson(), &mygerror);
			json_array_add_element(json_array, node_temp);
			g_clear_error(&mygerror);
		}
		json_node_init_array(node, json_array);
		json_array_unref(json_array);
		
	}


	
	const gchar *old_snapshotsKey = "old_snapshots";
	json_object_set_member(pJsonObject, old_snapshotsKey, node);
	node = json_node_alloc();
	json_node_init(node, JSON_NODE_OBJECT);
	json_node_take_object(node, pJsonObject);
	char * ret = json_to_string(node, false);
	json_node_free(node);
	return ret;
}

std::list<OldSnapshot>
OldSnapshotsManifest::getOldSnapshots()
{
	return old_snapshots;
}

void
OldSnapshotsManifest::setOldSnapshots(std::list <OldSnapshot> old_snapshots)
{
	this->old_snapshots = old_snapshots;
}


