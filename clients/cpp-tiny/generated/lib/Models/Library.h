
/*
 * Library.h
 *
 * Library dependency of the Minecraft version. Legacy fields such as &#x60;natives&#x60;, &#x60;extract&#x60; and &#x60;rules&#x60; vary between versions and are kept loosely typed.
 */

#ifndef TINY_CPP_CLIENT_Library_H_
#define TINY_CPP_CLIENT_Library_H_


#include <string>
#include "bourne/json.hpp"
#include "Helpers.h"
#include "AnyType.h"
#include <list>
#include <map>

namespace Tiny {


/*! \brief Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.
 *
 *  \ingroup Models
 *
 */

class Library{
public:

    /*! \brief Constructor.
	 */
    Library();
    Library(std::string jsonString);


    /*! \brief Destructor.
	 */
    virtual ~Library();


    /*! \brief Retrieve a bourne JSON representation of this class.
	 */
    bourne::json toJson();


    /*! \brief Fills in members of this class from bourne JSON object representing it.
	 */
    void fromJson(std::string jsonObj);

	/*! \brief Get Maven-style coordinate of the library.
	 */
	std::string getName();

	/*! \brief Set Maven-style coordinate of the library.
	 */
	void setName(std::string name);
	/*! \brief Get 
	 */
	std::map<std::string, AnyType> getDownloads();

	/*! \brief Set 
	 */
	void setDownloads(std::map<std::string, AnyType> downloads);
	/*! \brief Get 
	 */
	std::map<std::string, std::string> getNatives();

	/*! \brief Set 
	 */
	void setNatives(std::map<std::string, std::string> natives);
	/*! \brief Get 
	 */
	std::map<std::string, AnyType> getExtract();

	/*! \brief Set 
	 */
	void setExtract(std::map<std::string, AnyType> extract);
	/*! \brief Get 
	 */
	std::list<std::map&lt;std::string, AnyType&gt;> getRules();

	/*! \brief Set 
	 */
	void setRules(std::list<std::map&lt;std::string, AnyType&gt;> rules);


    private:
    std::string name{};
    std::map<std::string, AnyType> downloads;
    std::map<std::string, std::string> natives;
    std::map<std::string, AnyType> extract;
    std::list<std::map&lt;std::string, AnyType&gt;> rules;
};
}

#endif /* TINY_CPP_CLIENT_Library_H_ */
