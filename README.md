# EnigmaChat
A simple client-side Fabric mod for Minecraft that encrypts your chat messages. Useful if you want to keep private chats unreadable in server chat logs or talk on anarchy/SMP servers, so admins can't understand your messages.

Both you and the person you're talking to need the mod installed with the same keys configured. Everyone else just sees random characters.

## How it works
The mod takes your message and encrypts it using the Vigenère cipher (seeded by your keyword), employing a shuffled alphabet (seeded by another keyword). Everything happens on the client before the packet leaves your game, so no server-side plugins or mods are required.

## Features
- **Encrypted whispers (`/ew`):** Send encrypted messages directly to another player (wraps standard `/msg` or `/w` by default, configurable).
- **Built-in command support:** Can automatically encrypt outgoing messages in standard commands like `/w`, `/msg`, etc.
- **Quick toggle keybind:** Bind a key in Controls to toggle auto-encryption on the fly.
- **In-game config:** Edit keys, toggle features, and change command aliases via Mod Menu and Cloth Config.

## Requirements
- Fabric Loader
- [Fabric API](https://modrinth.com/mod/fabric-api)
- [Fabric Language Kotlin](https://modrinth.com/mod/fabric-language-kotlin)
- [Cloth Config API](https://modrinth.com/mod/cloth-config)
- [Mod Menu](https://modrinth.com/mod/modmenu) *(optional, for editing settings in-game)*

## Setup & Usage
1. Drop the mod `.jar` and dependencies into your `.minecraft/mods` folder.
2. Open **Mod Menu** in-game (or edit `config/enigmachat.toml`) and set your **Encryption Key** and **Shuffle Key**.
3. Share those exact keys with your friend.
4. Use `/ew <player> <message>` or set up built-in commands, like `/w`, `/msg`, etc.

## Screenshots
### What you and your friends see
<img width="1280" height="189" alt="image" src="https://github.com/user-attachments/assets/b879efe8-7dd9-4732-843d-d9a96395520b" />

### What everyone else (admins, console) sees
<img width="970" height="159" alt="image" src="https://github.com/user-attachments/assets/35903c1a-bb21-45ee-b3b5-423d64359984" />

<details>
<summary><h3>Mod config (click to expand)</h3></summary>

<img width="1280" height="951" alt="image" src="https://github.com/user-attachments/assets/791efcb9-d5fd-4ebb-bd6b-f6872da2b1ac" />

</details>

## Planned Features
Currently, the mod only encrypts private messages (`/ew`, `/msg`, `/w`, etc.). Here is what's planned for future updates:
- **Public chat encryption:** A dedicated command and an auto-encrypt toggle for regular/local chat messages.
- **Ports to other versions and modloaders**

## Building
```bash
git clone https://github.com/ProstoAzya/enigmachat.git
cd enigmachat
./gradlew build
```
The compiled `.jar` will be in `build/libs/`.
