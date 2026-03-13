import java.util.* ;

class Admin{
    public static void main(String[] args) {
        System.out.println("Admin Panel");
        System.out.println("Please login to continue.");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter admin pass: ");
        String adminpass = sc.next();
        if(Data.admin.contains(adminpass)){
            System.out.println("Login successful.");
        }
        else {
            System.out.println("Invalid password. Exiting.");
            sc.close();
            return;
        }

        int choice = 0;
        do {
            System.out.println("Welcome, admin!");
            System.out.println("1. View all users");
            System.out.println("2. Delete a user");
            System.out.println("3. Deposit amount to user account");
            System.out.println("4. Exit");
            choice = sc.nextInt();
            switch (choice) {
                case 1 -> Data.database.forEach((id, user) -> {
                        System.out.println("ID: " + id + ", Phone: " + user.get("Phone") + ", Balance: " + user.get("Balance"));
                    });
                case 2 -> {
                    System.out.print("Enter the ID of the user to delete: ");
                    String idToDel = sc.next();
                    if (Data.database.containsKey(idToDel)) {
                        Data.database.remove(idToDel);
                        System.out.println("User with ID " + idToDel + " has been deleted.");
                    } else {
                        System.out.println("User with ID " + idToDel + " not found.");
                    }
                }
                case 3 -> {
                    System.out.print("Enter the phone number of the user to deposit to: ");
                    String phone = sc.next();
                    if (Data.login.containsKey(phone)) {
                        System.out.print("Enter the amount to deposit: ");
                        double amount = sc.nextDouble();
                        while(!Main.validateAmount(amount)){
                            System.out.println("Invalid amount. Please enter an amount in multiples of 100, 200, or 500.");
                            System.out.print("Enter the amount to deposit: ");
                            amount = sc.nextDouble();
                        }
                        String userId = Data.login.get(phone)[0];
                        if (!Data.database.containsKey(userId)) {
                            System.out.println("User record not found.");
                            break;
                        }
                        User temp = new User(userId);
                        temp.deposit(amount);
                        temp.historyTransfers("The Admin added the amount of "+amount+" to user ",Data.database.get(userId).get("Name").toString());
                        System.out.println("Amount deposited successfully.");
                    } else {
                        System.out.println("User with phone number " + phone + " not found.");
                    }
                }
                case 4 -> {
                    System.out.println("Exiting admin panel.");
                    Main.main(args);
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        } while(choice < 4);
        sc.close();
    }
}