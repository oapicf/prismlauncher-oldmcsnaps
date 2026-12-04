
/*
 * ArchivedMinecraftVersionInfo.h
 *
 * Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
 */

#ifndef TINY_CPP_CLIENT_ArchivedMinecraftVersionInfo_H_
#define TINY_CPP_CLIENT_ArchivedMinecraftVersionInfo_H_


#include <string>
#include "bourne/json.hpp"
#include "Helpers.h"
#include "AnyType.h"
#include "AssetIndex.h"
#include "Library.h"
#include <list>
#include <map>

namespace Tiny {


/*! \brief Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
 *
 *  \ingroup Models
 *
 */

class ArchivedMinecraftVersionInfo{
public:

    /*! \brief Constructor.
	 */
    ArchivedMinecraftVersionInfo();
    ArchivedMinecraftVersionInfo(std::string jsonString);


    /*! \brief Destructor.
	 */
    virtual ~ArchivedMinecraftVersionInfo();


    /*! \brief Retrieve a bourne JSON representation of this class.
	 */
    bourne::json toJson();


    /*! \brief Fills in members of this class from bourne JSON object representing it.
	 */
    void fromJson(std::string jsonObj);

	/*! \brief Get 
	 */
	std::string getId();

	/*! \brief Set 
	 */
	void setId(std::string id);
	/*! \brief Get 
	 */
	std::string getType();

	/*! \brief Set 
	 */
	void setType(std::string type);
	/*! \brief Get Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
	 */
	std::string getTime();

	/*! \brief Set Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
	 */
	void setTime(std::string time);
	/*! \brief Get Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
	 */
	std::string getReleaseTime();

	/*! \brief Set Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
	 */
	void setReleaseTime(std::string releaseTime);
	/*! \brief Get 
	 */
	std::string getAssets();

	/*! \brief Set 
	 */
	void setAssets(std::string assets);
	/*! \brief Get 
	 */
	AssetIndex&lt;std::string, AnyType&gt; getAssetIndex();

	/*! \brief Set 
	 */
	void setAssetIndex(AssetIndex&lt;std::string, AnyType&gt; assetIndex);
	/*! \brief Get 
	 */
	std::string getMainClass();

	/*! \brief Set 
	 */
	void setMainClass(std::string mainClass);
	/*! \brief Get Legacy launcher argument template used by older version JSON files.
	 */
	std::string getMinecraftArguments();

	/*! \brief Set Legacy launcher argument template used by older version JSON files.
	 */
	void setMinecraftArguments(std::string minecraftArguments);
	/*! \brief Get 
	 */
	int getMinimumLauncherVersion();

	/*! \brief Set 
	 */
	void setMinimumLauncherVersion(int minimumLauncherVersion);
	/*! \brief Get 
	 */
	std::list<Library&lt;std::string, AnyType&gt;> getLibraries();

	/*! \brief Set 
	 */
	void setLibraries(std::list<Library&lt;std::string, AnyType&gt;> libraries);


    private:
    std::string id{};
    std::string type{};
    std::string time{};
    std::string releaseTime{};
    std::string assets{};
    AssetIndex&lt;std::string, AnyType&gt; assetIndex;
    std::string mainClass{};
    std::string minecraftArguments{};
    int minimumLauncherVersion{};
    std::list<Library&lt;std::string, AnyType&gt;> libraries;
};
}

#endif /* TINY_CPP_CLIENT_ArchivedMinecraftVersionInfo_H_ */
