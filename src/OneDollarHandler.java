/*
 Name: Gavin Schwach
 Course: CSC 285
 Group Project: BankingApp
 File Name: OneDollarHandler.java

 Handles the $1 bill portion of a withdrawal as part
 of the Chain of Responsibility design pattern.

 Dispenses the required number of $1 bills that are left after
 the other handlers have handled their bills
 */
public class OneDollarHandler extends WithdrawalHandler {

    /*
    Calculates the number of $1 bills to dispense

    @param account the bank account making the withdrawal
    @param amount0 the amount remaining to be dispensed
    @return true if the withdrawal is successfully handled
    */
    @Override
    public boolean handle(BankAccount account, float amount0) {
        int bills = (int) amount0;


        if (bills > 0) {
            System.out.println("Dispensing " + bills + " $1 bills");
        }

        return true;
    }
}

