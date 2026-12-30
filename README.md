# MusicNet document transfer

A JavaFX client and TCP server that use MUSICIN, LIST, MUSICDOWN and MUSICOUT for login, document listing, downloads and logout on port 2024.

## Setup

Open the branch root in an IDE, mark `src` as the source folder and select JDK 21. Use the branch root as the working directory. Add the JavaFX 21 SDK to the module path and enable `javafx.controls`.

Entry point: `csc2b.server.MusicServer`.

Create `data/server/Users.txt` with one made-up username and a disposable password separated by a space on a single line. Start the server, then launch `csc2b.client.MusicClient` in a second process. The included document index maps ID 1 to a plain-text sample.

## Verification and limitations

Login, listing, download and logout passed a local server test with dummy data. The server accepts one client per launch. Login state is not enforced on subsequent commands. Use only disposable test data in an isolated local environment.
