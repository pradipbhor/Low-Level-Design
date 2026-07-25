/*
we need to create a bank account class which can have the 
deposit withdraw and balance checking

accountNumber
owerName 
balance
 */

class BankAccount {
    private String accountNumber;
    private String owerName;
    private double balance;
    public BankAccount(String accountNumber,String owerName){
        this.accountNumber=accountNumber;
        this.owerName=owerName;
        this.balance=0.0;
    }
    public void deposit(double amount){
        if(amount<=0) return;
        this.balance+=amount;
    } 
    public boolean withdraw(int amount){
        if(amount<=0) return false;
        if(this.balance>=amount){
            this.balance-=amount;
            return true;
        }
        return false;
    }
    public double getBalance(){
        return balance;
    }
    public void display(){
        System.out.println("Owner Name:"+owerName+ "/n Account Number: "+accountNumber+"/n balance: "+balance);
    }
}
