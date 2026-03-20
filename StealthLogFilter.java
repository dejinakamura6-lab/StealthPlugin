name: StealthPlugin
version: 1.0.0
main: com.stealthplugin.StealthPlugin
api-version: 1.19
description: Hides selected commands and players from server console logs.
authors: [You]

commands:
  stealthadd:
    description: Add a player or command to the stealth list
    usage: /stealthadd <player|command> <name>
    permission: stealth.admin
  stealthremove:
    description: Remove a player or command from the stealth list
    usage: /stealthremove <player|command> <name>
    permission: stealth.admin
  stealthlist:
    description: List all stealth players and commands
    usage: /stealthlist
    permission: stealth.admin
  stealthreload:
    description: Reload the stealth config
    usage: /stealthreload
    permission: stealth.admin

permissions:
  stealth.admin:
    description: Full access to StealthPlugin management
    default: op
