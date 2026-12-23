                               Javascript Notes
JavaScript (JS) is a programming language used to make websites interactive, dynamic, and functional.

                                2. Why do we use JavaScript?
1. Clicking a button and displaying a message.
2. Validating forms before submitting them.
3. Showing and hiding website content.
4. Updating content without reloading the page.
5. Creating animations and interactive elements.
6. Communicating with backend APIs.


Real-Time Examples of JavaScript
Let's understand JavaScript using examples from websites and applications we use every day.
1. Amazon – Add to Cart
buyandship.ph


Scenario: You click the Add to Cart button.

What happens?
1. You click the button.
2. JavaScript detects your click.
3. The cart count increases.
4. The cart updates without requiring a complete page reload.
2. Google – Search Suggestions
backlinko.com


Scenario: You type "JavaScript" in Google Search.

What happens?
1. JavaScript detects the text you type.
2. It helps send a search request.
3. Search suggestions appear.
4. You select a suggestion.
3. YouTube – Like Button
knowyourmeme.com


Scenario: You click the Like button.

What happens?
1. JavaScript detects the click.
2. The like button changes its appearance.
3. The like count may update.
4. The interaction is communicated to the backend.
4. Login Form Validation
getformflow.io


Scenario: You enter an incorrect email format.

What happens?
1. JavaScript checks the email.
2. It identifies an invalid format.
3. It displays an error message.
4. It prevents submission until the input is corrected.


                                    Variables 
A varaiable is a container that store the vlaues 

                                Rules of Variable 
-> Read Python notes 


## **Difference Between var, let and const in JavaScript**

| Comparison                  | var                             | let                                  | const                                |
| --------------------------- | ------------------------------- | ------------------------------------ | ------------------------------------ |
| Definition                  | Declares a variable             | Declares a variable                  | Declares a constant binding          |
| Reassignment                | Allowed                         | Allowed                              | Not allowed                          |
| Redeclaration in same scope | Allowed                         | Not allowed                          | Not allowed                          |
| Scope                       | Function scope                  | Block scope                          | Block scope                          |
| Hoisting                    | Yes, initialized as `undefined` | Yes, but in Temporal Dead Zone (TDZ) | Yes, but in Temporal Dead Zone (TDZ) |
| Initialization              | Optional                        | Optional                             | Mandatory                            |
| Modern usage                | Generally avoided               | Used when value changes              | Preferred by default                 |
| Introduced in               | ES5                             | ES6 (2015)                           | ES6 (2015)                           |

### **Examples**

| Keyword | Example                     | Result |
| ------- | --------------------------- | ------ |
| var     | `var age = 20; age = 25;`   | 25     |
| let     | `let age = 20; age = 25;`   | 25     |
| const   | `const age = 20; age = 25;` | Error  |

**Important points to remember:**

1. `var` – Function-scoped and allows redeclaration.
2. `let` – Block-scoped and allows reassignment.
3. `const` – Block-scoped and does not allow reassignment.

**Industry recommendation:** Use `const` by default, `let` when reassignment is required, and avoid `var` in modern JavaScript.


Operator	Name	Purpose
==	Equal to	Checks whether two values are equal after type conversion.
===	Strict Equal to	Checks whether both value and data type are equal.
!=	Not Equal to	Checks whether two values are not equal after type conversion.
!==	Strict Not Equal to	Checks whether value or data type is different.
>	Greater Than	Checks whether the left value is greater than the right value.
<	Less Than	Checks whether the left value is less than the right value.
>=	Greater Than or Equal to	Checks whether the left value is greater than or equal to the right value.
<=	Less Than or Equal to	Checks whether the left value is less than or equal to the right value.


Functions 
A function is a block of code that is used to do a specific task

Function Expression in JavaScript
1. What is a Function Expression?
A Function Expression means storing a function inside a variable.

2. Syntax

let greet = function() {
    console.log("Hello World");
};

greet();

. Why do we use Function Expression?
We use it when we want to:
1. Store a function inside a variable.
2. Pass a function as an argument to another function.
3. Control when a function is created and accessed.
4. Write callback functions.
4. Where is it used?
Function expressions are commonly used in:
- Event handling.
- Array methods like map(), filter() and forEach().
- Callback functions.
- Asynchronous JavaScript.



                                        Arrow Function
**Arrow Function** is a shorter and simpler way to write a function in JavaScript using the `=>` symbol.

### **Advantages of Arrow Functions**

1. **Short syntax:** Requires less code than normal functions.
2. **Easy to write:** Makes code cleaner and simpler.
3. **Lexical&#x20;**`this`**:** Inherits `this` from its surrounding scope.

### **Disadvantages of Arrow Functions**

1. **No own&#x20;**`this`**:** Cannot create its own `this` value.
2. **No&#x20;**`arguments`**&#x20;object:** Cannot access its own `arguments`.
3. **Cannot be used as constructors:** Cannot be called using the `new` keyword.


                            Return Statement
## **Return Statement in JavaScript**

### **1. Simple Definition**

**Return statement** is used to send a value back from a function to the place where the function was called.

### **2. Example**

```
let add = (a, b) => {
    return a + b;
};

let result = add(10, 20);

console.log(result);
```

**Output:**

```
30
```

### **3. How it works**

1. `add(10, 20)` calls the function.
2. `return a + b` calculates and sends back `30`.
3. The returned value is stored in `result`.
4. `console.log(result)` displays `30`.

### **4. Important Keywords**

- **return:** Sends a value back from a function.
- **Function Call:** Executes a function.
- **Returned Value:** The value received from the function.

### **5. Difference between console.log() and return**

| console.log()                        | return                          |
| ------------------------------------ | ------------------------------- |
| Displays a value.                    | Sends a value back.             |
| Used for output.                     | Used to get and reuse a result. |
| Does not return the displayed value. | Returns a value to the caller.  |

### **6. Advantages of Return**

1. Allows us to reuse function results.
2. Makes calculations easier to manage.
3. Helps pass values between functions.

### **7. Disadvantages of Return**

1. Code after `return` in the same function does not execute.
2. A function without an explicit return gives `undefined`.
3. A function returns only one value directly (multiple values can be grouped in an array or object).

                                        Strings in JS
A string is a sequence of character enclosed in single quote

Here is the JavaScript **String Methods Complete Reference**, arranged column-wise for easy learning and revision.

## **JavaScript String Methods**

### **1. Basic and character methods**

| Method          | Purpose                                            |
| --------------- | -------------------------------------------------- |
| `length`        | Counts characters                                  |
| `charAt()`      | Returns character at an index                      |
| `at()`          | Returns character using positive or negative index |
| `charCodeAt()`  | Returns UTF-16 code of a character                 |
| `codePointAt()` | Returns Unicode code point                         |
| `concat()`      | Joins two or more strings                          |

### **2. Searching methods**

| Method          | Purpose                                  |
| --------------- | ---------------------------------------- |
| `indexOf()`     | Finds first position                     |
| `lastIndexOf()` | Finds last position                      |
| `includes()`    | Checks whether text exists               |
| `startsWith()`  | Checks beginning of string               |
| `endsWith()`    | Checks ending of string                  |
| `search()`      | Searches using a regular expression      |
| `match()`       | Finds matches using a regular expression |
| `matchAll()`    | Returns all regular-expression matches   |

### **3. Extracting methods**

| Method        | Purpose                                      |
| ------------- | -------------------------------------------- |
| `slice()`     | Extracts part of a string                    |
| `substring()` | Extracts characters between indexes          |
| `substr()`    | Extracts using start and length (deprecated) |

### **4. Modifying and formatting methods**

| Method                | Purpose                            |
| --------------------- | ---------------------------------- |
| `toUpperCase()`       | Converts to uppercase              |
| `toLowerCase()`       | Converts to lowercase              |
| `toLocaleUpperCase()` | Locale-aware uppercase             |
| `toLocaleLowerCase()` | Locale-aware lowercase             |
| `trim()`              | Removes spaces from both ends      |
| `trimStart()`         | Removes spaces from beginning      |
| `trimEnd()`           | Removes spaces from ending         |
| `padStart()`          | Adds characters at beginning       |
| `padEnd()`            | Adds characters at ending          |
| `repeat()`            | Repeats a string                   |
| `replace()`           | Replaces first matching occurrence |
| `replaceAll()`        | Replaces all matching occurrences  |

### **5. Splitting and joining methods**

| Method     | Purpose                       |
| ---------- | ----------------------------- |
| `split()`  | Converts string into an array |
| `concat()` | Joins strings together        |

### **6. Comparison and other methods**

| Method            | Purpose                                  |
| ----------------- | ---------------------------------------- |
| `localeCompare()` | Compares two strings                     |
| `normalize()`     | Normalizes Unicode text                  |
| `isWellFormed()`  | Checks for valid Unicode surrogate pairs |
| `toWellFormed()`  | Replaces malformed surrogate pairs       |
| `toString()`      | Returns string representation            |
| `valueOf()`       | Returns primitive string value           |

## **7. String static methods**

These are called using `String`, not on an individual string variable.

| Method                   | Purpose                                 |
| ------------------------ | --------------------------------------- |
| `String.fromCharCode()`  | Creates string from UTF-16 codes        |
| `String.fromCodePoint()` | Creates string from Unicode code points |
| `String.raw()`           | Returns raw template string content     |

## **What should you master first?**

You don't need to memorize everything immediately.

First priority

1. `length`
2. `charAt()`
3. `at()`
4. `toUpperCase()`
5. `toLowerCase()`
6. `trim()`
7. `includes()`
8. `indexOf()`
9. `slice()`
10. `replace()`
11. `split()`
12. `startsWith()`
13. `endsWith()`
14. `repeat()`
15. `padStart()`

**Note:** `substr()` is deprecated, so don't use it in new code.

**My suggestion:** Learn the first 15 methods with examples and exercises. The remaining methods can be learned when you need them in projects.

                                    Arrays
    Array is a collection of multiple values stored in a single variable.


    Here are all **12 important JavaScript Array methods** with simple examples, syntax and output.

## **1. push() – Adds element at the end**

```
let fruits = ["Apple", "Mango", "Orange"];

fruits.push("Banana");

console.log(fruits);
```

Output: `["Apple", "Mango", "Orange", "Banana"]`

## **2. pop() – Removes last element**

```
let fruits = ["Apple", "Mango", "Orange"];

fruits.pop();

console.log(fruits);
```

Output: `["Apple", "Mango"]`

## **3. unshift() – Adds element at the beginning**

```
let fruits = ["Apple", "Mango", "Orange"];

fruits.unshift("Banana");

console.log(fruits);
```

Output: `["Banana", "Apple", "Mango", "Orange"]`

## **4. shift() – Removes first element**

```
let fruits = ["Apple", "Mango", "Orange"];

fruits.shift();

console.log(fruits);
```

Output: `["Mango", "Orange"]`

## **5. slice() – Extracts elements**

```
let numbers = [10, 20, 30, 40, 50];

let result = numbers.slice(1, 4);

console.log(result);
```

Output: `[20, 30, 40]`

Remember: Ending index is excluded. Original array is not modified.

## **6. splice() – Adds, removes or replaces elements**

**Removing elements:**

```
let numbers = [10, 20, 30, 40, 50];

numbers.splice(1, 2);

console.log(numbers);
```

Output: `[10, 40, 50]`

**Adding elements:**

```
let numbers = [10, 20, 30];

numbers.splice(1, 0, 15);

console.log(numbers);
```

Output: `[10, 15, 20, 30]`

**Replacing elements:**

```
let numbers = [10, 20, 30];

numbers.splice(1, 1, 25);

console.log(numbers);
```

Output: `[10, 25, 30]`

## **7. includes() – Checks whether an element exists**

```
let fruits = ["Apple", "Mango", "Orange"];

console.log(fruits.includes("Mango"));
```

Output: `true`

## **8. indexOf() – Finds element position**

```
let fruits = ["Apple", "Mango", "Orange"];

console.log(fruits.indexOf("Orange"));
```

Output: `2`

## **9. join() – Converts array into a string**

```
let fruits = ["Apple", "Mango", "Orange"];

console.log(fruits.join(" "));
```

Output: `Apple Mango Orange`

## **10. reverse() – Reverses array elements**

```
let numbers = [10, 20, 30, 40, 50];

numbers.reverse();

console.log(numbers);
```

Output: `[50, 40, 30, 20, 10]`

## **11. sort() – Sorts array elements**

**Ascending order:**

```
let numbers = [50, 10, 40, 20, 30];

numbers.sort((a, b) => a - b);

console.log(numbers);
```

Output: `[10, 20, 30, 40, 50]`

**Descending order:**

```
let numbers = [50, 10, 40, 20, 30];

numbers.sort((a, b) => b - a);

console.log(numbers);
```

Output: `[50, 40, 30, 20, 10]`

## **12. concat() – Combines arrays**

```
let boys = ["Ram", "Ravi"];
let girls = ["Priya", "Sneha"];

let students = boys.concat(girls);

console.log(students);
```

Output: `["Ram", "Ravi", "Priya", "Sneha"]`

## **Quick revision table**

| Method       | Changes original array? |
| ------------ | ----------------------- |
| `push()`     | Yes                     |
| `pop()`      | Yes                     |
| `unshift()`  | Yes                     |
| `shift()`    | Yes                     |
| `slice()`    | No                      |
| `splice()`   | Yes                     |
| `includes()` | No                      |
| `indexOf()`  | No                      |
| `join()`     | No                      |
| `reverse()`  | Yes                     |
| `sort()`     | Yes                     |
| `concat()`   | No                      |

## **Practice order**

I recommend mastering these methods in this order:

1. `push()`, `pop()`, `shift()`, `unshift()`
2. `slice()`, `splice()`
3. `includes()`, `indexOf()`
4. `join()`, `concat()`
5. `reverse()`, `sort()`

**Important:** `slice()` does not change the original array, whereas `splice()` changes the original array. This is a very important interview concept.

                                Objects
In JavaScript, an Object is a collection of related data stored as key-value pairs.


The main advantages of Objects in JavaScript are:

1. **Organize data:** Store related information in one place instead of creating multiple variables.
2. **Easy to manage:** Access, update, add, or delete information easily.
3. **Code reusability:** Create multiple objects with a similar structure.
4. **Represent real-world entities:** Represent students, employees, products, hotels, users, etc.
5. **Store functions:** Objects can contain functions (methods) along with data.
6. **Handle complex data:** Objects can contain arrays and other objects (nested objects).

**Example:**

Without an object:

```
let name = "Rahul";
let age = 22;
let city = "Bangalore";
```

With an object:

```
const student = {
    name: "Rahul",
    age: 22,
    city: "Bangalore"
};
```

**Main benefit:** Objects make JavaScript code more organized, manageable, and easier to work with.

In JavaScript, "this" is a keyword that refers to the object that is calling the method (in a regular object method).

example code :- 
const student = {
    name: "Rahul",
    age: 22,

    introduce() {
        console.log(this.name);
        console.log(this.age);
    }
};

student.introduce();

                            DOM & Events
## **1. DOM (Document Object Model)**

**Definition:** DOM is a programming interface that represents an HTML document as a tree of objects (elements), allowing JavaScript to access and modify HTML content, structure, and styles.

**Purpose:**

- Access HTML elements.
- Change text and content.
- Modify CSS styles.
- Add or remove HTML elements.
- Make web pages dynamic and interactive.

## **2. Events in JavaScript**

**Definition:** Events are actions or occurrences that happen in a web page, which JavaScript can detect and respond to.

**Purpose:**

- Respond to button clicks.
- Detect keyboard actions.
- Handle mouse movements.
- Respond to form submissions.
- React to user interactions.

**Simple difference:**

- **DOM:** Helps JavaScript access and manipulate HTML elements.
- **Events:** Help JavaScript respond to user actions.

