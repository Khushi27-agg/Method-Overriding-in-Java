Method overriding is a core concept of Object-Oriented Programming (OOP) in Java.
It allows a child class to provide its own implementation of a method that is already defined in its parent class.

This concept enables runtime polymorphism, where the method call is resolved at runtime based on the object type, not the reference type.

# Objectives

Understand method overriding in Java

Learn runtime polymorphism

Use the @Override annotation

Understand super keyword usage

Learn covariant return types

# Key Rules of Method Overriding

Method name and parameters must be same

Inheritance is mandatory

Access modifier cannot be more restrictive

final and static methods cannot be overridden

Method call is resolved at runtime

# Example 1: Shape Area Calculation

Demonstrates method overriding using a base class Shape and derived classes Rectangle and Circle.

Same method area()

Different implementations

Runtime method selection

# Example 2: Vehicle Start Method

Demonstrates overriding with the super keyword.

Child class extends parent behavior

Parent method called using super.start()

# Example 3: Covariant Return Type

Demonstrates that a child class can return a more specific type than the parent method.

Parent returns Parent

Child returns Child
