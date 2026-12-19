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