
#include "ArchivedMinecraftVersionInfo.h"

using namespace Tiny;

#include <string>
#include <list>
#include <unity.h>
#include "bourne/json.hpp"



void test_ArchivedMinecraftVersionInfo_id_is_assigned_from_json()
{


    bourne::json input =
    {
        "id", "hello"
    };

    ArchivedMinecraftVersionInfo obj(input.dump());

    TEST_ASSERT_EQUAL_STRING("hello", obj.getId().c_str());






}


void test_ArchivedMinecraftVersionInfo_type_is_assigned_from_json()
{


    bourne::json input =
    {
        "type", "hello"
    };

    ArchivedMinecraftVersionInfo obj(input.dump());

    TEST_ASSERT_EQUAL_STRING("hello", obj.getType().c_str());






}


void test_ArchivedMinecraftVersionInfo_time_is_assigned_from_json()
{


    bourne::json input =
    {
        "time", "hello"
    };

    ArchivedMinecraftVersionInfo obj(input.dump());

    TEST_ASSERT_EQUAL_STRING("hello", obj.getTime().c_str());






}


void test_ArchivedMinecraftVersionInfo_releaseTime_is_assigned_from_json()
{


    bourne::json input =
    {
        "releaseTime", "hello"
    };

    ArchivedMinecraftVersionInfo obj(input.dump());

    TEST_ASSERT_EQUAL_STRING("hello", obj.getReleaseTime().c_str());






}


void test_ArchivedMinecraftVersionInfo_assets_is_assigned_from_json()
{


    bourne::json input =
    {
        "assets", "hello"
    };

    ArchivedMinecraftVersionInfo obj(input.dump());

    TEST_ASSERT_EQUAL_STRING("hello", obj.getAssets().c_str());






}



void test_ArchivedMinecraftVersionInfo_mainClass_is_assigned_from_json()
{


    bourne::json input =
    {
        "mainClass", "hello"
    };

    ArchivedMinecraftVersionInfo obj(input.dump());

    TEST_ASSERT_EQUAL_STRING("hello", obj.getMainClass().c_str());






}


void test_ArchivedMinecraftVersionInfo_minecraftArguments_is_assigned_from_json()
{


    bourne::json input =
    {
        "minecraftArguments", "hello"
    };

    ArchivedMinecraftVersionInfo obj(input.dump());

    TEST_ASSERT_EQUAL_STRING("hello", obj.getMinecraftArguments().c_str());






}


void test_ArchivedMinecraftVersionInfo_minimumLauncherVersion_is_assigned_from_json()
{
    bourne::json input =
    {
        "minimumLauncherVersion", 1
    };

    ArchivedMinecraftVersionInfo obj(input.dump());

    TEST_ASSERT_EQUAL_INT(1, obj.getMinimumLauncherVersion());








}




void test_ArchivedMinecraftVersionInfo_id_is_converted_to_json()
{

    bourne::json input =
    {
        "id", "hello"
    };

    ArchivedMinecraftVersionInfo obj(input.dump());

    bourne::json output = bourne::json::object();

    output = obj.toJson();

    TEST_ASSERT(input["id"] == output["id"]);



}


void test_ArchivedMinecraftVersionInfo_type_is_converted_to_json()
{

    bourne::json input =
    {
        "type", "hello"
    };

    ArchivedMinecraftVersionInfo obj(input.dump());

    bourne::json output = bourne::json::object();

    output = obj.toJson();

    TEST_ASSERT(input["type"] == output["type"]);



}


void test_ArchivedMinecraftVersionInfo_time_is_converted_to_json()
{

    bourne::json input =
    {
        "time", "hello"
    };

    ArchivedMinecraftVersionInfo obj(input.dump());

    bourne::json output = bourne::json::object();

    output = obj.toJson();

    TEST_ASSERT(input["time"] == output["time"]);



}


void test_ArchivedMinecraftVersionInfo_releaseTime_is_converted_to_json()
{

    bourne::json input =
    {
        "releaseTime", "hello"
    };

    ArchivedMinecraftVersionInfo obj(input.dump());

    bourne::json output = bourne::json::object();

    output = obj.toJson();

    TEST_ASSERT(input["releaseTime"] == output["releaseTime"]);



}


void test_ArchivedMinecraftVersionInfo_assets_is_converted_to_json()
{

    bourne::json input =
    {
        "assets", "hello"
    };

    ArchivedMinecraftVersionInfo obj(input.dump());

    bourne::json output = bourne::json::object();

    output = obj.toJson();

    TEST_ASSERT(input["assets"] == output["assets"]);



}



void test_ArchivedMinecraftVersionInfo_mainClass_is_converted_to_json()
{

    bourne::json input =
    {
        "mainClass", "hello"
    };

    ArchivedMinecraftVersionInfo obj(input.dump());

    bourne::json output = bourne::json::object();

    output = obj.toJson();

    TEST_ASSERT(input["mainClass"] == output["mainClass"]);



}


void test_ArchivedMinecraftVersionInfo_minecraftArguments_is_converted_to_json()
{

    bourne::json input =
    {
        "minecraftArguments", "hello"
    };

    ArchivedMinecraftVersionInfo obj(input.dump());

    bourne::json output = bourne::json::object();

    output = obj.toJson();

    TEST_ASSERT(input["minecraftArguments"] == output["minecraftArguments"]);



}


void test_ArchivedMinecraftVersionInfo_minimumLauncherVersion_is_converted_to_json()
{
    bourne::json input =
    {
        "minimumLauncherVersion", 1
    };

    ArchivedMinecraftVersionInfo obj(input.dump());

    bourne::json output = bourne::json::object();

    output = obj.toJson();

    TEST_ASSERT(input["minimumLauncherVersion"] == output["minimumLauncherVersion"]);




}



