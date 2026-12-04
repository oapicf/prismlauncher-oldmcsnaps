

#include "OldSnapshotsManifest.h"

using namespace Tiny;

OldSnapshotsManifest::OldSnapshotsManifest()
{
	old_snapshots = std::list<OldSnapshot>();
}

OldSnapshotsManifest::OldSnapshotsManifest(std::string jsonString)
{
	this->fromJson(jsonString);
}

OldSnapshotsManifest::~OldSnapshotsManifest()
{

}

void
OldSnapshotsManifest::fromJson(std::string jsonObj)
{
    bourne::json object = bourne::json::parse(jsonObj);

    const char *old_snapshotsKey = "old_snapshots";

    if(object.has_key(old_snapshotsKey))
    {
        bourne::json value = object[old_snapshotsKey];


        std::list<OldSnapshot> old_snapshots_list;
        OldSnapshot element;
        for(auto& var : value.array_range())
        {


            element.fromJson(var.dump());

            old_snapshots_list.push_back(element);
        }
        old_snapshots = old_snapshots_list;


    }


}

bourne::json
OldSnapshotsManifest::toJson()
{
    bourne::json object = bourne::json::object();




    std::list<OldSnapshot> old_snapshots_list = getOldSnapshots();
    bourne::json old_snapshots_arr = bourne::json::array();

    for(auto& var : old_snapshots_list)
    {
        OldSnapshot obj = var;
        old_snapshots_arr.append(obj.toJson());
    }
    object["old_snapshots"] = old_snapshots_arr;




    return object;

}

std::list<OldSnapshot>
OldSnapshotsManifest::getOldSnapshots()
{
	return old_snapshots;
}

void
OldSnapshotsManifest::setOldSnapshots(std::list<OldSnapshot> old_snapshots)
{
	this->old_snapshots = old_snapshots;
}



