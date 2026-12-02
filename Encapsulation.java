/*
--> Encapsulation in Java is an Object-Oriented Programming (OOP) concept that wraps data (variables)
and the code that acts on that data (methods) together into a single unit, known as a class

--> Encapsulation is about implementation-level protection—hiding how data is stored and validated using access modifiers (private, public).

*/


class BankAccount {
    private double balance;

    public double getBalance(){
        return balance;
    }
    //deposit
    //method 1
    public void deposit(double amount){
        if(amount > 0){
            balance = balance + amount;
        } else  {
            System.out.println("Deposit amount must be positive.");
        }
    }
     //  withdraw
        public void withdraw(double amount){
        if(amount <= 0){
            System.out.println("Withdrawal amount must be positive.");
        } else if(amount > balance){
            System.out.println("Insufficient balance! Cannot withdraw " + amount);
        }
        else {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        }
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.deposit(1000);
        account.deposit(1000);
        account.withdraw(50);
        System.out.println("Current Balance: " + account.getBalance());
    }
}
