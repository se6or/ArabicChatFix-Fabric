# ArabicChatFix-Fabric

**Latest verified build: Build #15**

A server-side Fabric mod that improves Arabic chat display for Bedrock players connecting to a Java server through Geyser and Floodgate.

## Compatibility

- Minecraft Java 26.3
- Fabric Loader 0.19.5+
- Fabric API
- Geyser-Fabric and Floodgate

Use the mod on the server; Bedrock players do not need to install a client-side mod.

## Latest build

Build #15 is the latest successful build and the version tested by the project owner.

- GitHub Actions run: [Build #15](https://github.com/se6or/ArabicChatFix-Fabric/actions/runs/47584845650)
- Commit: `a1544d85fe1fa3b7f0d16bea5647a762a89b6c6f`

Download the JAR from the Build #15 workflow artifact.

## Installation

1. Stop the test server and back it up.
2. Download and extract the Build #15 artifact.
3. Copy the mod JAR into the server's `mods` folder.
4. Keep Geyser and Floodgate installed.
5. Start the server and test Arabic chat from a Bedrock client.

Test on a separate server before using it on a production server.

## Notes

- The mod handles Arabic text after it is sent in chat.
- The Arabic text in the Bedrock chat input may still appear disconnected while typing. Fixing the input field requires a client-side change, which is not provided by this server-side mod.
- Minor character overlap may occur; the tested Build #15 output was considered acceptable by the project owner.

## License

MIT.
