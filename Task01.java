package LabTask04;

public class BankAccount {
    String accountNumber;
    String holderName;
    double initialBalance;

    BankAccount(String number, String name, double balance){
        this.accountNumber = number;
        this.holderName = name;
        this.initialBalance = balance;
    }

    void displayDetails(){
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder's name: " + holderName);
        System.out.println("Initial Balance: " + initialBalance);
    }

    public static void main(String[] args){
        BankAccount account1 = new BankAccount("123456789", "Eisha Nadeem", 20000);
        account1.displayDetails();
        BankAccount account2 = new BankAccount("123456789", "Eisha Nadeem", 0);
        account2.displayDetails();
    }
}
