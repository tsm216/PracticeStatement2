import java.util.*;

class Transaction {
    String accountId;
    double amount;
    String timestamp;

    public Transaction(String accountId, double amount, String timestamp) {
        this.accountId = accountId;
        this.amount = amount;
        this.timestamp = timestamp;
    }

    public String toString() {
        return accountId + ":" + amount + "@" + timestamp;
    }
}

public class AccountIDLookup {

    public static int linearFirstOccurrence(List<Transaction> logs, String target) {
        for (int i = 0; i < logs.size(); i++) {
            if (target.equals(logs.get(i).accountId)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        List<Transaction> logs = new ArrayList<>();

        logs.add(new Transaction("accA", 100, "10:00"));
        logs.add(new Transaction("accB", 200, "11:00"));

        System.out.println(linearFirstOccurrence(logs, "accB"));
    }
}