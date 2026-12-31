# FaceChat

A Java console demo of a small social network. Each account has its own binary search tree of contacts. Follow a four-person example to see how adding one friendship updates two trees and how an in-order traversal lists contacts by account number.

[Quick start](#quick-start) · [Sample network](#sample-network) · [Code guide](#code-guide) · [Tests](#tests) · [Troubleshooting](#troubleshooting)

## Quick start

You need a JDK with `javac` and `java` on your path. The demo uses the Java standard library. Open a terminal in the repository root, alongside `Test.java`.

```sh
javac -encoding UTF-8 Test.java Tester.java
java Test
```

The main menu opens as **A**. Enter one choice at a time, pressing Enter after each.

| Input | Menu choice | What happens |
| --- | --- | --- |
| `2` | Friends | Opens the contact menu. |
| `1` | Display friends | Offers a full list and two filters. |
| `1` | Display all friends | Prints **A, B, C** in account-number order. |

At the account prompt, type `back` to return to the display menu. Choose `4` to go back through each menu and log out from the main menu. Changes disappear when the process ends.

## Sample network

[The sample data](Test.java) creates four users and four two-way friendships. Each edge below represents a pair of contact entries.

```text
A ─── B ─── D
 ╲   ╱
   C
```

**Why does A appear in the list?** Each contact tree starts with its owner at the root. Adding A–B inserts B into A’s tree and A into B’s. Adding A–C puts C in A’s tree as well. D only connects to B, so D stays outside A’s list.

In **Display friends**, choose `2` or `3` to filter by hometown or workplace. Return to **Friends** and choose `3` for recommendations. You should see **D** once. The demo looks two steps away, excluding A and A’s existing contacts, then removes duplicates by account number.

## Code guide

| Start here | What to follow |
| --- | --- |
| [Test.java](Test.java) | Seeds the network and opens the menu. Use `java Test` for the walkthrough. |
| [Tester.java](Tester.java) | Starts an empty network. Run `java Tester`, choose `A` to register, then `B` to sign in with the generated account number. Use fictional details. |
| [Operator.java](Operator.java) | Creates a separate node for each side of a friendship and updates both contact trees. |
| [Tree.java](Tree.java) · [TreeNode.java](TreeNode.java) | Prints each record between visits to the left and right subtrees. |

## Tests

Use the same JDK as the demo (Java 8 or newer). The regression tests use the standard library and run without an interactive prompt.

```sh
javac -encoding UTF-8 FaceChatRegressionTest.java
java FaceChatRegressionTest
```

Expect `FaceChat regression tests passed.` The checks cover deletion with different tree shapes, shared user records, reciprocal contacts, duplicate recommendations, search filters, profile updates and returning to the main menu.

## Troubleshooting

| Symptom | What to do |
| --- | --- |
| The terminal cannot find `javac`. | Check `javac -version` and `java -version`. Make sure your JDK’s `bin` directory is on the path. |
| The program asks you to register. | Run `java Test` for the preloaded network. `java Tester` starts empty every time. |
| The Posts option says it is unavailable. | The [post actions](Post.java) are placeholders. Press `5` to return to the main menu. |
| No new suggestions appear. | A new network has no two-step connections. Run `java Test` to try the four-person example. |

> [!NOTE]
> This demo stores profiles and credentials in memory for a single session. Use fictional details and a disposable numeric password.
