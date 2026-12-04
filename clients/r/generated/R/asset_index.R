#' Create a new AssetIndex
#'
#' @description
#' Reference to the Minecraft asset index used by the version.
#'
#' @docType class
#' @title AssetIndex
#' @description AssetIndex Class
#' @format An \code{R6Class} generator object
#' @field id  character [optional]
#' @field sha1  character [optional]
#' @field size  integer [optional]
#' @field totalSize  integer [optional]
#' @field url  character [optional]
#' @field _field_list a list of fields list(character)
#' @field additional_properties additional properties list(character) [optional]
#' @importFrom R6 R6Class
#' @importFrom jsonlite fromJSON toJSON
#' @export
AssetIndex <- R6::R6Class(
  "AssetIndex",
  inherit = AnyType,
  public = list(
    `id` = NULL,
    `sha1` = NULL,
    `size` = NULL,
    `totalSize` = NULL,
    `url` = NULL,
    `_field_list` = c("id", "sha1", "size", "totalSize", "url"),
    `additional_properties` = list(),

    #' @description
    #' Initialize a new AssetIndex class.
    #'
    #' @param id id
    #' @param sha1 sha1
    #' @param size size
    #' @param totalSize totalSize
    #' @param url url
    #' @param additional_properties additional properties (optional)
    #' @param ... Other optional arguments.
    initialize = function(`id` = NULL, `sha1` = NULL, `size` = NULL, `totalSize` = NULL, `url` = NULL, additional_properties = NULL, ...) {
      if (!is.null(`id`)) {
        if (!(is.character(`id`) && length(`id`) == 1)) {
          stop(paste("Error! Invalid data for `id`. Must be a string:", `id`))
        }
        self$`id` <- `id`
      }
      if (!is.null(`sha1`)) {
        if (!(is.character(`sha1`) && length(`sha1`) == 1)) {
          stop(paste("Error! Invalid data for `sha1`. Must be a string:", `sha1`))
        }
        self$`sha1` <- `sha1`
      }
      if (!is.null(`size`)) {
        if (!(is.numeric(`size`) && length(`size`) == 1)) {
          stop(paste("Error! Invalid data for `size`. Must be an integer:", `size`))
        }
        self$`size` <- `size`
      }
      if (!is.null(`totalSize`)) {
        if (!(is.numeric(`totalSize`) && length(`totalSize`) == 1)) {
          stop(paste("Error! Invalid data for `totalSize`. Must be an integer:", `totalSize`))
        }
        self$`totalSize` <- `totalSize`
      }
      if (!is.null(`url`)) {
        if (!(is.character(`url`) && length(`url`) == 1)) {
          stop(paste("Error! Invalid data for `url`. Must be a string:", `url`))
        }
        # to validate URL. ref: https://stackoverflow.com/questions/73952024/url-validation-in-r
        if (!stringr::str_detect(`url`, "(https?|ftp)://[^ /$.?#].[^\\s]*")) {
          stop(paste("Error! Invalid data for `url`. Must be a URL:", `url`))
        }
        self$`url` <- `url`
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
    #' @return AssetIndex as a base R list.
    #' @examples
    #' # convert array of AssetIndex (x) to a data frame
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
    #' Convert AssetIndex to a base R type
    #'
    #' @return A base R type, e.g. a list or numeric/character array.
    toSimpleType = function() {
      AssetIndexObject <- list()
      if (!is.null(self$`id`)) {
        AssetIndexObject[["id"]] <-
          self$`id`
      }
      if (!is.null(self$`sha1`)) {
        AssetIndexObject[["sha1"]] <-
          self$`sha1`
      }
      if (!is.null(self$`size`)) {
        AssetIndexObject[["size"]] <-
          self$`size`
      }
      if (!is.null(self$`totalSize`)) {
        AssetIndexObject[["totalSize"]] <-
          self$`totalSize`
      }
      if (!is.null(self$`url`)) {
        AssetIndexObject[["url"]] <-
          self$`url`
      }
      for (key in names(self$additional_properties)) {
        AssetIndexObject[[key]] <- self$additional_properties[[key]]
      }

      return(AssetIndexObject)
    },

    #' @description
    #' Deserialize JSON string into an instance of AssetIndex
    #'
    #' @param input_json the JSON input
    #' @return the instance of AssetIndex
    fromJSON = function(input_json) {
      this_object <- jsonlite::fromJSON(input_json)
      if (!is.null(this_object$`id`)) {
        self$`id` <- this_object$`id`
      }
      if (!is.null(this_object$`sha1`)) {
        self$`sha1` <- this_object$`sha1`
      }
      if (!is.null(this_object$`size`)) {
        self$`size` <- this_object$`size`
      }
      if (!is.null(this_object$`totalSize`)) {
        self$`totalSize` <- this_object$`totalSize`
      }
      if (!is.null(this_object$`url`)) {
        # to validate URL. ref: https://stackoverflow.com/questions/73952024/url-validation-in-r
        if (!stringr::str_detect(this_object$`url`, "(https?|ftp)://[^ /$.?#].[^\\s]*")) {
          stop(paste("Error! Invalid data for `url`. Must be a URL:", this_object$`url`))
        }
        self$`url` <- this_object$`url`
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
    #' @return AssetIndex in JSON format
    toJSONString = function(...) {
      simple <- self$toSimpleType()
      for (key in names(self$additional_properties)) {
        simple[[key]] <- self$additional_properties[[key]]
      }
      json <- jsonlite::toJSON(simple, auto_unbox = TRUE, digits = NA, ...)
      return(as.character(jsonlite::minify(json)))
    },

    #' @description
    #' Deserialize JSON string into an instance of AssetIndex
    #'
    #' @param input_json the JSON input
    #' @return the instance of AssetIndex
    fromJSONString = function(input_json) {
      this_object <- jsonlite::fromJSON(input_json)
      self$`id` <- this_object$`id`
      self$`sha1` <- this_object$`sha1`
      self$`size` <- this_object$`size`
      self$`totalSize` <- this_object$`totalSize`
      # to validate URL. ref: https://stackoverflow.com/questions/73952024/url-validation-in-r
      if (!stringr::str_detect(this_object$`url`, "(https?|ftp)://[^ /$.?#].[^\\s]*")) {
        stop(paste("Error! Invalid data for `url`. Must be a URL:", this_object$`url`))
      }
      self$`url` <- this_object$`url`
      # process additional properties/fields in the payload
      for (key in names(this_object)) {
        if (!(key %in% self$`_field_list`)) { # json key not in list of fields
          self$additional_properties[[key]] <- this_object[[key]]
        }
      }

      self
    },

    #' @description
    #' Validate JSON input with respect to AssetIndex and throw an exception if invalid
    #'
    #' @param input the JSON input
    validateJSON = function(input) {
      input_json <- jsonlite::fromJSON(input)
    },

    #' @description
    #' To string (JSON format)
    #'
    #' @return String representation of AssetIndex
    toString = function() {
      self$toJSONString()
    },

    #' @description
    #' Return true if the values in all fields are valid.
    #'
    #' @return true if the values in all fields are valid.
    isValid = function() {
      if (!str_detect(self$`sha1`, "^[0-9a-fA-F]{40}$")) {
        return(FALSE)
      }

      if (self$`size` < 0) {
        return(FALSE)
      }

      if (self$`totalSize` < 0) {
        return(FALSE)
      }

      TRUE
    },

    #' @description
    #' Return a list of invalid fields (if any).
    #'
    #' @return A list of invalid fields (if any).
    getInvalidFields = function() {
      invalid_fields <- list()
      if (!str_detect(self$`sha1`, "^[0-9a-fA-F]{40}$")) {
        invalid_fields["sha1"] <- "Invalid value for `sha1`, must conform to the pattern ^[0-9a-fA-F]{40}$."
      }

      if (self$`size` < 0) {
        invalid_fields["size"] <- "Invalid value for `size`, must be bigger than or equal to 0."
      }

      if (self$`totalSize` < 0) {
        invalid_fields["totalSize"] <- "Invalid value for `totalSize`, must be bigger than or equal to 0."
      }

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
# AssetIndex$unlock()
#
## Below is an example to define the print function
# AssetIndex$set("public", "print", function(...) {
#   print(jsonlite::prettify(self$toJSONString()))
#   invisible(self)
# })
## Uncomment below to lock the class to prevent modifications to the method or field
# AssetIndex$lock()

