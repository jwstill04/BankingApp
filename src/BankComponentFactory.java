/*
 Name: Gavin Schwach
 Course: CSC 285
 Group Project: BankingApp
 File Name: BankComponentFactory.java

 Represents the abstract factory for creating bank components
 as part of the Factory design pattern and defines the method
 that factories must implement to create a bank account
 */
public abstract class BankComponentFactory {

    /*
    Creates a bank account using username and password.

    @param username the account username
    @param password the account password
    @return the created BankAccount
    */
    public abstract BankAccount createAccount(String username, String password);
}
