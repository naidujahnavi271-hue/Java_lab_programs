package week3.StringTut;

public class StringEx {
    public static void main(String[] args) {

        String s="Jahnavi ";
        String s2=s.concat("Naidu");
        System.out.println(s2);
        String a="Jahnavi";
        String b="Jahnavi";
        System.out.println(a==b);
    }
}
/*
String is immutable,it creates new object
2 ways to create object:

1)String literal
2)new keyword

==check address reference
.equals checks content value

String literal stores in scp-string constant pull-same address for already existing content
new keyword stores in Heap-different address

scp-one refers to many variables if its created ones it wont be created again
heap - creates new variable even if the same content exists
 */
