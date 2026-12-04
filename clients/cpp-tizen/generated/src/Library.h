/*
 * Library.h
 *
 * Library dependency of the Minecraft version. Legacy fields such as &#x60;natives&#x60;, &#x60;extract&#x60; and &#x60;rules&#x60; vary between versions and are kept loosely typed.
 */

#ifndef _Library_H_
#define _Library_H_


#include <string>
#include "AnyType.h"
#include <list>
#include <map>
#include "Object.h"

/** \defgroup Models Data Structures for API
 *  Classes containing all the Data Structures needed for calling/returned by API endpoints
 *
 */

namespace Tizen {
namespace ArtikCloud {


/*! \brief Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.
 *
 *  \ingroup Models
 *
 */

class Library : public Object {
public:
	/*! \brief Constructor.
	 */
	Library();
	Library(char* str);

	/*! \brief Destructor.
	 */
	virtual ~Library();

	/*! \brief Retrieve a string JSON representation of this class.
	 */
	char* toJson();

	/*! \brief Fills in members of this class from JSON string representing it.
	 */
	void fromJson(char* jsonStr);

	/*! \brief Get Maven-style coordinate of the library.
	 */
	std::string getName();

	/*! \brief Set Maven-style coordinate of the library.
	 */
	void setName(std::string  name);
	/*! \brief Get 
	 */
	std::map<std::string, std::string> getDownloads();

	/*! \brief Set 
	 */
	void setDownloads(std::map <std::string, std::string> downloads);
	/*! \brief Get 
	 */
	std::map<std::string, std::string> getNatives();

	/*! \brief Set 
	 */
	void setNatives(std::map <std::string, std::string> natives);
	/*! \brief Get 
	 */
	std::map<std::string, std::string> getExtract();

	/*! \brief Set 
	 */
	void setExtract(std::map <std::string, std::string> extract);
	/*! \brief Get 
	 */
	std::list<std::map> getRules();

	/*! \brief Set 
	 */
	void setRules(std::list <std::map> rules);

private:
	std::string name;
	std::map <std::string, std::string>downloads;
	std::map <std::string, std::string>natives;
	std::map <std::string, std::string>extract;
	std::list <std::map>rules;
	void __init();
	void __cleanup();

};
}
}

#endif /* _Library_H_ */
