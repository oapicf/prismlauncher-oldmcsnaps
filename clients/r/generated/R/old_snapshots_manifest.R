#' Create a new OldSnapshotsManifest
#'
#' @description
#' OldSnapshotsManifest Class
#'
#' @docType class
#' @title OldSnapshotsManifest
#' @description OldSnapshotsManifest Class
#' @format An \code{R6Class} generator object
#' @field old_snapshots  list(\link{OldSnapshot})
#' @importFrom R6 R6Class
#' @importFrom jsonlite fromJSON toJSON
#' @export
OldSnapshotsManifest <- R6::R6Class(
  "OldSnapshotsManifest",
  public = list(
    `old_snapshots` = NULL,

    #' @description
    #' Initialize a new OldSnapshotsManifest class.
    #'
    #' @param old_snapshots old_snapshots
    #' @param ... Other optional arguments.
    initialize = function(`old_snapshots`, ...) {
      if (!missing(`old_snapshots`)) {
        stopifnot(is.vector(`old_snapshots`), length(`old_snapshots`) != 0)
        sapply(`old_snapshots`, function(x) stopifnot(R6::is.R6(x)))
        self$`old_snapshots` <- `old_snapshots`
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
    #' @return OldSnapshotsManifest as a base R list.
    #' @examples
    #' # convert array of OldSnapshotsManifest (x) to a data frame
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
    #' Convert OldSnapshotsManifest to a base R type
    #'
    #' @return A base R type, e.g. a list or numeric/character array.
    toSimpleType = function() {
      OldSnapshotsManifestObject <- list()
      if (!is.null(self$`old_snapshots`)) {
        OldSnapshotsManifestObject[["old_snapshots"]] <-
          self$extractSimpleType(self$`old_snapshots`)
      }
      return(OldSnapshotsManifestObject)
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
    #' Deserialize JSON string into an instance of OldSnapshotsManifest
    #'
    #' @param input_json the JSON input
    #' @return the instance of OldSnapshotsManifest
    fromJSON = function(input_json) {
      this_object <- jsonlite::fromJSON(input_json)
      if (!is.null(this_object$`old_snapshots`)) {
        self$`old_snapshots` <- ApiClient$new()$deserializeObj(this_object$`old_snapshots`, "array[OldSnapshot]", loadNamespace("openapi"))
      }
      self
    },

    #' @description
    #' To JSON String
    #' 
    #' @param ... Parameters passed to `jsonlite::toJSON`
    #' @return OldSnapshotsManifest in JSON format
    toJSONString = function(...) {
      simple <- self$toSimpleType()
      json <- jsonlite::toJSON(simple, auto_unbox = TRUE, digits = NA, ...)
      return(as.character(jsonlite::minify(json)))
    },

    #' @description
    #' Deserialize JSON string into an instance of OldSnapshotsManifest
    #'
    #' @param input_json the JSON input
    #' @return the instance of OldSnapshotsManifest
    fromJSONString = function(input_json) {
      this_object <- jsonlite::fromJSON(input_json)
      self$`old_snapshots` <- ApiClient$new()$deserializeObj(this_object$`old_snapshots`, "array[OldSnapshot]", loadNamespace("openapi"))
      self
    },

    #' @description
    #' Validate JSON input with respect to OldSnapshotsManifest and throw an exception if invalid
    #'
    #' @param input the JSON input
    validateJSON = function(input) {
      input_json <- jsonlite::fromJSON(input)
      # check the required field `old_snapshots`
      if (!is.null(input_json$`old_snapshots`)) {
        stopifnot(is.vector(input_json$`old_snapshots`), length(input_json$`old_snapshots`) != 0)
        tmp <- sapply(input_json$`old_snapshots`, function(x) stopifnot(R6::is.R6(x)))
      } else {
        stop(paste("The JSON input `", input, "` is invalid for OldSnapshotsManifest: the required field `old_snapshots` is missing."))
      }
    },

    #' @description
    #' To string (JSON format)
    #'
    #' @return String representation of OldSnapshotsManifest
    toString = function() {
      self$toJSONString()
    },

    #' @description
    #' Return true if the values in all fields are valid.
    #'
    #' @return true if the values in all fields are valid.
    isValid = function() {
      # check if the required `old_snapshots` is null
      if (is.null(self$`old_snapshots`)) {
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
      # check if the required `old_snapshots` is null
      if (is.null(self$`old_snapshots`)) {
        invalid_fields["old_snapshots"] <- "Non-nullable required field `old_snapshots` cannot be null."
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
# OldSnapshotsManifest$unlock()
#
## Below is an example to define the print function
# OldSnapshotsManifest$set("public", "print", function(...) {
#   print(jsonlite::prettify(self$toJSONString()))
#   invisible(self)
# })
## Uncomment below to lock the class to prevent modifications to the method or field
# OldSnapshotsManifest$lock()

