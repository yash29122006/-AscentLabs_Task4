import java.util.*;

class Expense {

    String payer, purpose;
    double amount;

    Expense(String p, double a, String d) {
        payer = p;
        amount = a;
        purpose = d;
    }
}

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> people = new ArrayList<>();
        List<Expense> expenses = new ArrayList<>();
        Map<String, Double> paid = new LinkedHashMap<>();
        System.out.print("Member names (comma separated): ");
        for (String n : sc.nextLine().split(",")) {
            n = n.trim();
            if (!n.isEmpty() && !paid.containsKey(n)) {
                people.add(n);
                paid.put(n, 0.0);
            }
        }
        if (people.isEmpty()) {
            System.out.println("No members.");
            return;
        }
        System.out.print("Number of expenses: ");
        int count = Integer.parseInt(sc.nextLine());
        System.out.println();

        for (int i = 0; i < count; i++) {
            System.out.print("Payer: ");
            String payer = sc.nextLine().trim();
            if (!paid.containsKey(payer)) {
                System.out.println("Unknown member; skipped.");
                System.out.println();
                continue;
            }
            System.out.print("Amount: ");
            double amount = Double.parseDouble(sc.nextLine());
            if (amount <= 0) {
                System.out.println("Amount must be positive; skipped.");
                System.out.println();
                continue;
            }
            System.out.print("Purpose: ");
            String purpose = sc.nextLine();
            System.out.println();
            expenses.add(new Expense(payer, amount, purpose));
            paid.put(payer, paid.get(payer) + amount);
        }
        double total = expenses.stream().mapToDouble(e -> e.amount).sum(), share = total / people.size();
        System.out.printf("Total: Rs. %.2f | Per person: Rs. %.2f%n", total, share);
        Map<String, Double> net = new LinkedHashMap<>();
        for (String p : people) {
            net.put(p, paid.get(p) - share);
        }
        List<String> debtors = new ArrayList<>(), creditors = new ArrayList<>();
        for (String p : people) {
            if (net.get(p) < -0.005) {
                debtors.add(p);
            
            }if (net.get(p) > 0.005) {
                creditors.add(p);
        
            }}
        int i = 0, j = 0;
        while (i < debtors.size() && j < creditors.size()) {
            String d = debtors.get(i), c = creditors.get(j);
            double x = Math.min(-net.get(d), net.get(c));
            System.out.printf("%s pays %s Rs. %.2f%n", d, c, x);
            net.put(d, net.get(d) + x);
            net.put(c, net.get(c) - x);
            if (Math.abs(net.get(d)) < 0.005) {
                i++;
            
            }if (Math.abs(net.get(c)) < 0.005) {
                j++;
            }
        }
        System.out.println("Expense entries: " + expenses.size());
    }
}
