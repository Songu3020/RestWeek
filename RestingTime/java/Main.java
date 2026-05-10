//import java.math.BigDecimal;
//import java.util.Scanner;
//import FinanceBank.Bank;
//
//public class Main {
//    public static void main(String[] args) {
//        Bank bank = new Bank();
//        Scanner input = new Scanner(System.in);
//
//        while (true) {
//            System.out.println("=== BANK MENU ===");
//            System.out.println("1. Deposit");
//            System.out.println("2. Withdraw");
//            System.out.println("3. Transfer");
//            System.out.println("4. Check Balance");
//            System.out.println("5. Register Customer");
//            System.out.println("6. Remove Account");
//            System.out.println("7. Find Account");
//            System.out.print("Choose an option: ");
//
//            int option = input.nextInt();
//            input.nextLine();
//
//            switch (option) {
//
//                case 1: {
//                    System.out.print("Enter account number: ");
//                    String accNum = input.nextLine();
//                    System.out.print("Enter your name: ");
//                    String name = input.nextLine();
//                    System.out.print("Enter amount: ");
//                    BigDecimal amount = new BigDecimal(input.nextLine());
//                    bank.deposit(accNum, amount, name);
//                    System.out.println("Deposit successful");
//                    break;
//                }
//
//                case 2: {
//                    System.out.print("Enter account number: ");
//                    String accNum2 = input.nextLine();
//                    System.out.print("Enter amount: ");
//                    BigDecimal withdrawAmount = new BigDecimal(input.nextLine());
//                    bank.withdraw(accNum2, withdrawAmount);
//                    System.out.println("Withdraw successful");
//                    break;
//                }
//
//                case 3: {
//                    System.out.print("Enter sender account number: ");
//                    String senderAcc = input.nextLine();
//                    System.out.print("Enter receiver account number: ");
//                    String recAcc = input.nextLine();
//                    System.out.print("Enter amount: ");
//                    BigDecimal transferAmount = new BigDecimal(input.nextLine());
//                    System.out.print("Enter PIN: ");
//                    String pin = input.nextLine();
//                    bank.transfer(senderAcc, recAcc, transferAmount, pin);
//                    System.out.println("Transfer successful");
//                    break;
//                }
//
//                case 4: {
//                    System.out.print("Enter account number: ");
//                    String accNum4 = input.nextLine();
//                    bank.checkBalance(accNum4);
//                    System.out.println("Check balance successful");
//                    break;
//                }
//
//                case 5: {
//                    System.out.print("Enter customer name: ");
//                    String custName = input.nextLine();
//                    System.out.print("Enter initial deposit: ");
//                    BigDecimal initialDeposit = new BigDecimal(input.nextLine());
//                    bank.registerCustomer(custName, initialDeposit);
//                    System.out.println("Customer registered successfully");
//                    break;
//                }
//
//                case 6: {
//                    System.out.print("Enter account number to remove: ");
//                    String accNum6 = input.nextLine();
//                    bank.removeAccount(accNum6);
//                    System.out.println("Account removed successfully");
//                    break;
//                }
//
//                case 7: {
//                    System.out.print("Enter account number to find: ");
//                    String accNum7 = input.nextLine();
//                    bank.findAccount(accNum7);
//                    System.out.println("Account found successfully");
//                    break;
//                }
//
//                default:
//                    System.out.println("Invalid option. Please choose 1–7.");
//            }
//        }
//    }
//}
