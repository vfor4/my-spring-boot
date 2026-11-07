package io.github.vfor4.myspringboot.concurrent_problem;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/account")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/deposit")
    public String deposit() {
        accountService.deposit(50);
        return "Deposit completed";
    }

    @PostMapping("/withdraw")
    public String withdraw() {
        accountService.withdraw(30);
        return "Withdraw completed";
    }

    @GetMapping("/balance")
    public int balance() {
        return accountService.getBalance();
    }
}