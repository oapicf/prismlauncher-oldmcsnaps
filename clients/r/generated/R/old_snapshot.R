#' Create a new OldSnapshot
#'
#' @description
#' OldSnapshot Class
#'
#' @docType class
#' @title OldSnapshot
#' @description OldSnapshot Class
#' @format An \code{R6Class} generator object
#' @field id PrismLauncher's identifier for the Minecraft version. character
#' @field wiki Minecraft Wiki page for the version. character
#' @field url URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`. character
#' @field sha1 SHA-1 digest of the archived client JAR. character
#' @field size Size of the archived client JAR in bytes. integer
#' @field jar Direct URL of the archived Minecraft client JAR. character
#' @importFrom R6 R6Class
#' @importFrom jsonlite fromJSON toJSON
#' @export
OldSnapshot <- R6::R6Class(
  "OldSnapshot",
  public = list(
    `id` = NULL,
    `wiki` = NULL,
    `url` = NULL,
    `sha1` = NULL,
    `size` = NULL,
    `jar` = NULL,

    #' @description
    #' Initialize a new OldSnapshot class.
    #'
    #' @param id PrismLauncher's identifier for the Minecraft version.
    #' @param wiki Minecraft Wiki page for the version.
    #' @param url URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.
    #' @param sha1 SHA-1 digest of the archived client JAR.
    #' @param size Size of the archived client JAR in bytes.
    #' @param jar Direct URL of the archived Minecraft client JAR.
    #' @param ... Other optional arguments.
    initialize = function(`id`, `wiki`, `url`, `sha1`, `size`, `jar`, ...) {
      if (!missing(`id`)) {
        if (!(is.character(`id`) && length(`id`) == 1)) {
          stop(paste("Error! Invalid data for `id`. Must be a string:", `id`))
        }
        self$`id` <- `id`
      }
      if (!missing(`wiki`)) {
        if (!(is.character(`wiki`) && length(`wiki`) == 1)) {
          stop(paste("Error! Invalid data for `wiki`. Must be a string:", `wiki`))
        }
        # to validate URL. ref: https://stackoverflow.com/questions/73952024/url-validation-in-r
        if (!stringr::str_detect(`wiki`, "(https?|ftp)://[^ /$.?#].[^\\s]*")) {
          stop(paste("Error! Invalid data for `wiki`. Must be a URL:", `wiki`))
        }
        self$`wiki` <- `wiki`
      }
      if (!missing(`url`)) {
        if (!(is.character(`url`) && length(`url`) == 1)) {
          stop(paste("Error! Invalid data for `url`. Must be a string:", `url`))
        }
        # to validate URL. ref: https://stackoverflow.com/questions/73952024/url-validation-in-r
        if (!stringr::str_detect(`url`, "(https?|ftp)://[^ /$.?#].[^\\s]*")) {
          stop(paste("Error! Invalid data for `url`. Must be a URL:", `url`))
        }
        self$`url` <- `url`
      }
      if (!missing(`sha1`)) {
        if (!(is.character(`sha1`) && length(`sha1`) == 1)) {
          stop(paste("Error! Invalid data for `sha1`. Must be a string:", `sha1`))
        }
        self$`sha1` <- `sha1`
      }
      if (!missing(`size`)) {
        if (!(is.numeric(`size`) && length(`size`) == 1)) {
          stop(paste("Error! Invalid data for `size`. Must be an integer:", `size`))
        }
        self$`size` <- `size`
      }
      if (!missing(`jar`)) {
        if (!(is.character(`jar`) && length(`jar`) == 1)) {
          stop(paste("Error! Invalid data for `jar`. Must be a string:", `jar`))
        }
        # to validate URL. ref: https://stackoverflow.com/questions/73952024/url-validation-in-r
        if (!stringr::str_detect(`jar`, "(https?|ftp)://[^ /$.?#].[^\\s]*")) {
          stop(paste("Error! Invalid data for `jar`. Must be a URL:", `jar`))
        }
        self$`jar` <- `jar`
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
    #' @return OldSnapshot as a base R list.
    #' @examples
    #' # convert array of OldSnapshot (x) to a data frame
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
    #' Convert OldSnapshot to a base R type
    #'
    #' @return A base R type, e.g. a list or numeric/character array.
    toSimpleType = function() {
      OldSnapshotObject <- list()
      if (!is.null(self$`id`)) {
        OldSnapshotObject[["id"]] <-
          self$`id`
      }
      if (!is.null(self$`wiki`)) {
        OldSnapshotObject[["wiki"]] <-
          self$`wiki`
      }
      if (!is.null(self$`url`)) {
        OldSnapshotObject[["url"]] <-
          self$`url`
      }
      if (!is.null(self$`sha1`)) {
        OldSnapshotObject[["sha1"]] <-
          self$`sha1`
      }
      if (!is.null(self$`size`)) {
        OldSnapshotObject[["size"]] <-
          self$`size`
      }
      if (!is.null(self$`jar`)) {
        OldSnapshotObject[["jar"]] <-
          self$`jar`
      }
      return(OldSnapshotObject)
    },

    #' @description
    #' Deserialize JSON string into an instance of OldSnapshot
    #'
    #' @param input_json the JSON input
    #' @return the instance of OldSnapshot
    fromJSON = function(input_json) {
      this_object <- jsonlite::fromJSON(input_json)
      if (!is.null(this_object$`id`)) {
        self$`id` <- this_object$`id`
      }
      if (!is.null(this_object$`wiki`)) {
        # to validate URL. ref: https://stackoverflow.com/questions/73952024/url-validation-in-r
        if (!stringr::str_detect(this_object$`wiki`, "(https?|ftp)://[^ /$.?#].[^\\s]*")) {
          stop(paste("Error! Invalid data for `wiki`. Must be a URL:", this_object$`wiki`))
        }
        self$`wiki` <- this_object$`wiki`
      }
      if (!is.null(this_object$`url`)) {
        # to validate URL. ref: https://stackoverflow.com/questions/73952024/url-validation-in-r
        if (!stringr::str_detect(this_object$`url`, "(https?|ftp)://[^ /$.?#].[^\\s]*")) {
          stop(paste("Error! Invalid data for `url`. Must be a URL:", this_object$`url`))
        }
        self$`url` <- this_object$`url`
      }
      if (!is.null(this_object$`sha1`)) {
        self$`sha1` <- this_object$`sha1`
      }
      if (!is.null(this_object$`size`)) {
        self$`size` <- this_object$`size`
      }
      if (!is.null(this_object$`jar`)) {
        # to validate URL. ref: https://stackoverflow.com/questions/73952024/url-validation-in-r
        if (!stringr::str_detect(this_object$`jar`, "(https?|ftp)://[^ /$.?#].[^\\s]*")) {
          stop(paste("Error! Invalid data for `jar`. Must be a URL:", this_object$`jar`))
        }
        self$`jar` <- this_object$`jar`
      }
      self
    },

    #' @description
    #' To JSON String
    #' 
    #' @param ... Parameters passed to `jsonlite::toJSON`
    #' @return OldSnapshot in JSON format
    toJSONString = function(...) {
      simple <- self$toSimpleType()
      json <- jsonlite::toJSON(simple, auto_unbox = TRUE, digits = NA, ...)
      return(as.character(jsonlite::minify(json)))
    },

    #' @description
    #' Deserialize JSON string into an instance of OldSnapshot
    #'
    #' @param input_json the JSON input
    #' @return the instance of OldSnapshot
    fromJSONString = function(input_json) {
      this_object <- jsonlite::fromJSON(input_json)
      self$`id` <- this_object$`id`
      # to validate URL. ref: https://stackoverflow.com/questions/73952024/url-validation-in-r
      if (!stringr::str_detect(this_object$`wiki`, "(https?|ftp)://[^ /$.?#].[^\\s]*")) {
        stop(paste("Error! Invalid data for `wiki`. Must be a URL:", this_object$`wiki`))
      }
      self$`wiki` <- this_object$`wiki`
      # to validate URL. ref: https://stackoverflow.com/questions/73952024/url-validation-in-r
      if (!stringr::str_detect(this_object$`url`, "(https?|ftp)://[^ /$.?#].[^\\s]*")) {
        stop(paste("Error! Invalid data for `url`. Must be a URL:", this_object$`url`))
      }
      self$`url` <- this_object$`url`
      self$`sha1` <- this_object$`sha1`
      self$`size` <- this_object$`size`
      # to validate URL. ref: https://stackoverflow.com/questions/73952024/url-validation-in-r
      if (!stringr::str_detect(this_object$`jar`, "(https?|ftp)://[^ /$.?#].[^\\s]*")) {
        stop(paste("Error! Invalid data for `jar`. Must be a URL:", this_object$`jar`))
      }
      self$`jar` <- this_object$`jar`
      self
    },

    #' @description
    #' Validate JSON input with respect to OldSnapshot and throw an exception if invalid
    #'
    #' @param input the JSON input
    validateJSON = function(input) {
      input_json <- jsonlite::fromJSON(input)
      # check the required field `id`
      if (!is.null(input_json$`id`)) {
        if (!(is.character(input_json$`id`) && length(input_json$`id`) == 1)) {
          stop(paste("Error! Invalid data for `id`. Must be a string:", input_json$`id`))
        }
      } else {
        stop(paste("The JSON input `", input, "` is invalid for OldSnapshot: the required field `id` is missing."))
      }
      # check the required field `wiki`
      if (!is.null(input_json$`wiki`)) {
        if (!(is.character(input_json$`wiki`) && length(input_json$`wiki`) == 1)) {
          stop(paste("Error! Invalid data for `wiki`. Must be a string:", input_json$`wiki`))
        }
        # to validate URL. ref: https://stackoverflow.com/questions/73952024/url-validation-in-r
        if (!stringr::str_detect(input_json$`wiki`, "(https?|ftp)://[^ /$.?#].[^\\s]*")) {
          stop(paste("Error! Invalid data for `wiki`. Must be a URL:", input_json$`wiki`))
        }
      } else {
        stop(paste("The JSON input `", input, "` is invalid for OldSnapshot: the required field `wiki` is missing."))
      }
      # check the required field `url`
      if (!is.null(input_json$`url`)) {
        if (!(is.character(input_json$`url`) && length(input_json$`url`) == 1)) {
          stop(paste("Error! Invalid data for `url`. Must be a string:", input_json$`url`))
        }
        # to validate URL. ref: https://stackoverflow.com/questions/73952024/url-validation-in-r
        if (!stringr::str_detect(input_json$`url`, "(https?|ftp)://[^ /$.?#].[^\\s]*")) {
          stop(paste("Error! Invalid data for `url`. Must be a URL:", input_json$`url`))
        }
      } else {
        stop(paste("The JSON input `", input, "` is invalid for OldSnapshot: the required field `url` is missing."))
      }
      # check the required field `sha1`
      if (!is.null(input_json$`sha1`)) {
        if (!(is.character(input_json$`sha1`) && length(input_json$`sha1`) == 1)) {
          stop(paste("Error! Invalid data for `sha1`. Must be a string:", input_json$`sha1`))
        }
      } else {
        stop(paste("The JSON input `", input, "` is invalid for OldSnapshot: the required field `sha1` is missing."))
      }
      # check the required field `size`
      if (!is.null(input_json$`size`)) {
        if (!(is.numeric(input_json$`size`) && length(input_json$`size`) == 1)) {
          stop(paste("Error! Invalid data for `size`. Must be an integer:", input_json$`size`))
        }
      } else {
        stop(paste("The JSON input `", input, "` is invalid for OldSnapshot: the required field `size` is missing."))
      }
      # check the required field `jar`
      if (!is.null(input_json$`jar`)) {
        if (!(is.character(input_json$`jar`) && length(input_json$`jar`) == 1)) {
          stop(paste("Error! Invalid data for `jar`. Must be a string:", input_json$`jar`))
        }
        # to validate URL. ref: https://stackoverflow.com/questions/73952024/url-validation-in-r
        if (!stringr::str_detect(input_json$`jar`, "(https?|ftp)://[^ /$.?#].[^\\s]*")) {
          stop(paste("Error! Invalid data for `jar`. Must be a URL:", input_json$`jar`))
        }
      } else {
        stop(paste("The JSON input `", input, "` is invalid for OldSnapshot: the required field `jar` is missing."))
      }
    },

    #' @description
    #' To string (JSON format)
    #'
    #' @return String representation of OldSnapshot
    toString = function() {
      self$toJSONString()
    },

    #' @description
    #' Return true if the values in all fields are valid.
    #'
    #' @return true if the values in all fields are valid.
    isValid = function() {
      # check if the required `id` is null
      if (is.null(self$`id`)) {
        return(FALSE)
      }

      # check if the required `wiki` is null
      if (is.null(self$`wiki`)) {
        return(FALSE)
      }

      # check if the required `url` is null
      if (is.null(self$`url`)) {
        return(FALSE)
      }

      # check if the required `sha1` is null
      if (is.null(self$`sha1`)) {
        return(FALSE)
      }

      if (!str_detect(self$`sha1`, "^[0-9a-fA-F]{40}$")) {
        return(FALSE)
      }

      # check if the required `size` is null
      if (is.null(self$`size`)) {
        return(FALSE)
      }

      if (self$`size` < 0) {
        return(FALSE)
      }

      # check if the required `jar` is null
      if (is.null(self$`jar`)) {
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
      # check if the required `id` is null
      if (is.null(self$`id`)) {
        invalid_fields["id"] <- "Non-nullable required field `id` cannot be null."
      }

      # check if the required `wiki` is null
      if (is.null(self$`wiki`)) {
        invalid_fields["wiki"] <- "Non-nullable required field `wiki` cannot be null."
      }

      # check if the required `url` is null
      if (is.null(self$`url`)) {
        invalid_fields["url"] <- "Non-nullable required field `url` cannot be null."
      }

      # check if the required `sha1` is null
      if (is.null(self$`sha1`)) {
        invalid_fields["sha1"] <- "Non-nullable required field `sha1` cannot be null."
      }

      if (!str_detect(self$`sha1`, "^[0-9a-fA-F]{40}$")) {
        invalid_fields["sha1"] <- "Invalid value for `sha1`, must conform to the pattern ^[0-9a-fA-F]{40}$."
      }

      # check if the required `size` is null
      if (is.null(self$`size`)) {
        invalid_fields["size"] <- "Non-nullable required field `size` cannot be null."
      }

      if (self$`size` < 0) {
        invalid_fields["size"] <- "Invalid value for `size`, must be bigger than or equal to 0."
      }

      # check if the required `jar` is null
      if (is.null(self$`jar`)) {
        invalid_fields["jar"] <- "Non-nullable required field `jar` cannot be null."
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
# OldSnapshot$unlock()
#
## Below is an example to define the print function
# OldSnapshot$set("public", "print", function(...) {
#   print(jsonlite::prettify(self$toJSONString()))
#   invisible(self)
# })
## Uncomment below to lock the class to prevent modifications to the method or field
# OldSnapshot$lock()

