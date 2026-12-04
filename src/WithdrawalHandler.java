/*
 Name: Elliot Dean
 Course: CSC 285
 Group Project: BankingApp
 File Name: WithdrawalHandler.java

 Defines the abstract handler for the Chain of Responsibility
 design pattern.
 */
public abstract class WithdrawalHandler {

    protected WithdrawalHandler nextHandler;

    /*
     Sets the next handler in the withdrawal chain.

     @param nextHandler the next handler to process a request
     */
    public void setNextHandler(WithdrawalHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    /*
     Processes a withdrawal request or passes it to the
     next handler in the chain.

     @param account the bank account involved
     @param amount the requested withdrawal amount
     @return true if the withdrawal was handled successfully,
       otherwise false
     */
    public abstract boolean handle(BankAccount account, float amount);

}