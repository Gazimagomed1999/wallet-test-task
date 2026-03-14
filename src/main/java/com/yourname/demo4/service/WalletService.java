package com.yourname.demo4.service;

import com.yourname.demo4.entity.Wallet;
import com.yourname.demo4.exception.InsufficientFundsException;
import com.yourname.demo4.exception.WalletNotFoundException;
import com.yourname.demo4.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class WalletService {

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    @Transactional(readOnly = true)
    public Wallet getWallet(UUID walletId) {
        return walletRepository.findById(walletId)
                .orElseThrow(() -> new WalletNotFoundException("Wallet not found: " + walletId));
    }

    @Transactional
    public void deposit(UUID walletId, Long amount) {
        Wallet wallet = walletRepository.findByIdForUpdate(walletId)
                .orElseThrow(() -> new WalletNotFoundException("Wallet not found: " + walletId));

        wallet.setBalance(wallet.getBalance() + amount);
        walletRepository.save(wallet);
    }

    @Transactional
    public void withdraw(UUID walletId, Long amount) {
        Wallet wallet = walletRepository.findByIdForUpdate(walletId)
                .orElseThrow(() -> new WalletNotFoundException("Wallet not found: " + walletId));

        if (wallet.getBalance() < amount) {
            throw new InsufficientFundsException("Not enough funds. Current balance: " + wallet.getBalance());
        }

        wallet.setBalance(wallet.getBalance() - amount);
        walletRepository.save(wallet);
    }
}
