package week2;

class Cricket{
    int overs;

    void bowling(){
        System.out.println("Bumrah is bowling");
        System.out.println("No of overs "+overs);
    }
}

public class CricketExample {
    public static void main(String[] args){
        Cricket obj = new Cricket();
        obj.overs=20;

        obj.bowling();
    }
}
