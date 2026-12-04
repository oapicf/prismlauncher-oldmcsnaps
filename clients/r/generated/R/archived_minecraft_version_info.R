#' Create a new ArchivedMinecraftVersionInfo
#'
#' @description
#' Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
#'
#' @docType class
#' @title ArchivedMinecraftVersionInfo
#' @description ArchivedMinecraftVersionInfo Class
#' @format An \code{R6Class} generator object
#' @field id  character [optional]
#' @field type  character [optional]
#' @field time Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string. character [optional]
#' @field releaseTime Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string. character [optional]
#' @field assets  character [optional]
#' @field assetIndex  \link{AssetIndex} [optional]
#' @field mainClass  character [optional]
#' @field minecraftArguments Legacy launcher argument template used by older version JSON files. character [optional]
#' @field minimumLauncherVersion  integer [optional]
#' @field libraries  list(\link{Library}) [optional]
#' @field _field_list a list of fields list(character)
#' @field additional_properties additional properties list(character) [optional]
#' @importFrom R6 R6Class
#' @importFrom jsonlite fromJSON toJSON
#' @export
ArchivedMinecraftVersionInfo <- R6::R6Class(
  "ArchivedMinecraftVersionInfo",
  inherit = AnyType,
  public = list(
    `id` = NULL,
    `type` = NULL,
    `time` = NULL,
    `releaseTime` = NULL,
    `assets` = NULL,
    `assetIndex` = NULL,
    `mainClass` = NULL,
    `minecraftArguments` = NULL,
    `minimumLauncherVersion` = NULL,
    `libraries` = NULL,
    `_field_list` = c("id", "type", "time", "releaseTime", "assets", "assetIndex", "mainClass", "minecraftArguments", "minimumLauncherVersion", "libraries"),
    `additional_properties` = list(),

    #' @description
    #' Initialize a new ArchivedMinecraftVersionInfo class.
    #'
    #' @param id id
    #' @param type type
    #' @param time Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
    #' @param releaseTime Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
    #' @param assets assets
    #' @param assetIndex assetIndex
    #' @param mainClass mainClass
    #' @param minecraftArguments Legacy launcher argument template used by older version JSON files.
    #' @param minimumLauncherVersion minimumLauncherVersion
    #' @param libraries libraries
    #' @param additional_properties additional properties (optional)
    #' @param ... Other optional arguments.
    initialize = function(`id` = NULL, `type` = NULL, `time` = NULL, `releaseTime` = NULL, `assets` = NULL, `assetIndex` = NULL, `mainClass` = NULL, `minecraftArguments` = NULL, `minimumLauncherVersion` = NULL, `libraries` = NULL, additional_properties = NULL, ...) {
      if (!is.null(`id`)) {
        if (!(is.character(`id`) && length(`id`) == 1)) {
          stop(paste("Error! Invalid data for `id`. Must be a string:", `id`))
        }
        self$`id` <- `id`
      }
      if (!is.null(`type`)) {
        if (!(is.character(`type`) && length(`type`) == 1)) {
          stop(paste("Error! Invalid data for `type`. Must be a string:", `type`))
        }
        self$`type` <- `type`
      }
      if (!is.null(`time`)) {
        if (!(is.character(`time`) && length(`time`) == 1)) {
          stop(paste("Error! Invalid data for `time`. Must be a string:", `time`))
        }
        self$`time` <- `time`
      }
      if (!is.null(`releaseTime`)) {
        if (!(is.character(`releaseTime`) && length(`releaseTime`) == 1)) {
          stop(paste("Error! Invalid data for `releaseTime`. Must be a string:", `releaseTime`))
        }
        self$`releaseTime` <- `releaseTime`
      }
      if (!is.null(`assets`)) {
        if (!(is.character(`assets`) && length(`assets`) == 1)) {
          stop(paste("Error! Invalid data for `assets`. Must be a string:", `assets`))
        }
        self$`assets` <- `assets`
      }
      if (!is.null(`assetIndex`)) {
        stopifnot(R6::is.R6(`assetIndex`))
        self$`assetIndex` <- `assetIndex`
      }
      if (!is.null(`mainClass`)) {
        if (!(is.character(`mainClass`) && length(`mainClass`) == 1)) {
          stop(paste("Error! Invalid data for `mainClass`. Must be a string:", `mainClass`))
        }
        self$`mainClass` <- `mainClass`
      }
      if (!is.null(`minecraftArguments`)) {
        if (!(is.character(`minecraftArguments`) && length(`minecraftArguments`) == 1)) {
          stop(paste("Error! Invalid data for `minecraftArguments`. Must be a string:", `minecraftArguments`))
        }
        self$`minecraftArguments` <- `minecraftArguments`
      }
      if (!is.null(`minimumLauncherVersion`)) {
        if (!(is.numeric(`minimumLauncherVersion`) && length(`minimumLauncherVersion`) == 1)) {
          stop(paste("Error! Invalid data for `minimumLauncherVersion`. Must be an integer:", `minimumLauncherVersion`))
        }
        self$`minimumLauncherVersion` <- `minimumLauncherVersion`
      }
      if (!is.null(`libraries`)) {
        stopifnot(is.vector(`libraries`), length(`libraries`) != 0)
        sapply(`libraries`, function(x) stopifnot(R6::is.R6(x)))
        self$`libraries` <- `libraries`
      }
      if (!is.null(additional_properties)) {
        for (key in names(additional_properties)) {
          self$additional_properties[[key]] <- additional_properties[[key]]
        }
      }
    },

    #' @description
    #' Convert to an R object. This method is deprecated. Use `toSimpleType()` instead.
    toJSON = function() {
      .Deprecated(new = "toSimpleType", msg = "Use the '$toSimpleType()' method instead since that is more clearly named. Use '$toJSONString()' to get a JSON string")
      return(self$toSimpleType())
    },

    #' @description
    #' Convert to a List
    #'
    #' Convert the R6 object to a list to work more easily with other tooling.
    #'
    #' @return ArchivedMinecraftVersionInfo as a base R list.
    #' @examples
    #' # convert array of ArchivedMinecraftVersionInfo (x) to a data frame
    #' \dontrun{
    #' library(purrr)
    #' library(tibble)
    #' df <- x |> map(\(y)y$toList()) |> map(as_tibble) |> list_rbind()
    #' df
    #' }
    toList = function() {
      return(self$toSimpleType())
    },

    #' @description
    #' Convert ArchivedMinecraftVersionInfo to a base R type
    #'
    #' @return A base R type, e.g. a list or numeric/character array.
    toSimpleType = function() {
      ArchivedMinecraftVersionInfoObject <- list()
      if (!is.null(self$`id`)) {
        ArchivedMinecraftVersionInfoObject[["id"]] <-
          self$`id`
      }
      if (!is.null(self$`type`)) {
        ArchivedMinecraftVersionInfoObject[["type"]] <-
          self$`type`
      }
      if (!is.null(self$`time`)) {
        ArchivedMinecraftVersionInfoObject[["time"]] <-
          self$`time`
      }
      if (!is.null(self$`releaseTime`)) {
        ArchivedMinecraftVersionInfoObject[["releaseTime"]] <-
          self$`releaseTime`
      }
      if (!is.null(self$`assets`)) {
        ArchivedMinecraftVersionInfoObject[["assets"]] <-
          self$`assets`
      }
      if (!is.null(self$`assetIndex`)) {
        ArchivedMinecraftVersionInfoObject[["assetIndex"]] <-
          self$extractSimpleType(self$`assetIndex`)
      }
      if (!is.null(self$`mainClass`)) {
        ArchivedMinecraftVersionInfoObject[["mainClass"]] <-
          self$`mainClass`
      }
      if (!is.null(self$`minecraftArguments`)) {
        ArchivedMinecraftVersionInfoObject[["minecraftArguments"]] <-
          self$`minecraftArguments`
      }
      if (!is.null(self$`minimumLauncherVersion`)) {
        ArchivedMinecraftVersionInfoObject[["minimumLauncherVersion"]] <-
          self$`minimumLauncherVersion`
      }
      if (!is.null(self$`libraries`)) {
        ArchivedMinecraftVersionInfoObject[["libraries"]] <-
          self$extractSimpleType(self$`libraries`)
      }
      for (key in names(self$additional_properties)) {
        ArchivedMinecraftVersionInfoObject[[key]] <- self$additional_properties[[key]]
      }

      return(ArchivedMinecraftVersionInfoObject)
    },

    extractSimpleType = function(x) {
      if (R6::is.R6(x)) {
        return(x$toSimpleType())
      } else if (!self$hasNestedR6(x)) {
        return(x)
      }
      lapply(x, self$extractSimpleType)
    },

    hasNestedR6 = function(x) {
      if (R6::is.R6(x)) {
        return(TRUE)
      }
      if (is.list(x)) {
        for (item in x) {
          if (self$hasNestedR6(item)) {
            return(TRUE)
          }
        }
      }
      FALSE
    },

    #' @description
    #' Deserialize JSON string into an instance of ArchivedMinecraftVersionInfo
    #'
    #' @param input_json the JSON input
    #' @return the instance of ArchivedMinecraftVersionInfo
    fromJSON = function(input_json) {
      this_object <- jsonlite::fromJSON(input_json)
      if (!is.null(this_object$`id`)) {
        self$`id` <- this_object$`id`
      }
      if (!is.null(this_object$`type`)) {
        self$`type` <- this_object$`type`
      }
      if (!is.null(this_object$`time`)) {
        self$`time` <- this_object$`time`
      }
      if (!is.null(this_object$`releaseTime`)) {
        self$`releaseTime` <- this_object$`releaseTime`
      }
      if (!is.null(this_object$`assets`)) {
        self$`assets` <- this_object$`assets`
      }
      if (!is.null(this_object$`assetIndex`)) {
        `assetindex_object` <- AssetIndex$new()
        `assetindex_object`$fromJSON(jsonlite::toJSON(this_object$`assetIndex`, auto_unbox = TRUE, digits = NA))
        self$`assetIndex` <- `assetindex_object`
      }
      if (!is.null(this_object$`mainClass`)) {
        self$`mainClass` <- this_object$`mainClass`
      }
      if (!is.null(this_object$`minecraftArguments`)) {
        self$`minecraftArguments` <- this_object$`minecraftArguments`
      }
      if (!is.null(this_object$`minimumLauncherVersion`)) {
        self$`minimumLauncherVersion` <- this_object$`minimumLauncherVersion`
      }
      if (!is.null(this_object$`libraries`)) {
        self$`libraries` <- ApiClient$new()$deserializeObj(this_object$`libraries`, "array[Library]", loadNamespace("openapi"))
      }
      # process additional properties/fields in the payload
      for (key in names(this_object)) {
        if (!(key %in% self$`_field_list`)) { # json key not in list of fields
          self$additional_properties[[key]] <- this_object[[key]]
        }
      }

      self
    },

    #' @description
    #' To JSON String
    #' 
    #' @param ... Parameters passed to `jsonlite::toJSON`
    #' @return ArchivedMinecraftVersionInfo in JSON format
    toJSONString = function(...) {
      simple <- self$toSimpleType()
      for (key in names(self$additional_properties)) {
        simple[[key]] <- self$additional_properties[[key]]
      }
      json <- jsonlite::toJSON(simple, auto_unbox = TRUE, digits = NA, ...)
      return(as.character(jsonlite::minify(json)))
    },

    #' @description
    #' Deserialize JSON string into an instance of ArchivedMinecraftVersionInfo
    #'
    #' @param input_json the JSON input
    #' @return the instance of ArchivedMinecraftVersionInfo
    fromJSONString = function(input_json) {
      this_object <- jsonlite::fromJSON(input_json)
      self$`id` <- this_object$`id`
      self$`type` <- this_object$`type`
      self$`time` <- this_object$`time`
      self$`releaseTime` <- this_object$`releaseTime`
      self$`assets` <- this_object$`assets`
      self$`assetIndex` <- AssetIndex$new()$fromJSON(jsonlite::toJSON(this_object$`assetIndex`, auto_unbox = TRUE, digits = NA))
      self$`mainClass` <- this_object$`mainClass`
      self$`minecraftArguments` <- this_object$`minecraftArguments`
      self$`minimumLauncherVersion` <- this_object$`minimumLauncherVersion`
      self$`libraries` <- ApiClient$new()$deserializeObj(this_object$`libraries`, "array[Library]", loadNamespace("openapi"))
      # process additional properties/fields in the payload
      for (key in names(this_object)) {
        if (!(key %in% self$`_field_list`)) { # json key not in list of fields
          self$additional_properties[[key]] <- this_object[[key]]
        }
      }

      self
    },

    #' @description
    #' Validate JSON input with respect to ArchivedMinecraftVersionInfo and throw an exception if invalid
    #'
    #' @param input the JSON input
    validateJSON = function(input) {
      input_json <- jsonlite::fromJSON(input)
    },

    #' @description
    #' To string (JSON format)
    #'
    #' @return String representation of ArchivedMinecraftVersionInfo
    toString = function() {
      self$toJSONString()
    },

    #' @description
    #' Return true if the values in all fields are valid.
    #'
    #' @return true if the values in all fields are valid.
    isValid = function() {
      TRUE
    },

    #' @description
    #' Return a list of invalid fields (if any).
    #'
    #' @return A list of invalid fields (if any).
    getInvalidFields = function() {
      invalid_fields <- list()
      invalid_fields
    },

    #' @description
    #' Print the object
    print = function() {
      print(jsonlite::prettify(self$toJSONString()))
      invisible(self)
    }
  ),
  # Lock the class to prevent modifications to the method or field
  lock_class = TRUE
)
## Uncomment below to unlock the class to allow modifications of the method or field
# ArchivedMinecraftVersionInfo$unlock()
#
## Below is an example to define the print function
# ArchivedMinecraftVersionInfo$set("public", "print", function(...) {
#   print(jsonlite::prettify(self$toJSONString()))
#   invisible(self)
# })
## Uncomment below to lock the class to prevent modifications to the method or field
# ArchivedMinecraftVersionInfo$lock()

