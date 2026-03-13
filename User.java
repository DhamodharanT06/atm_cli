import java.util.*;

class User{
    private String id;
    private String name;
    private int age;
    private String pass;
    private String email;
    private String phone;
    private double balance;

    public User(String id) {
        this.id = id;
        Map<String, Object> stored = Data.database.get(id);
        if (stored != null) {
            this.name = (String) stored.get("Name");
            this.email = (String) stored.get("Email");
            this.phone = (String) stored.get("Phone");
            try {
                this.age = Integer.parseInt(String.valueOf(stored.get("Age")));
            } catch (NumberFormatException e) {
                this.age = 0;
            }
            try {
                this.balance = Double.parseDouble(String.valueOf(stored.get("Balance")));
            } catch (NumberFormatException e) {
                this.balance = 0.0;
            }
        }
    }

    String getName(){ 
        return this.name;
    }

    String getId(){
        return this.id;
    }

    String createAccount(String id, String name,int age, String pass, String email , String phone , double balance){
        this.id = id;
        this.name = name;
        this.age = age;
        this.pass = pass;
        this.email = email;
        this.phone = phone;
        this.balance = balance;
        Map<String, Object> details = new HashMap<>();
        details.put("Name", name);
        details.put("Email", email);
        details.put("Phone", phone);
        details.put("Age", String.valueOf(age));
        details.put("Balance", String.valueOf(balance));
        Data.database.put(id, details);
        Data.login.put(phone , new String[]{id, pass});
        return "Account created successfully.\n";
    }
    
    boolean login(String phone , String pass){
        if(Data.login.containsKey(phone)){
            String[] cred = Data.login.get(phone);
            if(cred[1].equals(pass)){
                this.id = cred[0];
                Map<String, Object> stored = Data.database.get(this.id);
                if(stored != null){
                    this.name = (String) stored.get("Name");
                    this.email = (String) stored.get("Email");
                    this.phone = (String) stored.get("Phone");
                    this.pass = cred[1];
                    this.age = Integer.parseInt(String.valueOf(stored.get("Age")));
                    this.balance = Double.parseDouble(String.valueOf(stored.get("Balance")));
                }
                System.out.println("Login successful.");
                return true;
            }
        }
        System.out.println("Login failed. Try again.");
        return false;
    }

    String currentBalance(){
        return "Current Balance: " + this.balance + "\n";
    }

    String accountDetails(){
        Map<String, Object> details = Data.database.get(this.id);
        String info = "";
        for(int i=0 ; i<details.size() ; i++){
            info += details.keySet().toArray()[i] + ": " + details.values().toArray()[i] + "\n";
        }
        return info;
    }

    String changePassword(String oldp, String newp){
        if(oldp.equals(this.pass)){
            if(oldp.equals(newp)){
                return "New Password cannot be same as old one.\n";
            }
            this.pass = newp;
            Data.login.put(this.email, new String[]{this.id, this.pass});
            return "Password changed successfully.\n";
        }
        return "Operation failed. Try again.\n";
    }

    void withdrawal(double amount){
        if(amount < balance){
            this.balance -= amount;
            Data.database.get(id).put("Balance", this.balance);
            historyTransfers(this.id + " amount " +amount+" debited with new balance "+this.balance, this.id);
            System.out.println("Withdrawal Successfully.\n" + currentBalance() );
        } else {
            System.out.println("Insufficient balance. Withdrawal failed.");
        }
    }

    void deposit(double amount){
        this.balance += amount;
        Data.database.get(id).put("Balance", this.balance);
        historyTransfers(this.id + " amount "+amount+" credited with new balance "+this.balance , this.id);
        System.out.println("Deposit Successfully.\n" + currentBalance());
    }

    void transfer(String receiverId , String senderId , double amount){
        Map<String, Object> rec = Data.database.get(receiverId);
        Map<String, Object> snd = Data.database.get(senderId);
        if (rec == null) {
            System.out.println("No receiver account found.");
            return;
        }
        if (snd == null) {
            System.out.println("No sender account found.");
            return;
        }

        double senderBal = Double.parseDouble(String.valueOf(snd.get("Balance")));
        double receiverBal = Double.parseDouble(String.valueOf(rec.get("Balance")));

        if (senderBal < amount) {
            historyTransfers(senderId + " transaction failed to " + receiverId + " amount " + amount, senderId);
            System.out.println("Transaction failed, due to some issues.");
            return;
        }

        senderBal -= amount;
        receiverBal += amount;

        snd.put("Balance", senderBal);
        rec.put("Balance", receiverBal);

        historyTransfers("AT: "+snd.get("Name") + " amount " + amount + " debited to "+ rec.get("Name") +" with new balance " + senderBal, senderId);
        historyTransfers("AT: "+rec.get("Name") + " amount " + amount + " credited from "+ snd.get("Name") +" with new balance " + receiverBal, receiverId);

        System.out.println("Transaction successful");
        System.out.println(snd.get("Name")+"'s Current Balance: " + senderBal);
        System.out.println(rec.get("Name")+"'s Current Balance: " + receiverBal);
    }

    void displayTransactions(){
        System.out.println("\nHistory Transactions on "+this.id+": "+this.name);
        try{    
            ArrayList<String> his = Data.transfers.get(this.id);
            if(his.isEmpty()){
                System.out.println("No Transactions yet");
            } else {
                for(int i=0 ; i<his.size() ; i++){
                    System.out.println((i+1)+". "+his.get(i));
                }
            }
        } 
        catch(Exception e){
            System.out.println("No Transactions yet");
        }
    }

    void historyTransfers(String msg , String idval){
        try {
            ArrayList<String> tra = Data.transfers.get(idval);   
            tra.add(msg);
            Data.transfers.put(idval , tra);
        } catch (Exception e) {
            ArrayList<String> tra = new ArrayList<>();
            tra.add(msg);
            Data.transfers.put(idval , tra);
        }
    }
}