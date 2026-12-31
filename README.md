# Elytra Slot! (unofficial 26.4 Fabric port)

A dedicated elytra slot so you can wear a chestplate and an elytra at the same time, with
vanilla-exact flight, durability, Mending and rendering. Click the elytra in and out like any
other slot, shift-click it in, or right-click an elytra in your hand to equip it.

This is an unofficial Minecraft **26.4** Fabric port of
[Elytra Slot! 3.0.0](https://github.com/fmpapierz/Elytra-Slot) by fmpapierz (warwa), MIT licensed.
Changes from upstream:

- Built for Minecraft 26.4 (Fabric only).
- Uses the mod's own inventory slot by default (`slotProvider: "builtin"` in `config/elytraslot.json`),
  even when Trinkets is installed, and does not add a Trinkets elytra slot.

The elytra is stored in the vanilla BODY equipment slot, the same place Elytra Slot 1.2.1 (kadmiel)
keeps it, so an elytra already worn there stays worn after switching.

Install on the server and on every client. Needs Fabric API. Trinkets and Mod Menu are optional.

## 3.0.0-tm2

Fixed: in the creative inventory the elytra slot sat on top of the second hotbar slot. It is next to the armor slots again.
