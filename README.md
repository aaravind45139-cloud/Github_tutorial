Complete Java Theory – Beginner to Advanced
Java is a high-level, object-oriented, platform-independent programming language. It is used to develop web applications, Android applications, enterprise software, and backend systems.

Below are the main Java topics explained in simple English. As requested, this is theory only — no programs or code examples.
1. Variables in Java
Definition: A variable is a named memory location used to store data in a program.

Variables are used to store information such as names, ages, marks, prices, and numbers.
Types of Variables
1. Local Variable
- Declared inside a method, constructor, or block.
- Can be accessed only within that particular method or block.
- Must be initialized before use.
2. Instance Variable
- Declared inside a class but outside methods.
- Every object gets its own copy.
- Stores individual object information.
3. Static Variable
- Declared using the static keyword.
- Belongs to the class rather than individual objects.
- Only one shared copy exists for the class.
2. Data Types in Java
Definition: Data types specify what kind of data a variable can store.

Java has two main categories of data types.
A. Primitive Data Types
Primitive data types are predefined data types in Java.
Data type	Purpose
byte	Stores small integer values
short	Stores short integer values
int	Stores integer values
long	Stores large integer values
float	Stores decimal values
double	Stores high-precision decimal values
char	Stores a single character
boolean	Stores true or false values

B. Non-Primitive Data Types
Non-primitive data types are used to represent more complex data.
1. String – Stores a sequence of characters.
2. Array – Stores multiple values of the same declared type.
3. Class – Defines objects and their properties and behaviours.
4. Object – An instance of a class.
5. Interface – Defines a contract that implementing classes follow.
3. Operators in Java
Definition: Operators are special symbols used to perform operations on variables and values.
Types of Operators
1. Arithmetic Operators
- Used for mathematical calculations.
- Addition, subtraction, multiplication, division, and modulus.
2. Relational Operators
- Used to compare two values.
- Greater than, less than, equal to, and not equal to.
3. Logical Operators
- Used to combine or reverse conditions.
- Logical AND, logical OR, and logical NOT.
4. Assignment Operators
- Used to assign values to variables.
- Simple and compound assignment.
5. Unary Operators
- Operate on a single operand.
- Increment, decrement, and unary plus or minus.
6. Bitwise Operators
- Perform operations on individual bits.
- AND, OR, XOR, complement, and shift operations.
7. Ternary Operator
- A conditional operator that selects one of two expressions based on a condition.
8. Instanceof Operator
- Checks whether an object belongs to a particular class or implements a particular interface.
4. If-Else Statements in Java
Definition: If-else statements are decision-making statements used to execute different blocks of code depending on conditions.
Types of Conditional Statements
1. if Statement
- Executes a block when a condition is true.
2. if-else Statement
- Executes one block when the condition is true and another when false.
3. if-else-if Ladder
- Checks multiple conditions one after another.
4. Nested if Statement
- An if statement inside another if statement.
5. Switch Statement
- Selects one execution path from multiple possible cases based on a value.
Purpose: Decision-making, checking eligibility, comparing values, and selecting options.
5. Functions (Methods) in Java
Definition: A method is a block of code designed to perform a particular task.

In Java, functions declared inside a class are generally called methods.
Types of Methods
1. Predefined Methods
- Methods already provided by Java libraries.
2. User-Defined Methods
- Methods created by programmers to perform specific tasks.
3. Static Methods
- Belong to the class and can be called without creating an object.
4. Instance Methods
- Belong to objects and generally require an object to call them.
5. Parameterized Methods
- Accept input values through parameters.
6. Non-Parameterized Methods
- Do not accept parameters.
7. Return-Type Methods
- Return a value after performing a task.
8. Void Methods
- Do not return a value.
Important Method Concepts
- Method Declaration: Defining a method.
- Method Calling: Requesting a method to execute.
- Parameters: Variables declared in a method definition to receive input.
- Arguments: Actual values passed during a method call.
- Return Statement: Sends a result back to the caller.
- Method Overloading: Defining multiple methods with the same name but different parameter lists.
6. Recursion in Java
Definition: Recursion is a programming technique in which a method calls itself to solve a problem.
Important Concepts
1. Recursive Method
- A method that calls itself.
2. Base Condition
- The stopping condition that prevents infinite recursive calls.
3. Recursive Call
- The process of calling the same method again.
4. Call Stack
- Memory structure that manages method calls and their execution.
Types of Recursion
1. Direct Recursion – A method calls itself directly.
2. Indirect Recursion – One method calls another method, which eventually calls the first method.
3. Tail Recursion – The recursive call is the final operation in the method.
4. Non-Tail Recursion – Some operations remain after the recursive call.
Applications
- Factorial calculations.
- Fibonacci sequence.
- Tree traversal.
- Searching algorithms.
- Divide-and-conquer algorithms.
7. OOPS in Java
Important topic for Java interviews
Definition: Object-Oriented Programming System (OOPS) is a programming approach based on classes and objects.

Java uses OOPS concepts to organize programs, improve code reusability, and make software easier to maintain.
Main OOPS Concepts
1. Class
- A class is a blueprint or template for creating objects.
- It defines properties and behaviours.
- It can contain variables, methods, and constructors.
2. Object
- An object is an instance of a class.
- It represents a real-world entity.
- It contains state and behaviour.
3. Encapsulation
- Encapsulation means wrapping data and methods together into a single unit.
- It protects data from direct unwanted access.
- It is commonly implemented using private variables and public getter and setter methods.
4. Inheritance
- Inheritance allows one class to acquire properties and methods from another class.
- It supports code reusability.
- The existing class is called the parent or superclass.
- The new class is called the child or subclass.
Types of Inheritance:
- Single Inheritance.
- Multilevel Inheritance.
- Hierarchical Inheritance.
- Multiple Inheritance (through interfaces in Java).
- Hybrid Inheritance (supported through interfaces).
5. Polymorphism
- Polymorphism means one name with multiple forms.
- It allows the same operation to behave differently in different situations.
Types:

1. Compile-Time Polymorphism
- Achieved through method overloading.
2. Runtime Polymorphism
- Achieved through method overriding and dynamic method dispatch.
6. Abstraction
- Abstraction means hiding implementation details and showing only essential functionality.
- It reduces complexity.
- Java supports abstraction through abstract classes and interfaces.
Additional OOPS Concepts
Concept	Explanation
Constructor	Special class member used to initialize objects
this keyword	Refers to the current object
super keyword	Refers to the parent class
Method Overloading	Same method name with different parameter lists
Method Overriding	Subclass provides its own implementation of an inherited method
Interface	Defines a contract for implementing classes
Abstract Class	A class that cannot be directly instantiated
Dynamic Binding	Method implementation is determined at runtime
Message Passing	Objects communicate through method calls


8. Quick Revision – All Topics
Topic	Main purpose
Variables	Store information
Data Types	Define the type of data
Operators	Perform operations
If-Else	Make decisions
Methods	Perform specific tasks
Recursion	Solve problems through repeated self-calls
Class	Blueprint for objects
Object	Instance of a class
Encapsulation	Protect data
Inheritance	Reuse existing code
Polymorphism	Multiple forms
Abstraction	Hide implementation details
