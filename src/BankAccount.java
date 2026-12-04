/*
 Name: Elliot Dean
 Course: CSC 285
 Group Project: BankingApp
 File Name: BankAccount.java

 Represents a bank account and implements the subject
 portion of the Observer design pattern.

 Maintains a list of account observers and notifies them
 whenever a deposit or withdrawal occurs.
 */


import java.util.ArrayList;

public class BankAccount {

    public String username;
    public String password;
    public float balance;

    private ArrayList<AccountObserver> observers = new ArrayList<>();

    /*
     Creates a new bank account with an initial balance of $1000.

     @param username the account username
     @param password the account password
     */
    public BankAccount(String username, String password) {
        this.username = username;
        this.password = password;
        this.balance = 1000;
    }

    /*
     Adds an observer to the account.

     @param observer the observer to add
     */
    public void addObserver(AccountObserver observer) {
        observers.add(observer);
    }

    /*
     Removes an observer from the account.

     @param observer the observer to remove
     */
    public void removeObserver(AccountObserver observer) {
        observers.remove(observer);
    }

    /*
     Notifies all registered observers about a transaction.

     Uses a copy of the observer list to avoid problems if
     the original list changes during notification.

     @param type the type of transaction
     @param amount the transaction amount
     */
    private void notifyObservers(TransactionType type, float amount) {

        for (AccountObserver observer : new ArrayList<>(observers)) {
            observer.onTransaction(this, type, amount, balance);
        }
    }

    /*
     Deposits money into the account and notifies observers.

     @param amount the amount being deposited
     */
    public void deposit(float amount) {
        balance += amount;
        notifyObservers(TransactionType.DEPOSIT, amount);
    }

    /*
     Withdraws money from the account and notifies observers.

     @param amount the amount being withdrawn
     */
    public void withdraw(float amount) {
        balance -= amount;
        notifyObservers(TransactionType.WITHDRAW, amount);
    }

}