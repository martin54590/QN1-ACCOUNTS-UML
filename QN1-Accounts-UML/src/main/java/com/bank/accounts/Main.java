package com.bank.accounts;

public class Main {
    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount("SAV-001", 5000, 5.0);
        CurrentAccount current = new CurrentAccount("CUR-001", 2000, 1000);

        Customer customer = new Customer("Alice");
        customer.addAccount(savings);
        customer.addAccount(current);

        System.out.println("=== Initial Statements ===");
        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());
        System.out.println("Total Worth: UGX " + String.format("%.2f", customer.totalWorth()));

        System.out.println("\n=== Testing SavingsAccount ===");
        System.out.println("Withdraw 3000: " + savings.withdraw(3000));
        System.out.println(savings.generateStatement());
        System.out.println("Withdraw 3000 (should fail): " + savings.withdraw(3000));
        System.out.println(savings.generateStatement());
        savings.addInterest();
        System.out.println("After 5% interest: " + savings.generateStatement());

        System.out.println("\n=== Testing CurrentAccount ===");
        System.out.println("Withdraw 2500: " + current.withdraw(2500));
        System.out.println(current.generateStatement());
        System.out.println("Withdraw 500: " + current.withdraw(500));
        System.out.println(current.generateStatement());
        System.out.println("Withdraw 100 (beyond overdraft): " + current.withdraw(100));

        System.out.println("\n=== Final Total Worth ===");
        System.out.println("Total Worth: UGX " + String.format("%.2f", customer.totalWorth()));
    }
}
