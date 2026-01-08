package com.mychain;

import java.security.Security;
import com.mychain.model.Transaction;
import com.mychain.model.Wallet;

public class TransactionDemo {

    public static void main(String[] args) {

        // Setup Bouncy castle as a Security Provider
        Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());

        System.out.println("=== Blockchain Transaction Demo ===\n");

        // Create wallets:
        Wallet walletA = new Wallet();
        Wallet walletB = new Wallet();

        System.out.println("Wallet A created:");
        System.out.println("  Address: " + walletA.getAddress().substring(0, 30) + "...");
        System.out.println("  Private Key: " + walletA.privateKey.toString().substring(0, 50) + "...");
        System.out.println();

        System.out.println("Wallet B created:");
        System.out.println("  Address: " + walletB.getAddress().substring(0, 30) + "...");
        System.out.println("  Private Key: " + walletB.privateKey.toString().substring(0, 50) + "...");
        System.out.println();

        // Create a test transaction from Wallet A to Wallet B
        System.out.println("Creating transaction: Wallet A sends 100 coins to Wallet B");
        Transaction transaction = walletA.sendFunds(walletB.publicKey, 100f);

        System.out.println("Transaction created:");
        System.out.println("  " + transaction);
        System.out.println();

        // Verify the signature works and verify it from the public key
        System.out.println("Verifying transaction signature...");
        boolean isValid = transaction.verifySignature();
        System.out.println("  Signature valid: " + isValid);
        System.out.println();

        if (isValid) {
            System.out.println("✓ Transaction is authentic!");
            System.out.println("  - Signed by Wallet A's private key");
            System.out.println("  - Verified using Wallet A's public key");
            System.out.println("  - Data has NOT been tampered with");
        } else {
            System.out.println("✗ Transaction signature verification FAILED!");
        }

        System.out.println("\n=== Testing Tampering Detection ===\n");

        // Try to tamper with the transaction
        System.out.println("Attempting to change transaction amount from 100 to 1000...");
        transaction.value = 1000f;

        System.out.println("Verifying tampered transaction...");
        boolean isTamperedValid = transaction.verifySignature();
        System.out.println("  Signature valid: " + isTamperedValid);

        if (!isTamperedValid) {
            System.out.println("✓ Tampering detected successfully!");
            System.out.println("  - The signature no longer matches the data");
            System.out.println("  - This transaction would be REJECTED by the network");
        }

        System.out.println("\n=== Key Concepts Demonstrated ===");
        System.out.println("1. Public/Private Key Pairs (ECDSA)");
        System.out.println("   - Private key: Signs transactions (keep secret!)");
        System.out.println("   - Public key: Verifies signatures (share freely)");
        System.out.println();
        System.out.println("2. Digital Signatures");
        System.out.println("   - Proves ownership without revealing private key");
        System.out.println("   - Ensures data integrity (detects tampering)");
        System.out.println();
        System.out.println("3. Transaction Security");
        System.out.println("   - Only the owner of private key can create valid transactions");
        System.out.println("   - Anyone can verify using public key");
        System.out.println("   - Tampering is immediately detectable");
    }
}
