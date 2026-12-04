package handlers
import (
	"github.com/oapicf/prismlauncher-oldmcsnaps/models"
	"github.com/labstack/echo/v4"
	"net/http"
)

// GetArchivedMinecraftVersionInfo - Get archived Minecraft version info
func (c *Container) GetArchivedMinecraftVersionInfo(ctx echo.Context) error {
	return ctx.JSON(http.StatusOK, models.HelloWorld {
		Message: "Hello World",
	})
}


// GetOldMinecraftSnapshots - Get old Minecraft snapshots manifest
func (c *Container) GetOldMinecraftSnapshots(ctx echo.Context) error {
	return ctx.JSON(http.StatusOK, models.HelloWorld {
		Message: "Hello World",
	})
}

