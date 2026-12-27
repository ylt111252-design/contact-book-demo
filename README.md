**English** · [中文](README.zh-CN.md) · [Bahasa Melayu](README.ms.md)

# Contact book

Can two contacts share a name? Yes. Can one accidentally take the other's email? Try it in this single-file Java Swing demo.

![The editor with Kai selected and three fictional contacts](docs/editor.png)

## Run locally

Download [ContactBook.java](ContactBook.java). In that folder, use a desktop JDK 17 or newer. The demo starts with three fictional rows. It uses memory only and resets when closed.

```sh
java ContactBook.java
```

1. Select Kai. Change the email to `ADA@example.test` and press **Save**. The warning appears and the saved row is unchanged.
2. Change the email to `kai2@example.test`. Press **Save**, then search for `kai2`. The same ID appears.
3. Choose **New** to add another Kai with a different email. Select either row and try **Delete**. You can cancel before removal.

## Design and tests

An integer ID identifies each row. The directory checks the entire edit before replacing a contact. A case-insensitive email rule and linear search keep the example small. The email check only catches simple formatting errors. It cannot verify ownership or deliverability.

```sh
java -Djava.awt.headless=true ContactBook.java --test
```

This exercises the directory and the Swing editor without displaying a window. It covers duplicate edits, stale IDs, name collisions and filtering. The confirmation dialog is a manual check.

This is a standalone portfolio adaptation of a contact management exercise. The original coursework used a servlet and database stack. This desktop version runs without a server, network connection or database credentials.
