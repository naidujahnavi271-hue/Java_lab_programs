package week6;

abstract class VijayaShankar{
    abstract void helicopterShot();

    void flick(){
        System.out.println("I know flick.");
    }
}

class Dhoni extends VijayaShankar{

    @Override
    void helicopterShot() {
        System.out.println("I know HelicopterShot.");
    }
}
public class CricketExample {
    public static void main(String[] args) {

        VijayaShankar obj=new Dhoni();
        obj.helicopterShot();
        obj.flick();
    }
}
