# FaceChat

A Java console demo of a small social network. Each account has its own binary search tree of contacts. Follow a four-person example to see how adding one friendship updates two trees and how an in-order traversal lists contacts by account number.

[Quick start](#quick-start) · [Sample network](#sample-network) · [Code guide](#code-guide) · [Troubleshooting](#troubleshooting)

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

At the account prompt, type `back` to return to the display menu. Press **Ctrl+C** to stop the demo. Changes disappear when the process ends.

## Sample network

[The sample data](https://github.com/ZibangNie/FaceChat/blob/main/Test.java#L1-L45) creates four users and four two-way friendships. Each edge below represents a pair of contact entries.

```text
A ─── B ─── D
 ╲   ╱
   C
```

**Why does A appear in the list?** Each contact tree starts with its owner at the root. Adding A–B inserts B into A’s tree and A into B’s. Adding A–C puts C in A’s tree as well. D only connects to B, so D stays outside A’s list.

For a second view, choose `2` or `3` in **Display friends** to filter the tree by A’s hometown or workplace.

## Code guide

| Start here | What to follow |
| --- | --- |
| [Test.java](https://github.com/ZibangNie/FaceChat/blob/main/Test.java#L39-L45) | Seeds the network and opens the menu. Use `java Test` for the walkthrough. |
| [Tester.java](https://github.com/ZibangNie/FaceChat/blob/main/Tester.java#L11-L52) | Starts an empty network. Run `java Tester`, choose `A` to register, then `B` to sign in with the generated account number. Use fictional details. |
| [Operator.java](https://github.com/ZibangNie/FaceChat/blob/main/Operator.java#L382-L391) | Creates a separate node for each side of a friendship and updates both contact trees. |
| [Tree.java](https://github.com/ZibangNie/FaceChat/blob/main/Tree.java#L149-L155) · [TreeNode.java](https://github.com/ZibangNie/FaceChat/blob/main/TreeNode.java#L38-L44) | Prints each record between visits to the left and right subtrees. |

## Troubleshooting

| Symptom | What to do |
| --- | --- |
| The terminal cannot find `javac`. | Check `javac -version` and `java -version`. Make sure your JDK’s `bin` directory is on the path. |
| The program asks you to register. | Run `java Test` for the preloaded network. `java Tester` starts empty every time. |
| Pasted input skips a prompt. | Enter each selection separately. Several menus create their own input readers. |
| The main menu rejects `4` (Log out). | Stop with **Ctrl+C**. The [menu handler](https://github.com/ZibangNie/FaceChat/blob/main/Operator.java#L28-L45) has no branch for `4`. |

> [!CAUTION]
> Use disposable sample data. Editing a workplace or hometown can overwrite the display name, and deleting a contact with two child nodes can remove the wrong entry. In the sample, **Friends → Friend recommendations** lists B and C twice and misses D. The [post actions](https://github.com/ZibangNie/FaceChat/blob/main/Post.java#L64-L67) are placeholders.
