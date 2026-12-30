# UDP file-sharing prototype

**Archived coursework · No active development**

This prototype demonstrates UDP messaging and role selection. It does not support reliable end-to-end file transfers.

A JavaFX experiment with seeder and leecher roles, datagram messages and local file lists. Select 1 or 2 in the console at startup.

## Setup

Open the branch root in an IDE, mark `src` as the source folder and select JDK 21. Use the branch root as the working directory. Add the JavaFX 21 SDK to the module path and enable `javafx.controls`.

Entry point: `acsse.csc2b.UdpPeerApp`.

Use a console-enabled IDE. The alternative entry point `acsse.csc2b.UdpPeerLauncher` opens the same mode chooser.

## Verification and limitations

The networking classes compile separately. The two peers have different default ports, and receiving on the UI thread can freeze the window. End-to-end file transfer is incomplete.
