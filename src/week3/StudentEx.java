package week3;

class Student{
    int ID;
    String name;

    public Student() {
    }

    public Student(int ID, String name) {
        this.ID = ID;
        this.name = name;
    }

    void display() {
        System.out.println(ID);
        System.out.println(name);
    }

}


public class StudentEx {
    public static void main(String[] args){

        Student obj1 = new Student();
        Student obj2= new Student(1,"Jahnavi");

        obj1.display();
        obj2.display();
    }

}
