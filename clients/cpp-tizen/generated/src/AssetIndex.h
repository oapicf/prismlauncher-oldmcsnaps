/*
 * AssetIndex.h
 *
 * Reference to the Minecraft asset index used by the version.
 */

#ifndef _AssetIndex_H_
#define _AssetIndex_H_


#include <string>
#include "AnyType.h"
#include <map>
#include "Object.h"

/** \defgroup Models Data Structures for API
 *  Classes containing all the Data Structures needed for calling/returned by API endpoints
 *
 */

namespace Tizen {
namespace ArtikCloud {


/*! \brief Reference to the Minecraft asset index used by the version.
 *
 *  \ingroup Models
 *
 */

class AssetIndex : public Object {
public:
	/*! \brief Constructor.
	 */
	AssetIndex();
	AssetIndex(char* str);

	/*! \brief Destructor.
	 */
	virtual ~AssetIndex();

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
	std::string getSha1();

	/*! \brief Set 
	 */
	void setSha1(std::string  sha1);
	/*! \brief Get 
	 */
	long long getSize();

	/*! \brief Set 
	 */
	void setSize(long long  size);
	/*! \brief Get 
	 */
	long long getTotalSize();

	/*! \brief Set 
	 */
	void setTotalSize(long long  totalSize);
	/*! \brief Get 
	 */
	std::string getUrl();

	/*! \brief Set 
	 */
	void setUrl(std::string  url);

private:
	std::string id;
	std::string sha1;
	long long size;
	long long totalSize;
	std::string url;
	void __init();
	void __cleanup();

};
}
}

#endif /* _AssetIndex_H_ */
