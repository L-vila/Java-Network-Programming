# TCP image transfer

A JavaFX client and threaded Java TCP server for downloading an image by ID over port 5432.

## Setup

Open the branch root in an IDE, mark `src` as the source folder and select JDK 21. Use the branch root as the working directory. Add the JavaFX 21 SDK to the module path and enable `javafx.controls`.

Entry point: `accse.csc2b.server.ImageServer`.

Place a test JPEG at `data/server/sample.jpg`. The included index maps ID 1 to that file. Start the server, then run `accse.csc2b.client.ImageClient` in a second process. Connect and request ID 1.

## Verification and limitations

The server transferred test bytes successfully. Image listing and uploads are unfinished. The JavaFX client has not been run.
