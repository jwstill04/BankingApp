/*
 Name: Elliot Dean
 Course: CSC 285
 Group Project: BankingApp
 File Name: ConsoleAlertObserver.java

 Implements the AccountObserver abstraction created by
 another group member.

 Displays a console notification whenever an account
 transaction occurs.
 */
public class ConsoleAlertObserver extends AccountObserver {

    /*
     Displays an alert containing the transaction type,
     account username, transaction amount, and new balance.

     @param account the account involved in the transaction
     @param type the type of transaction
     @param amount the transaction amount
     @param newBalance the account balance after the transaction
     */
    @Override
    public void onTransaction(BankAccount account, TransactionType type, float amount, float newBalance) {

        System.out.printf("Alert - %s on account %s: $%.2f (new balance: $%.2f)%n",
                type, account.username, amount, newBalance);
    }

}