# PrismLauncherOldMinecraftSnapshots

SDK-friendly OpenAPI description for PrismLauncher&#39;s old Minecraft snapshots metadata and the corresponding archived Minecraft version JSON documents hosted by Internet Archive.

## Building

To install the required dependencies and to build the elixir project, run:

```console
mix local.hex --force
mix do deps.get, compile
```

## Installation

If [available in Hex][], the package can be installed by adding `prism_launcher_old_minecraft_snapshots` to
your list of dependencies in `mix.exs`:

```elixir
def deps do
  [{:prism_launcher_old_minecraft_snapshots, "~> 1.0.0"}]
end
```

Documentation can be generated with [ExDoc][] and published on [HexDocs][]. Once published, the docs can be found at
[https://hexdocs.pm/prism_launcher_old_minecraft_snapshots][docs].

## Configuration

You can override the URL of your server (e.g. if you have a separate development and production server in your
configuration files).

```elixir
config :prism_launcher_old_minecraft_snapshots, base_url: "https://raw.githubusercontent.com"
```

Multiple clients for the same API with different URLs can be created passing different `base_url`s when calling
`PrismLauncherOldMinecraftSnapshots.Connection.new/1`:

```elixir
client = PrismLauncherOldMinecraftSnapshots.Connection.new(base_url: "https://raw.githubusercontent.com")
```

[exdoc]: https://github.com/elixir-lang/ex_doc
[hexdocs]: https://hexdocs.pm
[available in hex]: https://hex.pm/docs/publish
[docs]: https://hexdocs.pm/prism_launcher_old_minecraft_snapshots
