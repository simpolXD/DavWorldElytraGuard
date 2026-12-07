# DavWorldElytraGuard changelog

## 1.0.1

- Fix reload authorization while continuing to honor the legacy reload permission.
- Publish as DavWorldElytraGuard; existing Bukkit plugin identifiers and data paths do not change.

## Source version 1.0.0

- Initial public source snapshot includes per-world restrictions on Elytra equipping and gliding.
- On restricted-world entry, move Elytra to inventory if configured and space is available; keep and warn when inventory is full.

## Verification

The exact release JAR enabled and handled console version and reload operations on isolated Paper 26.2 build 134 / Java 25, alongside PlaceholderAPI, Vault and LuckPerms. Unit regressions passed; this was a bounded check, not a production-load guarantee.
