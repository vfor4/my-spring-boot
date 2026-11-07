package io.github.vfor4.myspringboot.concurrent_problem;

import org.springframework.stereotype.Service;

@Service
public class AccountService {

    private int balance = 100;

    public void deposit(int amount) {
        int currentBalance = balance; // Read

        sleep(1000); // Simulate processing time

        balance = currentBalance + amount; // Write
    }

    public void withdraw(int amount) {
        int currentBalance = balance; // Read

        sleep(1000); // Simulate processing time

        balance = currentBalance - amount; // Write
    }

    public int getBalance() {
        return balance;
    }

    private void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}