# Markdown Syntax Cheat Sheet

`.md` files are great for taking notes online, it is used universally around mathematicians, software developers, and sciences to write quick formatted notes without writing a lot of HTML tags

## Contents

1. [Headings](#1-headings)
2. [Text Emphasis](#2-text-emphasis)
3. [Paragraphs and Line Breaks](#3-paragraphs-and-line-breaks)
4. [Lists](#4-lists)
5. [Code Blocks](#5-code-blocks)
6. [Links and Images](#6-links-and-images)
7. [Blockquotes](#7-blockquotes)
8. [Tables](#8-tables)
9. [Horizontal Rules](#9-horizontal-rules)
10. [Escaping Special Characters](#10-escaping-special-characters)
11. [Emoji and Callouts](#11-emoji-and-callouts)
12. [Comments and HTML](#12-comments-and-html)

## 1. Headings

| You type | You get |
|---|---|
| `# Heading 1` | The largest heading, used for the page title |
| `## Heading 2` | A section heading, like "1. Headings" above |
| `### Heading 3` | A smaller heading inside a section |
| `#### Heading 4` ... `###### Heading 6` | Smaller headings, down to level 6 |

Put a space after the `#`. `#Heading` without a space is not a heading in most renderers.

## 2. Text Emphasis

| You type | You get |
|---|---|
| `**bold**` or `__bold__` | **bold** |
| `*italic*` or `_italic_` | *italic* |
| `***bold and italic***` | ***bold and italic*** |
| `~~strikethrough~~` | ~~strikethrough~~ |
| `` `inline code` `` | `inline code` |

Use backticks for any class, method or variable name inside a sentence, like `compareTo()`.

## 3. Paragraphs and Line Breaks

**New paragraph: leave a blank line**

```markdown
First paragraph.
 
Second paragraph.
```

You get:

First paragraph.

Second paragraph.

**A single Enter is ignored**

```markdown
Line one
Line two
```

You get one joined line: Line one Line two

**Force a line break**

```markdown
Line one<br>
Line two
```

You get:

Line one<br>
Line two

A blank line starts a new paragraph. To force a line break without a blank line, end the line with two spaces or use `<br>`.

## 4. Lists

**Bullet list**

```markdown
- Item
- Item
  - Nested item
```

You get:

- Item
- Item
    - Nested item

`+ Item` or `* Item` works the same as `- Item`.

**Numbered list**

```markdown
1. First
2. Second
3. Third
```

You get:

1. First
2. Second
3. Third

**Task list**

```markdown
- [ ] To do
- [x] Done
```

You get:

- [ ] To do
- [x] Done

Indent nested items by 2 to 4 spaces. Leave a blank line before a list that follows a paragraph.

## 5. Code Blocks

**With syntax colors**

````markdown
```java
int x = 5;
System.out.println(x);
```
````

You get:

```java
int x = 5;
System.out.println(x);
```

**Plain text**

````markdown
```
plain text block
```
````

You get:

```
plain text block
```

Three backticks open and close the block. The word after the opening backticks (`java`, `python`, `json`, `bash`) picks the syntax highlighting. Four backticks let you show three backticks inside a block.

## 6. Links and Images

| You type | You get |
|---|---|
| `[Oracle Java docs](https://docs.oracle.com)` | [Oracle Java docs](https://docs.oracle.com) |
| `<https://github.com>` | <https://github.com> |
| `[Notes](Lesson12_Enums.md)` | A "Notes" link to another file |
| `![diagram](images/uml.png)` | Shows the image. The text in `[ ]` is shown if it can't load. |

## 7. Blockquotes

**One line**

```markdown
> A quoted line.
```

You get:

> A quoted line.

**Several paragraphs**

```markdown
> Line one
>
> Line two
```

You get:

> Line one
>
> Line two

**With a bold label**

```markdown
> **Note:** read this first
```

You get:

> **Note:** read this first

Your notes use quotes for one-line definitions under a heading, such as the line under Exception Handling.

## 8. Tables

**Basic table**

```markdown
| Method | Returns |
|--------|---------|
| size() | int     |
```

You get:

| Method | Returns |
|--------|---------|
| size() | int     |

**Column alignment**

```markdown
| Left | Center | Right |
|:-----|:------:|------:|
| a    | b      | c     |
```

You get:

| Left | Center | Right |
|:-----|:------:|------:|
| a    | b      | c     |

Use `:---` for left, `:---:` for center and `---:` for right.

The second line (dashes) is required: it separates the header from the rows. The columns don't need to line up in the raw text, but it's easier to read when they do. Use `\|` for a literal pipe inside a cell.

## 9. Horizontal Rules

```markdown
Text above
 
---
 
Text below
```

You get:

Text above
 
---

Text below

`***` or `___` does the same thing.

Put a blank line above `---`. Directly under a line of text, `---` turns that text into a heading instead.

## 10. Escaping Special Characters

| You type | You get |
|---|---|
| `\*not italic\*` | \*not italic\* |
| `\# not a heading` | \# not a heading |
| `` \`not code\` `` | \`not code\` |

A backslash shows the next character literally. Characters you may need to escape:

```text
\ ` * _ { } [ ] ( ) # + - . ! |
```

## 11. Emoji and Callouts

**Emoji shortcodes**

```markdown
:warning: :bulb: :white_check_mark:
```

You get: ⚠️ 💡 ✅

Shortcodes are GitHub only. Pasting the emoji itself works everywhere.

**Note callout** (blue box on GitHub and Obsidian)

```markdown
> [!NOTE]
> Useful information.
```

You get:

> [!NOTE]
> Useful information.

**Warning callout** (orange box on GitHub and Obsidian)

```markdown
> [!WARNING]
> Be careful here.
```

You get:

> [!WARNING]
> Be careful here.

Other callout types: `[!TIP]`, `[!IMPORTANT]`, `[!CAUTION]`. Where callouts aren't supported, they show as a normal blockquote.

## 12. Comments and HTML

**Hidden comment**

```markdown
<!-- hidden comment -->
```

You get nothing. It's only visible in the raw file.

**Collapsible section**

```markdown
<details>
<summary>Show answer</summary>
 
B) Single Responsibility
 
</details>
```

You get a section that opens when clicked:

<details>
<summary>Show answer</summary>

B) Single Responsibility

</details>

**Subscript and superscript**

```markdown
H<sub>2</sub>O and x<sup>2</sup>
```

You get: H<sub>2</sub>O and x<sup>2</sup>

Most renderers accept basic HTML. `<details>` is handy for quiz answers you don't want to see right away.