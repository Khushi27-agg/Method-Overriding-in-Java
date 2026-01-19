//Example 1
class Shape {
    double area() {
        return 0;
    }
}

class Rectangle extends Shape {
    @Override
    double area() {
        return 10 * 5;
    }
}

class Circle extends Shape {
    @Override
    double area() {
        return 3.14 * 7 * 7;
    }
}

//Example 2
class Vehicle {
    void start() {
        System.out.println("Vehicle starting");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        super.start();   // calls parent method
        System.out.println("Car starting with key");
    }
}

//Example 3
class Parent {
    Parent get() {
        return this;
    }
}

class Child extends Parent {
    @Override
    Child get() {
        return this;
    }
}

class Main {
    public static void main(String[] args) {
        Shape obj = new Circle();
        System.out.println(obj.area());
        
        Vehicle obj2 = new Car();
        obj2.start();
        
        Parent obj3 = new Child();
        obj3.get();
        System.out.println(obj3.getClass().getName());

    }
}