# SudoCommand-NeoForge
A lightweight server-side NeoForge 1.21.1 mod that adds /sudo &lt;targets> &lt;message|/command> for operators, supporting selectors (@a, @p), mod commands, and safe permission checks.
# SudoCommand (NeoForge 1.21.1)

A lightweight, server-side utility mod for **Minecraft 1.21.1 (NeoForge)** that lets operators execute commands or send chat messages as other players.

## Usage
`/sudo <targets> <message | /command>`

- **Force a chat message:** `/sudo Steve Hello everyone!`
- **Force a command:** `/sudo @a /spawn`
- **Mod command support:** Works with vanilla commands, WorldEdit, and other mod commands (e.g., `/shop`).

## Permissions & Safety
- Requires **Operator (Permission Level 2)** to run `/sudo`.
- Commands run using the **target player's own permission level** (no privilege escalation). If a non-OP player is forced to run an OP command, Minecraft rejects it normally on their screen.
- **Server-side only:** Vanilla and unmodded clients can join without installing the mod.
