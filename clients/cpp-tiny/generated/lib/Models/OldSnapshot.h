
/*
 * OldSnapshot.h
 *
 * 
 */

#ifndef TINY_CPP_CLIENT_OldSnapshot_H_
#define TINY_CPP_CLIENT_OldSnapshot_H_


#include <string>
#include "bourne/json.hpp"
#include "Helpers.h"

namespace Tiny {


/*! \brief 
 *
 *  \ingroup Models
 *
 */

class OldSnapshot{
public:

    /*! \brief Constructor.
	 */
    OldSnapshot();
    OldSnapshot(std::string jsonString);


    /*! \brief Destructor.
	 */
    virtual ~OldSnapshot();


    /*! \brief Retrieve a bourne JSON representation of this class.
	 */
    bourne::json toJson();


    /*! \brief Fills in members of this class from bourne JSON object representing it.
	 */
    void fromJson(std::string jsonObj);

	/*! \brief Get PrismLauncher's identifier for the Minecraft version.
	 */
	std::string getId();

	/*! \brief Set PrismLauncher's identifier for the Minecraft version.
	 */
	void setId(std::string id);
	/*! \brief Get Minecraft Wiki page for the version.
	 */
	std::string getWiki();

	/*! \brief Set Minecraft Wiki page for the version.
	 */
	void setWiki(std::string wiki);
	/*! \brief Get URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.
	 */
	std::string getUrl();

	/*! \brief Set URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.
	 */
	void setUrl(std::string url);
	/*! \brief Get SHA-1 digest of the archived client JAR.
	 */
	std::string getSha1();

	/*! \brief Set SHA-1 digest of the archived client JAR.
	 */
	void setSha1(std::string sha1);
	/*! \brief Get Size of the archived client JAR in bytes.
	 */
	long getSize();

	/*! \brief Set Size of the archived client JAR in bytes.
	 */
	void setSize(long size);
	/*! \brief Get Direct URL of the archived Minecraft client JAR.
	 */
	std::string getJar();

	/*! \brief Set Direct URL of the archived Minecraft client JAR.
	 */
	void setJar(std::string jar);


    private:
    std::string id{};
    std::string wiki{};
    std::string url{};
    std::string sha1{};
    long size{};
    std::string jar{};
};
}

#endif /* TINY_CPP_CLIENT_OldSnapshot_H_ */
