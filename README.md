# Localhost socket exercise

A Java console exercise that tries a selection of local TCP ports and prints connection details.

## Setup

Open the branch root in an IDE, mark `src` as the source folder and select JDK 21. Use the branch root as the working directory.

Entry point: `LocalPortCheck`.

## Verification and limitations

Compiled with Java 21. The loop samples every fifth port. A previous connection can affect subsequent status messages.
