#' Create a new Library
#'
#' @description
#' Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.
#'
#' @docType class
#' @title Library
#' @description Library Class
#' @format An \code{R6Class} generator object
#' @field name Maven-style coordinate of the library. character [optional]
#' @field downloads  named list(\link{AnyType}) [optional]
#' @field natives  named list(character) [optional]
#' @field extract  named list(\link{AnyType}) [optional]
#' @field rules  list(named list(\link{AnyType})) [optional]
#' @field _field_list a list of fields list(character)
#' @field additional_properties additional properties list(character) [optional]
#' @importFrom R6 R6Class
#' @importFrom jsonlite fromJSON toJSON
#' @export
Library <- R6::R6Class(
  "Library",
  inherit = AnyType,
  public = list(
    `name` = NULL,
    `downloads` = NULL,
    `natives` = NULL,
    `extract` = NULL,
    `rules` = NULL,
    `_field_list` = c("name", "downloads", "natives", "extract", "rules"),
    `additional_properties` = list(),

    #' @description
    #' Initialize a new Library class.
    #'
    #' @param name Maven-style coordinate of the library.
    #' @param downloads downloads
    #' @param natives natives
    #' @param extract extract
    #' @param rules rules
    #' @param additional_properties additional properties (optional)
    #' @param ... Other optional arguments.
    initialize = function(`name` = NULL, `downloads` = NULL, `natives` = NULL, `extract` = NULL, `rules` = NULL, additional_properties = NULL, ...) {
      if (!is.null(`name`)) {
        if (!(is.character(`name`) && length(`name`) == 1)) {
          stop(paste("Error! Invalid data for `name`. Must be a string:", `name`))
        }
        self$`name` <- `name`
      }
      if (!is.null(`downloads`)) {
        stopifnot(is.vector(`downloads`), length(`downloads`) != 0)
        sapply(`downloads`, function(x) stopifnot(R6::is.R6(x)))
        self$`downloads` <- `downloads`
      }
      if (!is.null(`natives`)) {
        stopifnot(is.vector(`natives`), length(`natives`) != 0)
        sapply(`natives`, function(x) stopifnot(is.character(x)))
        self$`natives` <- `natives`
      }
      if (!is.null(`extract`)) {
        stopifnot(is.vector(`extract`), length(`extract`) != 0)
        sapply(`extract`, function(x) stopifnot(R6::is.R6(x)))
        self$`extract` <- `extract`
      }
      if (!is.null(`rules`)) {
        stopifnot(is.vector(`rules`), length(`rules`) != 0)
        sapply(`rules`, function(x) stopifnot(R6::is.R6(x)))
        self$`rules` <- `rules`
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
    #' @return Library as a base R list.
    #' @examples
    #' # convert array of Library (x) to a data frame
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
    #' Convert Library to a base R type
    #'
    #' @return A base R type, e.g. a list or numeric/character array.
    toSimpleType = function() {
      LibraryObject <- list()
      if (!is.null(self$`name`)) {
        LibraryObject[["name"]] <-
          self$`name`
      }
      if (!is.null(self$`downloads`)) {
        LibraryObject[["downloads"]] <-
          self$extractSimpleType(self$`downloads`)
      }
      if (!is.null(self$`natives`)) {
        LibraryObject[["natives"]] <-
          self$`natives`
      }
      if (!is.null(self$`extract`)) {
        LibraryObject[["extract"]] <-
          self$extractSimpleType(self$`extract`)
      }
      if (!is.null(self$`rules`)) {
        LibraryObject[["rules"]] <-
          self$extractSimpleType(self$`rules`)
      }
      for (key in names(self$additional_properties)) {
        LibraryObject[[key]] <- self$additional_properties[[key]]
      }

      return(LibraryObject)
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
    #' Deserialize JSON string into an instance of Library
    #'
    #' @param input_json the JSON input
    #' @return the instance of Library
    fromJSON = function(input_json) {
      this_object <- jsonlite::fromJSON(input_json)
      if (!is.null(this_object$`name`)) {
        self$`name` <- this_object$`name`
      }
      if (!is.null(this_object$`downloads`)) {
        self$`downloads` <- ApiClient$new()$deserializeObj(this_object$`downloads`, "map(AnyType)", loadNamespace("openapi"))
      }
      if (!is.null(this_object$`natives`)) {
        self$`natives` <- ApiClient$new()$deserializeObj(this_object$`natives`, "map(character)", loadNamespace("openapi"))
      }
      if (!is.null(this_object$`extract`)) {
        self$`extract` <- ApiClient$new()$deserializeObj(this_object$`extract`, "map(AnyType)", loadNamespace("openapi"))
      }
      if (!is.null(this_object$`rules`)) {
        self$`rules` <- ApiClient$new()$deserializeObj(this_object$`rules`, "array[map(AnyType)]", loadNamespace("openapi"))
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
    #' @return Library in JSON format
    toJSONString = function(...) {
      simple <- self$toSimpleType()
      for (key in names(self$additional_properties)) {
        simple[[key]] <- self$additional_properties[[key]]
      }
      json <- jsonlite::toJSON(simple, auto_unbox = TRUE, digits = NA, ...)
      return(as.character(jsonlite::minify(json)))
    },

    #' @description
    #' Deserialize JSON string into an instance of Library
    #'
    #' @param input_json the JSON input
    #' @return the instance of Library
    fromJSONString = function(input_json) {
      this_object <- jsonlite::fromJSON(input_json)
      self$`name` <- this_object$`name`
      self$`downloads` <- ApiClient$new()$deserializeObj(this_object$`downloads`, "map(AnyType)", loadNamespace("openapi"))
      self$`natives` <- ApiClient$new()$deserializeObj(this_object$`natives`, "map(character)", loadNamespace("openapi"))
      self$`extract` <- ApiClient$new()$deserializeObj(this_object$`extract`, "map(AnyType)", loadNamespace("openapi"))
      self$`rules` <- ApiClient$new()$deserializeObj(this_object$`rules`, "array[map(AnyType)]", loadNamespace("openapi"))
      # process additional properties/fields in the payload
      for (key in names(this_object)) {
        if (!(key %in% self$`_field_list`)) { # json key not in list of fields
          self$additional_properties[[key]] <- this_object[[key]]
        }
      }

      self
    },

    #' @description
    #' Validate JSON input with respect to Library and throw an exception if invalid
    #'
    #' @param input the JSON input
    validateJSON = function(input) {
      input_json <- jsonlite::fromJSON(input)
    },

    #' @description
    #' To string (JSON format)
    #'
    #' @return String representation of Library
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
# Library$unlock()
#
## Below is an example to define the print function
# Library$set("public", "print", function(...) {
#   print(jsonlite::prettify(self$toJSONString()))
#   invisible(self)
# })
## Uncomment below to lock the class to prevent modifications to the method or field
# Library$lock()

