package main

import (
	"github.com/oapicf/prismlauncher-oldmcsnaps/handlers"
	"github.com/labstack/echo/v4"
	"github.com/labstack/echo/v4/middleware"
)

func main() {
	e := echo.New()

	//todo: handle the error!
	c, _ := handlers.NewContainer()

	// Middleware
	e.Use(middleware.Logger())
	e.Use(middleware.Recover())


	// GetArchivedMinecraftVersionInfo - Get archived Minecraft version info
	e.GET("/download/Minecraft-JSONs/:versionJsonId.json", c.GetArchivedMinecraftVersionInfo)

	// GetOldMinecraftSnapshots - Get old Minecraft snapshots manifest
	e.GET("/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json", c.GetOldMinecraftSnapshots)


	// Start server
	e.Logger.Fatal(e.Start(":8080"))
}
