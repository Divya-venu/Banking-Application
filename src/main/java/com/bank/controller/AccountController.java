package com.bank.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.entity.Account;
import com.bank.service.IAccountService;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private IAccountService service;

    @PostMapping
    public Account create(@RequestBody Account acc) {
        return service.createAccount(acc);
    }

    @GetMapping("/balance/{accNo}")
    public double balance(@PathVariable long accNo) {
        return service.checkBalance(accNo);
    }

    @PutMapping("/deposit/{accNo}/{amt}")
    public Account deposit(@PathVariable long accNo, @PathVariable double amt) {
        return service.deposit(accNo, amt);
    }

    @PutMapping("/withdraw/{accNo}/{amt}")
    public Account withdraw(@PathVariable long accNo, @PathVariable double amt) {
        return service.withdraw(accNo, amt);
    }

    @PutMapping("/transfer/{fromAcc}/{toAcc}/{amt}")
    public String transfer(@PathVariable long fromAcc,
                           @PathVariable long toAcc,
                           @PathVariable double amt) {

        boolean status = service.transfer(fromAcc, toAcc, amt);
        return status ? "Transfer Successful" : "Transfer Failed";
    }
}

