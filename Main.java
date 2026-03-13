import java.util.*;

class Main {
    static boolean validateAmount(double amou) {
        int amount = (int)amou;
        int[] den = { 500, 200, 100 };
        int i = 0;
        while (amount > 0 && i < den.length) {
            if (den[i] <= amount) {
                amount -= den[i];
            } else {
                i++;
            }
        }
        return amount == 0;
    }

    static boolean validatePhone(String phone){
        return phone.trim().length() == 10 && phone.matches("\\d+") && phone.charAt(0) != '0';
    }

    static boolean validateEmail(String email){
        return email.contains("@") && email.contains(".") && email.equals(email.toLowerCase());
    }

    static boolean validateAge(int age){
        return age>=12 && age<=100;
    }

    static boolean validatePassword(String pass){
        return pass.trim().length() == 4 && pass.matches("\\d+");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        User curr = null;
        int operation;

        while(true)
        {
            System.out.println("\nWelcome to the ATM Machine!");
            System.out.println("Please select your role to continue:");
            System.out.println("1. User");
            System.out.println("2. Admin");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int role = sc.nextInt();
            if(role == 3){
                System.out.println("Exiting the ATM. Thank you for using our services!");
                break;
            }
            if(role == 2){
                Admin.main(args);
                break;
            }

            while (true) {
                System.out.println("\nATM Machine Operations:");
                System.out.println("1. Create Account");
                System.out.println("2. Login");
                System.out.println("3. Account Details");
                System.out.println("4. Change Password");
                System.out.println("5. Check Balance");
                System.out.println("6. Deposit");
                System.out.println("7. Withdraw");
                System.out.println("8. Account Transfer");
                System.out.println("9. Transaction History");
                System.out.println("10. Exit");

                operation = sc.nextInt();
                if (operation >= 10) {
                    // System.out.println(Data.database.toString());
                    // System.out.println(Data.login.toString());
                    // System.out.println(Data.transfers.toString());
                    System.out.println("\nExiting the ATM. Thank you for using our services!");
                    break;
                }
                switch (operation) {
                    case 1 -> {
                        System.out.println("Create Account");
                        System.out.print("Enter your name: ");
                        String name = sc.next();
                        System.out.print("Enter your age: ");
                        int age = sc.nextInt();
                        while(!validateAge(age)) {
                            System.out.println("Invalid age. Please enter an age between 12 and 100.");
                            System.out.print("Enter your age: ");                        
                            age = sc.nextInt();
                        }
                        System.out.print("Enter your password: ");
                        String pass = sc.next();
                        while(!validatePassword(pass)){
                            System.out.println("Invalid password. Please enter a 4-digit PIN.");
                            System.out.print("Enter your password: ");
                            pass = sc.next();
                        }
                        System.out.print("Enter your email: ");
                        String email = sc.next();
                        while(!validateEmail(email)){
                            System.out.println("Invalid email. Please enter a valid email address.");
                            System.out.print("Enter your email: ");
                            email = sc.next();
                        }
                        System.out.print("Enter your phone number: ");
                        String phone = sc.next();
                        while(!validatePhone(phone)){
                            System.out.println("Invalid phone number. Please enter a 10-digit phone number.");
                            System.out.print("Enter your phone number: ");
                            phone = sc.next();
                        }
                        System.out.print("Enter your initial balance: ");
                        int balance = sc.nextInt();
                        while(!validateAmount(balance)){
                            System.out.println("Invalid amount. Please enter an amount in multiples of 100, 200, or 500.");
                            System.out.print("Enter your initial balance: ");
                            balance = sc.nextInt();
                        }
                        System.out.println();
                        String id = (Data.database.size() + 1) + "";
                        User newUser = new User(id);
                        System.out.println(newUser.createAccount(id, name, age, pass, email, phone, balance));
                    }
                    case 2 -> {
                        for (int i = 0; i < 3; i++) {
                            System.out.println();
                            if (i > 0) {
                                System.out.println("Attempt " + (i + 1) + " of 3");
                            }
                            System.out.println("Login to view account details");
                            System.out.print("Enter your phone number: ");
                            String lphone = sc.next();
                            while(!validatePhone(lphone)){
                                System.out.println("Invalid phone number. Please enter a 10-digit phone number.");
                                System.out.print("Enter your phone number: ");
                                lphone = sc.next();
                            }
                            System.out.print("Enter your password: ");
                            String lpass = sc.next();
                            while(!validatePassword(lpass)){
                                System.out.println("Invalid password. Please enter a 4-digit PIN.");
                                System.out.print("Enter your password: ");
                                lpass = sc.next();
                            }
                            User temp = new User("");
                            boolean isloggedin = temp.login(lphone, lpass);
                            if (isloggedin) {
                                curr = temp;
                                break;
                            }
                        }
                    }
                    case 3 -> {
                        System.out.println();
                        System.out.println("Account Details");
                        if (curr != null) {
                            System.out.print(curr.accountDetails());
                        } else {
                            System.out.println("No user logged in. Please login first.");
                        }
                    }
                    case 4 -> {
                        System.out.println("\nChange Password");
                        if (curr != null) {
                            System.out.print("Enter your current password:");
                            String oldp = sc.next();
                            while(!validatePassword(oldp)){
                                System.out.println("Invalid password. Please enter a 4-digit PIN.");
                                System.out.print("Enter your current password:");
                                oldp = sc.next();
                            }
                            System.out.print("Enter your new password: ");
                            String newp = sc.next();
                            while(!validatePassword(newp)){
                                System.out.println("Invalid password. Please enter a 4-digit PIN.");
                                System.out.print("Enter your new password: ");
                                newp = sc.next();
                            }
                            System.out.print(curr.changePassword(oldp, newp));
                        }
                    }
                    case 5 -> {
                        System.out.println("\nCheck Balance");
                        if (curr != null) {
                            System.out.println("User: " + curr.getName());
                            System.out.println(curr.currentBalance());
                        } else {
                            System.out.println("No user logged in. Please login first.");
                        }
                    }
                    case 6 -> {
                        System.out.println("\nDeposit");
                        if(curr != null){
                            System.out.print("Enter the amount to deposit: ");
                            int amou = sc.nextInt();
                            while(!validateAmount(amou)){
                                System.out.println("Invalid amount. Please enter an amount in multiples of 100, 200, or 500.");
                                System.out.print("Enter the amount to deposit: ");
                                amou = sc.nextInt();
                            }
                            curr.deposit(amou);
                        }
                        else {
                            System.out.println("No user logged in. Please login first.");
                        }
                    }
                    case 7 -> {
                        System.out.println("\nWithdrawal");
                        if(curr != null){
                            System.out.print("Enter the amount to withdraw: ");
                            int amo = sc.nextInt();
                            while(!validateAmount(amo)){
                                System.out.println("Invalid amount. Please enter an amount in multiples of 100, 200, or 500.");
                                System.out.print("Enter the amount to withdraw: ");
                                amo = sc.nextInt();
                            }
                            curr.withdrawal(amo);
                        }
                        else {
                            System.out.println("No user logged in. Please login first.");
                        }
                    }
                    case 8 -> {
                        System.out.println("\nAccount Transfer");
                        if(curr != null){
                            System.out.print("Enter the account's phone number to transfer: " );
                            String recp = sc.next();
                            if(Data.login.get(recp) == null){
                                System.out.println("No user found with this phone number. Please try again.");
                                break;
                            }
                            System.out.print("Enter the amount to transfer: ");
                            int amou = sc.nextInt();
                            while(!validateAmount(amou)){
                                System.out.println("Invalid amount. Please enter an amount in multiples of 100, 200, or 500.");
                                System.out.print("Enter the amount to transfer: ");
                                amou = sc.nextInt();
                            }
                            curr.transfer(Data.login.get(recp)[0],curr.getId(),amou);
                        } else {
                            System.out.println("No user logged in. Please login first.");
                        }           
                    }
                    case 9 -> {
                        if(curr != null){
                            curr.displayTransactions();
                        } else {
                            System.out.println("No user logged in. Please login first.");
                        }
                    }
                }
            }
        }
    }
}