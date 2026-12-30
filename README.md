# TCP quiz server

A one-client quiz with South African greetings. The server listens on port 7777. Reply to HOWZIT with SUPER, then send up to four answers prefixed with ANS.

## Setup

Open the branch root in an IDE, mark `src` as the source folder and select JDK 21. Use the branch root as the working directory.

Entry point: `QuizServerApp`.

## Verification and limitations

A four-answer session passed a local test. Early disconnects and the CHEERS command still need more reliable handling.
