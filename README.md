Vehicle Management System - Assignment 2
Project Overview
This is a simple system to manage different types of vehicles like cars, motorcycles, and trucks. The main goal was to use Java OOP principles like inheritance and abstract classes.

Class Structure
Vehicle: This is the main abstract class. It has the basic info like brand and year.

Car, Motorcycle, Truck: These are subclasses. They inherit from Vehicle but have their own details (like number of doors or cargo capacity).

Driver: A class for the person driving the vehicle. I used it to show how classes can be connected.

OOP Principles Used
Inheritance: All vehicles use the same base code from the Vehicle class.

Abstraction: You can't create a generic "Vehicle" object, you have to pick a specific type.

Method Overriding: Each vehicle type has its own way of starting the engine.

Polymorphism: I used a Vehicle array to start the engines of all vehicles in one loop.

How to Run
Open your terminal in the project folder.

Compile: javac src/*.java

Run: java -cp src Main

Reflection
Inheritance made the code much cleaner because I didn't have to repeat fields like "brand" in every class. Using "protected" was a bit tricky at first, but it helped me let the subclasses see the data they need. The most interesting part was assigning one driver to different cars.