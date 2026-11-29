<p align="center">
  <img src="/.github/logo.png" alt="GMSEssentials Logo" width="800">
</p>

<p align="center">
  
  <img src="https://img.shields.io/github/license/GMSurvivors/GMSEssentials?style=flat-square" alt="License">
  <img src="https://img.shields.io/github/stars/GMSurvivors/GMSEssentials?style=flat-square" alt="GitHub Stars">
  <img src="https://img.shields.io/badge/Java-25%2B-ED8B00?style=flat-square&logo=openjdk&logoColor=white" alt="Java 25+">
  <img
  src="https://img.shields.io/github/last-commit/GMSurvivors/GMSEssentials?style=flat-square&logo=git" alt="Last Commit">
  <img src="https://img.shields.io/badge/Build-Maven-C71A36?style=flat-square&logo=apachemaven" alt="Maven">

# ℹ️ Information
**GMSEssentials** is a lightweight, high-performance alternative to EssentialsX for modern Paper servers. Designed with clean features in mind, it provides essential player commands, teleportation systems, homes, and utility tools for admins—without the bloated feature set.

## ✨ Features

* **Teleportation System**: Modern TPA commands with support for standard, reverse, and cancellation requests.

* **Death Recovery**: Return instantly to your last death point with `/back`.

* **Gamemode Shortcuts**: Quickly toggle gamemodes using concise shorthand commands (`/gms`, `/gmc`, etc.).

* **Homes System**: Simple location-saving system to quickly return to your base.

* **Global Warps**: Server-wide warp locations that any player can teleport to.

* **Spawn Point**: Set a server spawn with `/setspawn` and optionally send players there on join or respawn.

* **Admin Utilities**: Inventory inspection (`/invsee`), flight controls (`/fly`), dynamic player resizing (`/size`), and player maintenance (`/heal`, `/feed`, `/repair`, `/hat`).

* **Vault Integration**: Optional soft-dependency on [Vault](https://github.com/milkbowl/Vault) for economy-powered commands.

## 📥 Installation

**Requirements:** Paper 26.1+ and Java 25+. This is a native Paper plugin (using `paper-plugin.yml` and Paper's Brigadier command API), so it will not load on Spigot or Bukkit.

**Optional:** [Vault](https://www.spigotmc.org/resources/vault.34315/) plus any Vault-compatible economy plugin (EssentialsX Economy, CMI, etc.) if you want economy-powered commands. GMSEssentials runs fine without it — those commands simply won't be available until both are installed.

1. Download the latest `GMSEssentials.jar` release.

2. Place the `.jar` file into your server's `plugins/` directory.

3. Restart or start your server.

4. *(Optional)* Modify `plugins/GMSEssentials/config.yml` to adjust settings to your liking.

## 📜 Commands & Permissions

### 🌌 Teleportation System

| Command | Description | Permission | 
 | ----- | ----- | ----- | 
| `/tpa <player>` | Send a request to teleport to a player | `gmse.tpa` | 
| `/tpahere <player>` | Request a player to teleport to you | `gmse.tpa` | 
| `/tpaccept` | Accept an incoming teleport request | `gmse.tpa` | 
| `/tpacancel` | Cancel a pending teleport request you've received | `gmse.tpa` | 
| `/tpdeny` | Deny a pending teleport request you've received | `gmse.tpa` | 
| `/back` | Teleport back to your last death location | `gmse.back` | 

### 🎮 Gamemode Shortcuts

| Command | Gamemode | Permission | 
 | ----- | ----- | ----- | 
| `/gms [player]` | Survival | `gmse.admin` | 
| `/gmc [player]` | Creative | `gmse.admin` | 
| `/gma [player]` | Adventure | `gmse.admin` | 
| `/gmsp [player]` | Spectator | `gmse.admin` | 

### 🏠 Homes

| Command | Description | Permission | 
 | ----- | ----- | ----- | 
| `/sethome [name]` | Save your current location as a home (up to `homes.max-homes`, default 3) | `gmse.home` | 
| `/home [name]` | Teleport to a saved home location | `gmse.home` | 
| `/delhome <name>` | Delete a saved home | `gmse.home` | 
| `/homes` | List your saved homes | `gmse.home` | 
| `/echest [player]` | Open your ender chest, or another player's with `gmse.admin` | `gmse.echest` | 

### 🌍 Warps

Warps are shared server-wide and stored in `warps.yml`.

| Command | Description | Permission | 
 | ----- | ----- | ----- | 
| `/setwarp <name>` | Save your current location as a global warp | `gmse.warp.admin` | 
| `/warp <name>` | Teleport to a global warp | `gmse.warp` | 
| `/delwarp <name>` | Delete a global warp | `gmse.warp.admin` | 
| `/warps` | List all global warps | `gmse.warp` | 

### 🏁 Spawn

The spawn point is stored in `spawn.yml`. You can also teleport players there automatically on join or respawn via `config.yml`.

| Command | Description | Permission | 
 | ----- | ----- | ----- | 
| `/spawn` | Teleport to the server spawn | `gmse.spawn` | 
| `/setspawn` | Set the server spawn to your current location | `gmse.spawn.admin` | 

### 🛠️ Admin Utilities

| Command | Description | Permission | 
 | ----- | ----- | ----- | 
| `/invsee <player>` | View and manage a player's inventory | `gmse.admin` | 
| `/fly [player]` | Toggle flight mode for yourself or others | `gmse.admin` | 
| `/size <player> <scale>` | Change a player's scale attribute *(1.20.5+)* | `gmse.admin` | 
| `/heal [player]` | Restore your health, or another player's | `gmse.admin` | 
| `/feed [player]` | Restore your hunger, or another player's | `gmse.admin` | 
| `/repair [player\|all]` | Repair a held item, another player's item, or all your items | `gmse.admin` | 
| `/hat` | Equip your held item as your helmet | `gmse.admin` | 
| `/workbench` | Open a portable crafting table | `gmse.workbench` | 

### 💰 Economy

Requires [Vault](https://www.spigotmc.org/resources/vault.34315/). If another economy plugin (EssentialsX, CMI, etc.) is already registered with Vault, these commands use it; otherwise GMSEssentials provides its own lightweight economy automatically (see `economy.enabled` in `config.yml`).

| Command | Description | Permission | 
 | ----- | ----- | ----- | 
| `/balance [player]` | Check your own balance, or another player's with `gmse.admin` | `gmse.balance` | 
| `/pay <player> <amount>` | Send money to another player | `gmse.pay` | 
| `/eco <give\|take\|set> <player> <amount>` | Give, take, or set a player's balance | `gmse.admin` | 

`/bal` works as a shorthand for `/balance`.

## 🔑 Master Permissions

* `gmse.admin` — Grants access to `/invsee`, `/fly`, `/size`, `/heal`, `/feed`, `/repair`, `/hat`, `/gmse reload`, `/eco`, checking others' balance with `/balance`, viewing others' ender chests with `/echest <player>`, and the gamemode commands.
* `gmse.home` — `/sethome`, `/home`, `/delhome`, `/homes` *(default: everyone)*
* `gmse.warp` — `/warp`, `/warps` *(default: everyone)*
* `gmse.warp.admin` — `/setwarp`, `/delwarp` *(default: OP)*
* `gmse.spawn` — `/spawn` *(default: everyone)*
* `gmse.spawn.admin` — `/setspawn` *(default: OP)*
* `gmse.back` — `/back` *(default: everyone)*
* `gmse.tpa` — `/tpa`, `/tpahere`, `/tpaccept`, `/tpacancel`, `/tpdeny` *(default: everyone)*
* `gmse.echest` — `/echest` on yourself *(default: everyone)*
* `gmse.workbench` — `/workbench` *(default: everyone)*
* `gmse.balance` — `/balance` on yourself *(default: everyone)*
* `gmse.pay` — `/pay` *(default: everyone)*

Revoke any of these with a permissions plugin like LuckPerms to restrict a feature.

## ⚙️ Configuration

### `config.yml`

```yaml
homes:
  # The maximum number of named homes a player can set with /sethome.
  max-homes: 3

spawn:
  # Teleport players to the server spawn when they join.
  teleport-on-join: false
  # Teleport players to the server spawn whenever they respawn after dying.
  teleport-on-respawn: false

economy:
  # Whether GMSEssentials should provide its own economy when no other economy
  # plugin is already registered with Vault. Ignored if another one is present.
  enabled: true
  starting-balance: 100.0
  # The symbol shown before an amount, e.g. "$100.00". Change to "€", "£", etc. as needed.
  currency-symbol: "$"
  currency-singular: "Dollar"
  currency-plural: "Dollars"

prefix:
  # Set to false to remove the prefix from all command output.
  enabled: true
  # Colors use MiniMessage tags, e.g. <dark_gray> and <gold>.
  text: "<dark_gray>[</dark_gray><gold>GMSEssentials</gold><dark_gray>]</dark_gray>"
```

Every command message can be prefixed with `prefix.text` (enabled by default); a space is inserted between the prefix and the message. The prefix uses [MiniMessage](https://docs.advntr.dev/minimessage/format.html) tags for colors and formatting, while the messages themselves use `'&'` color codes and `{placeholder}` substitution (e.g. `back.death-message` and `home.saved`). Messages are grouped under `messages:` by the command they belong to (`generic`, `gamemode`, `size`, `fly`, `home`, `warp`, `spawn`, `heal`, `feed`, `repair`, `hat`, `echest`, `back`, `tpa`, `gmse`, `economy`, `invsee`). Run `/gmse reload` after editing to apply your changes without restarting.

```yaml
messages:
  home:
    saved: "Home '{name}' saved successfully."
    teleported: "Teleported to home '{name}'."
    # ...and so on for every other message. See the full config.yml for the complete list.
```

### `homes.yml`

Saved homes are stored separately in `plugins/GMSEssentials/homes.yml`, keyed by player UUID and then by home name. This file is managed automatically; you do not need to edit it by hand.

### `warps.yml`

Global warps are stored separately in `plugins/GMSEssentials/warps.yml`, keyed by warp name. This file is managed automatically; you do not need to edit it by hand.

### `spawn.yml`

The server spawn point is stored separately in `plugins/GMSEssentials/spawn.yml`. This file is managed automatically; you do not need to edit it by hand.

### `balances.yml`

If GMSEssentials is providing its own economy (see `economy.enabled` above), player balances are stored separately in `plugins/GMSEssentials/balances.yml`, keyed by player UUID. Also managed automatically. If another economy plugin is handling the economy instead, this file isn't used.

## 🤝 Contributing & Support

Found a bug or have a feature request? Please open an issue or submit a pull request on our GitHub repository.
