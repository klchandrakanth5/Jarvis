Here is the corrected and professionally structured version of your CSS notes. I've corrected the grammar, improved the technical explanations, and added your new topics: **Text Spacing and Text Size**.

# **CSS Notes**

## **1. Introduction to CSS**

CSS stands for **Cascading Style Sheets**. It controls the presentation, appearance, and layout of HTML elements.

- **C (Cascading):** Determines which CSS rule takes priority when multiple rules apply to the same element.
- **S (Style):** Defines the visual appearance of HTML elements.
- **S (Sheets):** Refers to the collection of style rules written in a stylesheet.

**Topics covered:** Introduction to CSS, Box Model, CSS Properties, CSS Rules, and CSS Text.

## **2. CSS Box Model**

CSS treats every HTML element as a rectangular box. This box consists of four parts, from inside to outside:

1. **Content:** The actual text, image, or other content inside the element.
2. **Padding:** The space between the content and the border.
3. **Border:** The boundary surrounding the padding and content.
4. **Margin:** The space outside the border that separates elements.

### **Block and Inline Elements**

By default, HTML elements are classified into different display types, including block and inline elements.

- **Block Elements:** Always start on a new line and occupy the full available width by default.

  Examples: `<div>`, `<h1>`, `<p>`, `<ul>`, `<li>`.
- **Inline Elements:** Do not start on a new line and occupy only the width required by their content.

  Examples: `<a>`, `<span>`, `<strong>`, `<em>`.

> **Note:** `<img>` and `<input>` are inline-level elements by default. They behave similarly to inline-block elements in many layout situations, allowing dimensions to be specified.

### **Difference Between Block and Inline Elements**

| **Block Elements**                                                      | **Inline Elements**                               |
| ----------------------------------------------------------------------- | ------------------------------------------------- |
| Always start on a new line.                                             | Start on the same line if space is available.     |
| Occupy the full available width by default.                             | Occupy only the width required by their content.  |
| Width and height can be specified.                                      | Width and height generally cannot be specified.   |
| Margin and padding can be applied on all four sides.                    | Horizontal margin and padding work normally.      |
| Can contain inline elements and other elements permitted by HTML rules. | Generally contain text and other inline elements. |
| The next block element starts on a new line.                            | Other inline elements can appear beside them.     |
| Examples: `<div>`, `<p>`, `<h1>`, `<section>`.                          | Examples: `<span>`, `<a>`, `<strong>`, `<em>`.    |

**Easy way to remember:**

- **Block:** New line + Full available width.
- **Inline:** Same line + Content width.

> **Note:** These are default behaviours. The CSS `display` property can change the behaviour of an element.

## **3. CSS Properties**

CSS properties can be classified into three main categories:

1. **Content Properties:** Control the appearance of content, such as font size, font weight, and text color.
2. **Box Properties:** Control the dimensions and spacing of elements, such as width, height, padding, border, and margin.
3. **Layout Properties:** Control the positioning and arrangement of elements using Flexbox, Grid, and Position.

## **4. CSS Rules**

CSS follows these basic rules:

1. **Syntax Rule:** Write CSS using selectors and declaration blocks.
2. **Selector Rule:** Select the HTML element you want to style.
3. **Property Rule:** Specify which visual property you want to change.
4. **Value Rule:** Assign a value to the selected property.
5. **Declaration Rule:** A property and its value together form a declaration.
6. **Semicolon Rule:** End each declaration with a semicolon (`;`).
7. **Curly Braces Rule:** Enclose declarations inside curly braces (`{ }`).
8. **Colon Rule:** Separate the property and its value using a colon (`:`).
9. **Comment Rule:** Write comments inside `/* */`.
10. **Specificity Rule:** More specific selectors generally take priority over less specific selectors.
11. **Inheritance Rule:** Some CSS properties are inherited from parent elements.
12. **Cascade Rule:** Determines which CSS declaration takes priority when multiple declarations apply to the same element.

**Basic Syntax:**

```
selector {
    property: value;
}
```

**Example:**

```
h1 {
    color: red;
    font-size: 30px;
}
```

## **5. CSS Text**

CSS provides several properties to control the appearance, size, spacing, alignment, and decoration of text.

### **5.1 Text Properties Overview**

The main categories of CSS text properties are:

1. Font Properties
2. Text Decoration
3. Text Transformation
4. Text Spacing
5. Text Alignment
6. Text Size
7. List Styling

### **5.2 Font Weight**

The `font-weight` property controls the thickness or boldness of text.

**Common values:**

| Value | Description |
| ----- | ----------- |
| `100` | Thin        |
| `200` | Extra Light |
| `300` | Light       |
| `400` | Normal      |
| `500` | Medium      |
| `600` | Semi Bold   |
| `700` | Bold        |
| `800` | Extra Bold  |
| `900` | Black       |

**General Guidance:**

- Headings: 500–900.
- Regular text: 300–400.

> **Note:** Normal text uses `400`, while bold text uses `700`.

### **5.3 Text Decoration**

The `text-decoration` property adds or removes decorative lines from text.

It includes three main components:

**1. Text Decoration Line:**

- `underline`
- `overline`
- `line-through`
- `none`

**2. Text Decoration Color:**

Defines the colour of the decorative line.

Examples: `red`, `blue`, `#ff0000`, `rgb()`.

**3. Text Decoration Style:**

- `solid`
- `double`
- `dotted`
- `dashed`
- `wavy`

**Example:**

```
p {
    text-decoration: underline wavy red;
}
```

### **5.4 Font Style**

The `font-style` property controls the style of the text.

**Values:**

- `normal` – Displays normal text.
- `italic` – Displays italic text.
- `oblique` – Displays slanted text.

**Example:**

```
p {
    font-style: italic;
}
```

### **5.5 Text Transform**

The `text-transform` property controls the capitalization of text.

| Value        | Description                                             |
| ------------ | ------------------------------------------------------- |
| `none`       | Displays text as originally written.                    |
| `uppercase`  | Converts all letters into uppercase.                    |
| `lowercase`  | Converts all letters into lowercase.                    |
| `capitalize` | Converts the first character of each word to uppercase. |

**Example:**

```
h1 {
    text-transform: uppercase;
}
```

### **5.6 List Style**

The `list-style` property controls the appearance of markers (bullets or numbers) in HTML lists.

| Value     | Description                 | Used With      |
| --------- | --------------------------- | -------------- |
| `none`    | Removes list markers.       | `<ul>`, `<ol>` |
| `disc`    | Displays a filled circle.   | `<ul>`         |
| `circle`  | Displays a hollow circle.   | `<ul>`         |
| `square`  | Displays a filled square.   | `<ul>`         |
| `decimal` | Displays numbers (1, 2, 3). | `<ol>`         |

**Example:**

```
ul {
    list-style: square;
}

ol {
    list-style: decimal;
}
```

> **Tip:** `list-style: none;` is commonly used to remove bullets from navigation menus.

### **5.7 Text Spacing**

CSS text spacing properties control the alignment and spacing of text, making it easier to read.

**Main Text Spacing Properties:**

1. Text Align
2. Line Height
3. Letter Spacing

**A. Text Align**

The `text-align` property specifies the horizontal alignment of text within an element.

**Values:**

| Value     | Description                                         |
| --------- | --------------------------------------------------- |
| `left`    | Aligns text to the left.                            |
| `right`   | Aligns text to the right.                           |
| `center`  | Aligns text to the centre.                          |
| `justify` | Distributes text evenly across the available width. |

**Example:**

```
p {
    text-align: center;
}
```

**B. Line Height**

The `line-height` property specifies the height of a line of text and controls the vertical spacing between lines.

**Common Units and Values:**

1. **Unitless:** `1.5`
2. **Percentage:** `150%`
3. **Pixels:** `24px`
4. **EM:** `1.5em`

**General Guidance:**

- Headings: Line height below `1.5`.
- Regular text: Line height between `1.5` and `2`.

**Example:**

```
p {
    line-height: 1.5;
}
```

> **Note:** Unitless values are generally recommended because they scale naturally with the font size.

**C. Letter Spacing**

The `letter-spacing` property controls the horizontal space between individual characters.

**Common Values:**

- `normal`
- `1px`
- `2px`
- `0.1em`
- `-1px`

**Example:**

```
h1 {
    letter-spacing: 2px;
}
```

### **5.8 Text Size**

The `font-size` property controls the size of the text.

**Main Topics:**

1. Font Size
2. CSS Units
3. Type Scale

**A. Font Size**

The `font-size` property specifies how large or small the text should appear.

**Example:**

```
h1 {
    font-size: 32px;
}

p {
    font-size: 16px;
}
```

**B. CSS Font Size Units**

CSS provides different units to define font sizes.

| Unit  | Description                                         | Example  |
| ----- | --------------------------------------------------- | -------- |
| `px`  | Fixed pixel size.                                   | `16px`   |
| `em`  | Relative to the parent's font size (for font-size). | `1.5em`  |
| `rem` | Relative to the root element's font size.           | `1.5rem` |
| `%`   | Relative to the parent's font size.                 | `120%`   |
| `vw`  | Relative to the viewport width.                     | `2vw`    |

**C. Type Scale**

A type scale is a predefined set of font sizes used to maintain consistent typography throughout a website.

**Example:**

| HTML Element | Font Size |
| ------------ | --------- |
| H1           | 36px      |
| H2           | 30px      |
| H3           | 24px      |
| H4           | 20px      |
| H5           | 18px      |
| H6           | 16px      |
| Paragraph    | 16px      |

> **Note:** These are example sizes, not mandatory CSS standards. You can adjust them according to your website design.

**My recommendation:** Keep this order when studying CSS Text:

1. Font Weight
2. Text Decoration
3. Font Style
4. Text Transform
5. List Style
6. Text Spacing
7. Text Size

This gives you a structured progression from basic text styling to typography and readability.