package week2;

class Bank{
    int amount;
    int withdraw_amount;

    void deposit(int a){
        this.amount=a;
        System.out.println("Current balance:"+a);
    }

    void checkbalance(){
        System.out.println(amount);
    }

    void withdrawal(int b){
        this.withdraw_amount=b;
    }
    void total(){
        if (amount>withdraw_amount){
            System.out.println("Amount withdrawn:"+withdraw_amount+"\n"+"balance: " + (amount - withdraw_amount));
        }
        else{
            System.out.println("Withdrawal failed due to insufficient balance");
        }
    }
}

public class BankExample {
    public static void main(String[] args){
        Bank obj = new Bank();

        obj.deposit(1000);
        obj.withdrawal(2000);
        obj.total();

    }
}
