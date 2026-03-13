import java.util.*;

public class Data {
    static Map<String, Map<String, Object>> database = new HashMap<>(); // contains all data about the users
    static Map<String, String[]> login = new HashMap<>(); // has login details like email and id 
    static Map<String, ArrayList<String>>transfers = new HashMap<>(); // has transfer details like sender id and receiver id
    static {
        new User("1").createAccount(1+"", "dhamo", 20, "1234", "dhamo@gmail.com", "1234567890", 1000.0);
        new User("2").createAccount(2+"", "dharan", 25, "1234", "dharan@gmail.com", "9876543210", 1500.0);
    }
    static ArrayList<String> admin = new ArrayList<>(Arrays.asList("admin", "admin123"));
}
