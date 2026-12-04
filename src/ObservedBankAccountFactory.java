/*
 Name: Elliot Dean
 Course: CSC 285
 Group Project: BankingApp
 File Name: ObservedBankAccountFactory.java

 Extends the BankAccountFactory to automatically add a
 ConsoleAlertObserver to every newly created bank account.

 This allows account transactions to generate console
 notifications.
*/


public class ObservedBankAccountFactory extends BankAccountFactory {

    /*
     Creates a bank account and registers a console alert observer.

     @param username the account username
     @param password the account password
     @return the newly created bank account with an observer
     */


    @Override
    public BankAccount createAccount(String username, String password) {

        BankAccount account = super.createAccount(username, password);

        account.addObserver(new ConsoleAlertObserver());

        return account;
    }

}