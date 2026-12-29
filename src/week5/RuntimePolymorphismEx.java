package week5;

class LasyaDad{

    void laddu(){
        System.out.println("LasyaDad Won");
    }

}

class Lasya extends LasyaDad{
    void laddu(){
        System.out.println("Lasya Won");
    }

    void jumkha(){
        System.out.println("Lakme jumkha");
    }
}


public class RuntimePolymorphismEx {
    public static void main(String[] args) {

//        Lasya obj = new LasyaDad();
//        Lasya obj2 = new Lasya();

        LasyaDad obj = new Lasya();

        Lasya obj2 = new Lasya();

        obj.laddu();
        obj2.jumkha();
    }
}
/*
LasyaDad obj = new Lasya();
 reference
 */