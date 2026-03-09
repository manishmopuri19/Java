package Encapsulation;
 import java.util.*;
 class Banking {

    private String name;
    private int acc_num;
    private int balance=0;
    private int user_balance;

    Banking(String name, int acc_num,int user_balance){
        this.name=name;
        this.acc_num=acc_num;
        this.user_balance=user_balance;

        if(balance<user_balance){
            balance=user_balance;
        }

    }
   public int getBalance() {
        return balance;
    } 
    public void setname(String name) {
        this.name = name;
        System.out.println("Updated the name is "+name);
    }
    void deposit(int amount){
        balance+=amount;
        System.out.println("The amount is credited and available balance is "+balance);
        
    }
    void withdraw(int amount){
        if(amount>balance){
            System.out.println("Insuffient balance");
        }
        else{
            balance-=amount;
            System.out.println("The amount is debited and available balance is "+balance);
        }
    }
    void displaybalance(){
        System.out.println("The amount "+balance);

    }
}

public class Manish_Banking{
        public static void main(String[] args) {
            Banking acc=new Banking("manish", 123405, 30000);
            Scanner sc= new Scanner(System.in);
            System.out.println("Hello Manish ");
            System.out.println("The Amount you have in your Account "+acc.getBalance());
        
            System.out.println("1- deposite     2-withdraw     3- check balance     4-change Name");
            int act=sc.nextInt();
            switch (act) {
                case 1:
                    System.out.println("enter the amount ");
                    int d_amount=sc.nextInt();
                    acc.deposit(d_amount);
                    break;

                case 2:
                System.out.println("enter the amount ");
                int w_amount=sc.nextInt();
                acc.withdraw(w_amount);
                break;

                case 3:
                acc.displaybalance();
                break;

                case 4:
                System.out.println("enter the new name");
                sc.nextLine();
                String name=sc.nextLine();
                acc.setname(name);
                break;
                
            }
        sc.close();
    }
}


