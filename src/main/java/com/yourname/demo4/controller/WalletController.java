package com.yourname.demo4.controller;

import com.yourname.demo4.dto.OperationType;
import com.yourname.demo4.dto.WalletOperationRequest;
import com.yourname.demo4.entity.Wallet;
import com.yourname.demo4.service.WalletService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping("/wallet")
    public ResponseEntity<Void> performOperation(@Valid @RequestBody WalletOperationRequest request) {
        if (request.getOperationType() == OperationType.DEPOSIT) {
            walletService.deposit(request.getWalletId(), request.getAmount());
        } else if (request.getOperationType() == OperationType.WITHDRAW) {
            walletService.withdraw(request.getWalletId(), request.getAmount());
        }
        return ResponseEntity.ok().build();
    }

    @GetMapping("/wallets/{WALLET_UUID}")
    public ResponseEntity<Wallet> getWallet(@PathVariable("WALLET_UUID") UUID walletId) {
        Wallet wallet = walletService.getWallet(walletId);
        return ResponseEntity.ok(wallet);
    }
}
