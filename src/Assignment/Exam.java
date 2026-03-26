package Assignment;

import java.util.Scanner;

public class Exam {
    public static void main(String[] args) {


//    Question one

//    1a.
//    (i) Sequence: Statement execute one after another
//    (ii) Selection(decision making) : Using if, if-else, switch.
//    (iii) Ileration (looping) : Using for, while,do-while

//     1b.
//        int[] numbers = {10, 25, 30, 45, 50};
//
//        for (int i = 0; i < numbers.length; i++) {
//            if (numbers[i] % 2 == 0) {
//                System.out.println(numbers[i] + " is Even");
//            } else {
//                System.out.println(numbers[i] + " is Odd");
//            }
//        }

//     1c
//      Polymorphism means many forms .it allows one method to perform different tasks
//        method overloading(Dynamic)
//        method overridden(Static)
//        class Animal {
//            void sound() {
//                System.out.println("Animal makes sound");
//            }
//        }
//
//        class Dog extends Animal {
//            void sound() {
//                System.out.println("Dog barks");
//            }
//        }

//        Question two
//        2b.
//        public class Calculator {
//            public static int add(int a, int b) {
//                return a + b;
//            }
//
//            public static void main(String[] args) {
//                Scanner input = new Scanner(System.in);
//
//                System.out.print("Enter first number: ");
//                int num1 = input.nextInt();
//
//                System.out.print("Enter second number: ");
//                int num2 = input.nextInt();
//
//                int result = add(num1, num2);  // Method call
//                System.out.println("Sum = " + result);
//            }
//        }
//        2c.
//        A superclass(parent class) is a class whose properties and method are inherited b another class
//        A subclass (child class) inherited from the superclass using extends.

//        class parent{
//            public void person(){
//                System.out.println("i am a parent");
//            }
//            class child extends parent{
//                public void person(){
//                    System.out.println("i am a child");
//                }
//            }
//        }
//        Relationship:
//        Subclass inherits variable and methods from the superclass
//        promotes code reuse
//        supports polymorphism

//        Question Three
//        3a.
//        (i). String is a class used to store text
//        (ii). Class a blueprint of creating objects
//        (iii). Method is a block of code used to perform a task
//        (iv). Array is a collection of the same data type
//        (v). Comment is used to explain code
//        (vi). variable is a container that store data.

//        3b.
//                Scanner input = new Scanner(System.in);
//                System.out.print("Enter score: ");
//                int score = input.nextInt();
//
//                if (score >= 70) {
//                    System.out.println("Grade: A");
//                } else if (score >= 60) {
//                    System.out.println("Grade: B");
//                } else if (score >= 50) {
//                    System.out.println("Grade: C");
//                } else {
//                    System.out.println("Grade: F");
//                }
//        3c

//        An abstract is class is a class that cannot be instantiated and may contain abstract methods (methods without body)
//        abstract class Shape {
//            abstract void draw();
//        }
//
//        class Circle extends Shape {
//            void draw() {
//                System.out.println("Drawing Circle");
//            }
//        }
//        Question Four
//        4a
//        Six Principles of Good Programming
//        1.	Simplicity
//        2.	Readability
//        3.	Modularity
//        4.	Reusability
//        5.	Efficiency
//        6.	Proper Documentation

//        4b
//        Primitive data types are basic data types that store
//        simple values directly in memory. Java has 8 primitive types: int, double, float, char, boolean, long, short, and byte.
//
//        Non-primitive (Reference) data types are reference types that store
//        memory addresses and can call methods. Examples include String, arrays, classes, interfaces, and objects.

//        4c
//        String name = "John";
//        int age = 20;
//        double height = 5.8;
//
//        System.out.println("Name: " + name);
//        System.out.println("Age: " + age);
//        System.out.println("Height: " + height);


//        Question Five

//        5a
//        Inheritance allows a class to acquire properties from another class

//        class Animal {
//            void sound() {
//                System.out.println("Animal makes sound");
//            }
//        }
//
//        class Dog extends Animal {
//            void sound() {
//                System.out.println("Dog barks");
//            }
//        }

//        5b.
//        1. int – Stores integers
//        2. double – Stores decimal numbers
//        3. char – Stores single character
//        4. boolean – Stores true/false
//        5. float
//        6. long
//        7. short
//        8. byte

//        5c
//        1.	if – Executes a block when a condition is true.
//        2.	if-else – Executes one block if true and another if false.
//        3.	switch – Selects one block from multiple fixed options based on a variable value.

//        Question Six
//        6a
//        Operators are symbols used to perform operations on variables and values.
//
//                Examples:
//	•	Arithmetic (+, -, *, /)
//	•	Relational (>, <, ==)
//	•	Logical (&&, ||)
//	•	Assignment (=)

//        6b.
//     (i) Arithmetic used to perform mathematics calculations examples (+, -, *, /)
//	   (ii) Relational used to compare two values examples (>, <, ==)

//        6c.
//        int a = 10;
//        a += 5;
//        a -= 3;
//        a *= 2;
//        a /= 4;
//        a %= 3;




    }
}