/*
 * OldSnapshotsManifest.h
 *
 * 
 */

#ifndef _OldSnapshotsManifest_H_
#define _OldSnapshotsManifest_H_


#include <string>
#include "OldSnapshot.h"
#include <list>
#include "Object.h"

/** \defgroup Models Data Structures for API
 *  Classes containing all the Data Structures needed for calling/returned by API endpoints
 *
 */

namespace Tizen {
namespace ArtikCloud {


/*! \brief 
 *
 *  \ingroup Models
 *
 */

class OldSnapshotsManifest : public Object {
public:
	/*! \brief Constructor.
	 */
	OldSnapshotsManifest();
	OldSnapshotsManifest(char* str);

	/*! \brief Destructor.
	 */
	virtual ~OldSnapshotsManifest();

	/*! \brief Retrieve a string JSON representation of this class.
	 */
	char* toJson();

	/*! \brief Fills in members of this class from JSON string representing it.
	 */
	void fromJson(char* jsonStr);

	/*! \brief Get 
	 */
	std::list<OldSnapshot> getOldSnapshots();

	/*! \brief Set 
	 */
	void setOldSnapshots(std::list <OldSnapshot> old_snapshots);

private:
	std::list <OldSnapshot>old_snapshots;
	void __init();
	void __cleanup();

};
}
}

#endif /* _OldSnapshotsManifest_H_ */
