package com.iot.exception_optional.bai2;

import com.iot.exception_optional.bai2.exception.InsufficientBalanceException;
import com.iot.exception_optional.bai2.exception.InvalidAmountException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Main {
    private List<BankAccount> bankAccounts = new ArrayList<>();
    private void validateBankAccount (BankAccount bankAccount){
        if (bankAccount == null) {
            throw new IllegalArgumentException("BankAccount cannot be null");
        }
        if (bankAccount.getId() == null) {
            throw new IllegalArgumentException("Account id cannot be null");
        }
        if (bankAccount.getBalance() == null || bankAccount.getBalance().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Initial balance cannot be null or negative");
        }

    }

    private void validateAmount(BigDecimal amount){
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Amount must be greater than 0");
        }
    }
    public void createAccount(BankAccount bankAccount) {
        validateBankAccount(bankAccount);
        boolean isDuplicateId = bankAccounts.stream()
                .anyMatch(acc -> bankAccount.getId().equals(acc.getId()));

        if(isDuplicateId){
            throw new IllegalArgumentException("Account id already exists:" + bankAccount.getId());
        }

        bankAccounts.add(bankAccount);
        System.out.println("Created account: " + bankAccount);
    }

    public void deposit(Long accountId, BigDecimal amount) {
        if (accountId == null) {
            throw new IllegalArgumentException("Account id cannot be null");
        }
        validateAmount(amount);

        BankAccount targetAccount = bankAccounts.stream()
                .filter(acc -> accountId.equals(acc.getId()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Account not found with id: " + accountId));
        BigDecimal updateBalance = targetAccount.getBalance().add(amount);
        targetAccount.setBalance(updateBalance);
        System.out.println("Deposited " + amount + " to account " + accountId + ". New balance: " + targetAccount.getBalance());
    }

    public void withdraw(Long accountId, BigDecimal amount){
        if (accountId == null) {
            throw new IllegalArgumentException("Account id cannot be null");
        }
        validateAmount(amount);

        BankAccount targetAccount = bankAccounts.stream()
                .filter(acc -> accountId.equals(acc.getId()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Account not found with id: " + accountId));

        if (targetAccount.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException("Không cho phép rút tiền vượt số dư");
        }
        BigDecimal updateBalance = targetAccount.getBalance().subtract(amount);
        targetAccount.setBalance(updateBalance);
        System.out.println("Withdrawed " + amount + " to account " + accountId + ". New balance: " + targetAccount.getBalance());
    }
    private static void runTest(String testName, Runnable action) {
        System.out.println("--- " + testName + " ---");
        try {
            action.run();
        } catch (Exception ex) {
            System.out.println("Caught [" + ex.getClass().getSimpleName() + "]: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        Main app = new Main();

        runTest("TC1: Tao tai khoan hop le", () ->
                app.createAccount(new BankAccount(1L, new BigDecimal("1000000")))
        );

        runTest("TC2: Tao tai khoan trung ID", () ->
                app.createAccount(new BankAccount(1L, new BigDecimal("500000")))
        );

        runTest("TC3: Nap tien hop le (1,000,000 -> balance 2,000,000)", () ->
                app.deposit(1L, new BigDecimal("1000000"))
        );

        runTest("TC4: Nap so tien am (-100)", () ->
                app.deposit(1L, new BigDecimal("-100"))
        );

        runTest("TC5: Nap so tien bang 0", () ->
                app.deposit(1L, BigDecimal.ZERO)
        );

        runTest("TC6: Rut tien hop le (500,000 -> balance 1,500,000)", () ->
                app.withdraw(1L, new BigDecimal("500000"))
        );

        runTest("TC7: Rut dung bang toan bo so du (1,500,000 -> balance 0)", () ->
                app.withdraw(1L, new BigDecimal("1500000"))
        );

        runTest("TC8: Rut vuot so du (2,000,000 khi balance = 0)", () ->
                app.withdraw(1L, new BigDecimal("2000000"))
        );

        runTest("TC9: Rut so tien bang 0", () ->
                app.withdraw(1L, BigDecimal.ZERO)
        );

        runTest("TC10: Nap/rut tren tai khoan khong ton tai (id = 999)", () ->
                app.withdraw(999L, new BigDecimal("100000"))
        );
    }
}