# ArabicChatFix-Fabric

**Experimental prototype — not a stable release.**

A server-side Fabric mod experiment for Arabic chat in mixed Java + Bedrock servers using Geyser and Floodgate.

## Goal

- Java recipients should receive the original logical Unicode message.
- Floodgate-authenticated Bedrock recipients should receive Arabic presentation forms in visual RTL order.
- Messages without Arabic should continue through vanilla chat.
- The mod does not change the sender's stored profile or world data.

## Target environment (not yet verified)

- Minecraft Java 26.3
- Java 25+
- Fabric Loader 0.19.5+
- Fabric API 0.169.0+26.3
- Geyser-Fabric and Floodgate installed

These version values are the initial target only. Successful compilation and runtime compatibility have not yet been demonstrated.

## Build

Requires JDK 25 and a compatible Gradle installation:

```bash
gradle build
```

The JAR should be generated under `build/libs/` if the build succeeds.

## Install only on a test server

1. Back up the server and world.
2. Build the project.
3. Put the generated JAR in the test server's `mods` folder.
4. Keep Geyser and Floodgate installed.
5. Restart and inspect the log.
6. Test messages from both Java and Bedrock accounts.

Do not install this prototype on a production server until it has been compiled and tested.

## Known limitations

- This implementation cancels vanilla chat broadcast and re-sends messages as system messages per recipient.
- Chat signing, reporting, moderation metadata, chat formatting, and compatibility with other chat mods may be affected.
- Arabic shaping and bidi output must be tested in the actual Bedrock client; presentation-form support and punctuation/number ordering can vary.
- The project has not yet passed a build or runtime test.

## License

MIT.
