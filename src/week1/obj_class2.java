package week1;

import javax.print.DocFlavor;

class program{
    String Program_language="CPP";
    String Program_language2="Python";

    void skills(){
        System.out.println("Student knows above programming languages");
    }

    void display(){
        System.out.println("Student knows programming language"+" "+Program_language);
        System.out.println("Student knows programming language"+" "+Program_language2);
    }
}



public class obj_class2 {
    public static void main(String[] args) {

        program obj = new program();

        obj.display();
        obj.skills();
    }
}


