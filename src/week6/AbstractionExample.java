package week6;

abstract class lasya{
   abstract void carEngine();

   void brake(){
       System.out.println("I know brakes");
    }
}
class Priya extends lasya{
    @Override
    void carEngine() {
        System.out.println("BMW Car Engine");
    }
}

public class AbstractionExample {
    public static void main(String[] args) {
        lasya obj=new Priya();
        obj.carEngine();
        obj.brake();


    }
}

/*
Abstraction - 2 types

abstract class
interface

hiding implementation,showing only essential parts

Note:
if there is 1 abstract class or 1 interface there should be atleast 1 class which implements it
________________________________________________________________________________________________

abstract class

can have instance variables
contain constructors
supports only single inheritance
uses extends keyword
can have abstract or concrete methods
instance & static variable
_______________________________________________________________
interface

only public static final variable
no constructor
supports multiple inheritance
uses implements keyword
can have abstract & private,default,static methods
constants only
cannot create object

 */