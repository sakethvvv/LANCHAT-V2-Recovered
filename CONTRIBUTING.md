# Contributing

Thanks for helping document or continue LANCHAT.

## Before changing recovered files

- Treat `app/` as decompiler output. Confirm important behavior against the APK or bytecode before relying on a decompiled expression.
- Keep protocol observations and implementation guesses clearly separated in documentation.
- Do not add signing keys, passwords, private keys, local databases, or personal chat data.
- Do not claim a feature is verified on phones unless it was tested on physical devices.

## Suggested changes

- Improve recovery notes with reproducible evidence and file references.
- Add protocol fixtures or tests in a separate, buildable project.
- Port behavior into a clean Kotlin Android project rather than treating decompiled Java-style output as original source.

When opening a pull request, describe the evidence, devices or test setup used, and any known limitations.
