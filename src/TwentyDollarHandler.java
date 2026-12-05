/*
 Name: Gavin Schwach
 Course: CSC 285
 Group Project: BankingApp
 File Name: TwentyDollarHandler.java

 Handles the $20 bill portion of a withdrawal as part
 of the Chain of Responsibility design pattern.

 Dispenses the required number of $20 bills and passes
 any remaining amount to the next handler in the chain.
 */
public class TwentyDollarHandler extends WithdrawalHandler {

    /*
    Calculates the number of $20 bills to dispense and
    passes any remaining amount to the next handler.

    @param account the bank account making the withdrawal
    @param amount0 the amount remaining to be dispensed
    @return true if the withdrawal is successfully handled
    */
    @Override
    public boolean handle(BankAccount account, float amount0) {
        int bills = (int) amount0 /20;
        float remaining = amount0 % 20;

        if (bills > 0) {
            System.out.println("Dispensing " + bills + " $20 bills");
        }

        if (nextHandler != null && remaining > 0) {
            return nextHandler.handle(account, remaining);
        }

        return true;
    }
}