/*
 * ArchivedMinecraftVersionInfo.h
 *
 * Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
 */

#ifndef _ArchivedMinecraftVersionInfo_H_
#define _ArchivedMinecraftVersionInfo_H_


#include <string>
#include "AnyType.h"
#include "AssetIndex.h"
#include "Library.h"
#include <list>
#include <map>
#include "Object.h"

/** \defgroup Models Data Structures for API
 *  Classes containing all the Data Structures needed for calling/returned by API endpoints
 *
 */

namespace Tizen {
namespace ArtikCloud {


/*! \brief Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
 *
 *  \ingroup Models
 *
 */

class ArchivedMinecraftVersionInfo : public Object {
public:
	/*! \brief Constructor.
	 */
	ArchivedMinecraftVersionInfo();
	ArchivedMinecraftVersionInfo(char* str);

	/*! \brief Destructor.
	 */
	virtual ~ArchivedMinecraftVersionInfo();

	/*! \brief Retrieve a string JSON representation of this class.
	 */
	char* toJson();

	/*! \brief Fills in members of this class from JSON string representing it.
	 */
	void fromJson(char* jsonStr);

	/*! \brief Get 
	 */
	std::string getId();

	/*! \brief Set 
	 */
	void setId(std::string  id);
	/*! \brief Get 
	 */
	std::string getType();

	/*! \brief Set 
	 */
	void setType(std::string  type);
	/*! \brief Get Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
	 */
	std::string getTime();

	/*! \brief Set Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
	 */
	void setTime(std::string  time);
	/*! \brief Get Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
	 */
	std::string getReleaseTime();

	/*! \brief Set Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
	 */
	void setReleaseTime(std::string  releaseTime);
	/*! \brief Get 
	 */
	std::string getAssets();

	/*! \brief Set 
	 */
	void setAssets(std::string  assets);
	/*! \brief Get 
	 */
	AssetIndex getAssetIndex();

	/*! \brief Set 
	 */
	void setAssetIndex(AssetIndex  assetIndex);
	/*! \brief Get 
	 */
	std::string getMainClass();

	/*! \brief Set 
	 */
	void setMainClass(std::string  mainClass);
	/*! \brief Get Legacy launcher argument template used by older version JSON files.
	 */
	std::string getMinecraftArguments();

	/*! \brief Set Legacy launcher argument template used by older version JSON files.
	 */
	void setMinecraftArguments(std::string  minecraftArguments);
	/*! \brief Get 
	 */
	int getMinimumLauncherVersion();

	/*! \brief Set 
	 */
	void setMinimumLauncherVersion(int  minimumLauncherVersion);
	/*! \brief Get 
	 */
	std::list<Library> getLibraries();

	/*! \brief Set 
	 */
	void setLibraries(std::list <Library> libraries);

private:
	std::string id;
	std::string type;
	std::string time;
	std::string releaseTime;
	std::string assets;
	AssetIndex assetIndex;
	std::string mainClass;
	std::string minecraftArguments;
	int minimumLauncherVersion;
	std::list <Library>libraries;
	void __init();
	void __cleanup();

};
}
}

#endif /* _ArchivedMinecraftVersionInfo_H_ */
