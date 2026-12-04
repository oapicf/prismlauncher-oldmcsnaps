
/*
 * OldSnapshotsManifest.h
 *
 * 
 */

#ifndef TINY_CPP_CLIENT_OldSnapshotsManifest_H_
#define TINY_CPP_CLIENT_OldSnapshotsManifest_H_


#include <string>
#include "bourne/json.hpp"
#include "Helpers.h"
#include "OldSnapshot.h"
#include <list>

namespace Tiny {


/*! \brief 
 *
 *  \ingroup Models
 *
 */

class OldSnapshotsManifest{
public:

    /*! \brief Constructor.
	 */
    OldSnapshotsManifest();
    OldSnapshotsManifest(std::string jsonString);


    /*! \brief Destructor.
	 */
    virtual ~OldSnapshotsManifest();


    /*! \brief Retrieve a bourne JSON representation of this class.
	 */
    bourne::json toJson();


    /*! \brief Fills in members of this class from bourne JSON object representing it.
	 */
    void fromJson(std::string jsonObj);

	/*! \brief Get 
	 */
	std::list<OldSnapshot> getOldSnapshots();

	/*! \brief Set 
	 */
	void setOldSnapshots(std::list<OldSnapshot> old_snapshots);


    private:
    std::list<OldSnapshot> old_snapshots;
};
}

#endif /* TINY_CPP_CLIENT_OldSnapshotsManifest_H_ */
