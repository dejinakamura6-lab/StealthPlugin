# StealthPlugin Configuration

# Hide commands run by stealth players from console
hide-player-commands: true

# Hide commands run from console if they match stealth-commands list
hide-console-commands: true

# Hide command output/response from console (best effort)
hide-command-output: true

# List of commands to always hide (without slash).
# Any command starting with these strings will be hidden.
# Example: "gamemode" will hide /gamemode, /gamemode survival, etc.
stealth-commands:
  - gamemode
  - tp
  - give
  - op
  - deop
  - ban
  - kick
  - stealthadd
  - stealthremove
  - stealthlist
  - stealthreload

# Players (by UUID) whose ALL commands are hidden from console.
# Managed via /stealthadd player <name> in-game.
stealth-players: []
