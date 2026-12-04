
/*
 * AssetIndex.h
 *
 * Reference to the Minecraft asset index used by the version.
 */

#ifndef TINY_CPP_CLIENT_AssetIndex_H_
#define TINY_CPP_CLIENT_AssetIndex_H_


#include <string>
#include "bourne/json.hpp"
#include "Helpers.h"
#include "AnyType.h"
#include <map>

namespace Tiny {


/*! \brief Reference to the Minecraft asset index used by the version.
 *
 *  \ingroup Models
 *
 */

class AssetIndex{
public:

    /*! \brief Constructor.
	 */
    AssetIndex();
    AssetIndex(std::string jsonString);


    /*! \brief Destructor.
	 */
    virtual ~AssetIndex();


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
	std::string getSha1();

	/*! \brief Set 
	 */
	void setSha1(std::string sha1);
	/*! \brief Get 
	 */
	long getSize();

	/*! \brief Set 
	 */
	void setSize(long size);
	/*! \brief Get 
	 */
	long getTotalSize();

	/*! \brief Set 
	 */
	void setTotalSize(long totalSize);
	/*! \brief Get 
	 */
	std::string getUrl();

	/*! \brief Set 
	 */
	void setUrl(std::string url);


    private:
    std::string id{};
    std::string sha1{};
    long size{};
    long totalSize{};
    std::string url{};
};
}

#endif /* TINY_CPP_CLIENT_AssetIndex_H_ */
