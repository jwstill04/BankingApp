import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = null;

        CommandController controller = new CommandController();

        while (true) {
            System.out.println("What would you like to do?\n" +
                    "Type W for withdraw, D for deposit, or A to make an account:");
            String action = sc.nextLine().toUpperCase();

            switch (action) {
                case "W":
                    if (account == null) {
                        System.out.println("You must create an account first!");
                        break;
                    }
                    if (account.balance <= 0) {
                        System.out.println("You don't have enough balance to withdraw!");
                        break;
                    }

                    System.out.println("Your current balance is " + account.balance
                            + "\nHow much would you like to withdraw?");
                    float WithdrawAmount = sc.nextFloat();
                    sc.nextLine();

                    Command withdrawCommand = new WithdrawCommand(account, WithdrawAmount);
                    controller.setCommand(withdrawCommand);
                    controller.executeCommand();

                    /*
                    Creates the cash handlers and connects them to form
                    the Chain of Responsibility for dispensing withdrawals.

                    Each handler processes its bill denomination and passes
                    the remaining amount to the next handler in the chain.

                    */

                    HundredDollarHandler hundred = new HundredDollarHandler();
                    TwentyDollarHandler twenty = new TwentyDollarHandler();
                    TenDollarHandler ten = new TenDollarHandler();
                    FiveDollarHandler five = new FiveDollarHandler();
                    OneDollarHandler one = new OneDollarHandler();

                    hundred.setNextHandler(twenty);
                    twenty.setNextHandler(ten);
                    ten.setNextHandler(five);
                    five.setNextHandler(one);

                    hundred.handle(account, WithdrawAmount);

                    System.out.println("Your new balance is " + account.balance);

                    break;
                case "D":
                    if (account == null) {
                        System.out.println("You must create an account first!");
                        break;
                    }
                    // check account total and fire deposit command     *****************

                    System.out.println("Your current balance is " + account.balance
                            + "\nHow much would you like to deposit?");

                    float DepositAmount = sc.nextFloat();
                    sc.nextLine();

                    Command despositCommand = new DepositCommand(account, DepositAmount);
                    controller.setCommand(despositCommand);
                    controller.executeCommand();

                    System.out.println("Your new balance is " + account.balance);

                    break;
                case "A":
                    ObservedBankAccountFactory accountFactory = new ObservedBankAccountFactory();

                    System.out.println("Please enter a username:");
                    String username = sc.nextLine();

                    System.out.println("Please enter a password:");
                    String password = sc.nextLine();

                    account = accountFactory.createAccount(username, password);

                    System.out.println("Account created successfully!");
                    break;
                default:
                    System.out.println("Invalid input!");
                    break;
            }
        }
    }
}