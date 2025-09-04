package machineCoding;

import java.util.*;

class SplitwiseApp {

    static class User {
        String name;

        public User(String name) {
            this.name = name;
        }
    }

    static class ExpenseManager {
        Map<String, Map<String, Double>> balanceSheet;

        public ExpenseManager() {
            this.balanceSheet = new HashMap<>();
        }

        public void addUser(String user) {
            balanceSheet.put(user, new HashMap<>());
        }

        public void addExpense(String paidBy, List<String> users, double amount) {
            double splitAmount = amount / users.size();

            for (String user : users) {
                if (user.equals(paidBy)) continue;

                balanceSheet.get(user).put(paidBy,
                        balanceSheet.get(user).getOrDefault(paidBy, 0.0) + splitAmount);

                balanceSheet.get(paidBy).put(user,
                        balanceSheet.get(paidBy).getOrDefault(user, 0.0) - splitAmount);
            }
        }

        public void showBalances() {
            for (String user : balanceSheet.keySet()) {
                for (Map.Entry<String, Double> entry : balanceSheet.get(user).entrySet()) {
                    if (entry.getValue() > 0) {
                        System.out.println(user + " owes " + entry.getKey() + ": " + String.format("%.2f", entry.getValue()));
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExpenseManager manager = new ExpenseManager();

        manager.addUser("Alice");
        manager.addUser("Bob");
        manager.addUser("Charlie");

        manager.addExpense("Alice", Arrays.asList("Alice", "Bob", "Charlie"), 500);
        manager.addExpense("Bob", Arrays.asList("Bob", "Charlie"), 400);

        System.out.println("Balances:");
        manager.showBalances();
    }
}
