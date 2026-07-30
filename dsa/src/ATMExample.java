import java.util.Scanner;

public class ATMExample {

    int balance = 1000;
    private int account_no = 1234;
    private int password = 1111;

    public void start() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Account Number:");
        int acc = sc.nextInt();

        System.out.println("Enter Password:");
        int pass = sc.nextInt();

        if (acc == account_no && pass == password) {

            int choice;

            do {
                System.out.println("\n1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Check Balance");
                System.out.println("4. Exit");
                System.out.println("Enter your choice:");

                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.println("Enter deposit amount:");
                        int add = sc.nextInt();
                        balance += add;
                        System.out.println("Updated Balance: " + balance);
                        break;

                    case 2:
                        System.out.println("Enter withdraw amount:");
                        int withdraw = sc.nextInt();

                        if (withdraw <= balance) {
                            balance -= withdraw;
                            System.out.println("Remaining Balance: " + balance);
                        } else {
                            System.out.println("Insufficient balance");
                        }
                        break;

                    case 3:
                        System.out.println("Current Balance: " + balance);
                        break;

                    case 4:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }

            } while (choice != 4);

        } else {
            System.out.println("Invalid Account or Password");
        }

        sc.close();
    }

    public static void main(String[] args) {
        ATMExample obj = new ATMExample();
        obj.start();
    }
}