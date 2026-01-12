# Hytale Plugin Template

A boilerplate project for creating Hytale plugins using Kotlin.

## Requirements

- JDK 17+ (install via `brew install openjdk@17`)
- Set `JAVA_HOME` in your shell profile:
  ```bash
  export JAVA_HOME=/opt/homebrew/opt/openjdk@17
  export PATH="$JAVA_HOME/bin:$PATH"
  ```

## Quick Start

1. Clone/copy this template
2. Update `settings.gradle.kts` with your plugin name
3. Update `build.gradle.kts` with your group/version
4. Update `mod.json` with your plugin metadata
5. Rename the package in `src/main/kotlin/` to match your plugin

## Building

```bash
./gradlew build
```

Output JAR: `build/libs/my-hytale-plugin-1.0.0.jar`

## Project Structure

```
my-hytale-plugin/
├── build.gradle.kts          # Build configuration
├── settings.gradle.kts       # Project name
├── mod.json                  # Plugin manifest for Hytale
├── gradlew                   # Gradle wrapper script
├── gradle/wrapper/           # Gradle wrapper files
└── src/main/kotlin/          # Kotlin source code
    └── com/example/plugin/
        └── MyPlugin.kt       # Main plugin class
```

## Configuration

### build.gradle.kts

Update these values:
- `group` - Your package namespace (e.g., `com.yourname`)
- `version` - Plugin version
- `pluginName` - Output JAR name

### mod.json

Update these fields:
- `id` - Unique plugin identifier (lowercase, underscores)
- `name` - Display name
- `description` - What your plugin does
- `authors` - Your name/team
- `entrypoint` - Full class path to your main class

## TODO (Once Hytale API is Available)

- [ ] Add Hytale maven repository to `build.gradle.kts`
- [ ] Add Hytale API dependency
- [ ] Implement proper plugin interface/annotations
- [ ] Update entry point hooks to match official API

## Publishing to CurseForge

1. Create account at https://www.curseforge.com/hytale
2. Create new project
3. Upload your JAR from `build/libs/`
