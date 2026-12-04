/*
 * OldSnapshot.h
 *
 * 
 */

#ifndef _OldSnapshot_H_
#define _OldSnapshot_H_


#include <string>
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

class OldSnapshot : public Object {
public:
	/*! \brief Constructor.
	 */
	OldSnapshot();
	OldSnapshot(char* str);

	/*! \brief Destructor.
	 */
	virtual ~OldSnapshot();

	/*! \brief Retrieve a string JSON representation of this class.
	 */
	char* toJson();

	/*! \brief Fills in members of this class from JSON string representing it.
	 */
	void fromJson(char* jsonStr);

	/*! \brief Get PrismLauncher's identifier for the Minecraft version.
	 */
	std::string getId();

	/*! \brief Set PrismLauncher's identifier for the Minecraft version.
	 */
	void setId(std::string  id);
	/*! \brief Get Minecraft Wiki page for the version.
	 */
	std::string getWiki();

	/*! \brief Set Minecraft Wiki page for the version.
	 */
	void setWiki(std::string  wiki);
	/*! \brief Get URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.
	 */
	std::string getUrl();

	/*! \brief Set URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.
	 */
	void setUrl(std::string  url);
	/*! \brief Get SHA-1 digest of the archived client JAR.
	 */
	std::string getSha1();

	/*! \brief Set SHA-1 digest of the archived client JAR.
	 */
	void setSha1(std::string  sha1);
	/*! \brief Get Size of the archived client JAR in bytes.
	 */
	long long getSize();

	/*! \brief Set Size of the archived client JAR in bytes.
	 */
	void setSize(long long  size);
	/*! \brief Get Direct URL of the archived Minecraft client JAR.
	 */
	std::string getJar();

	/*! \brief Set Direct URL of the archived Minecraft client JAR.
	 */
	void setJar(std::string  jar);

private:
	std::string id;
	std::string wiki;
	std::string url;
	std::string sha1;
	long long size;
	std::string jar;
	void __init();
	void __cleanup();

};
}
}

#endif /* _OldSnapshot_H_ */
