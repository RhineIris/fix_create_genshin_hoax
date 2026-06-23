# fix_create_genshin_hoax (Create Genshin Impact Fix)

Prevents Create: Genshin Impact from auto-opening the Genshin Impact download page.

## Chain

```
create                            — Create mod
    ↓ install
create_genshin_impact             — Auto-downloads Genshin Impact
    ↓ install this
fix_create_genshin_hoax           — Mixin blocks the download
    ↓ ???
```

## Technical

Mixin injects into `DownloadGenshinImpactProcedure.execute()` — cancels the `openUri()` call.

Target class referenced directly — activates if present, gracefully skips if not.

## Build

```bash
gradlew jar
```

Output in `build/libs/`.

## License

MIT License
