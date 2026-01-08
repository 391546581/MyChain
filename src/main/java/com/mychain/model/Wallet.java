package com.mychain.model;

import java.security.*;
import java.security.spec.ECGenParameterSpec;
import com.mychain.util.StringUtil;

public class Wallet {

    public PrivateKey privateKey;
    public PublicKey publicKey;

    public Wallet() {
        generateKeyPair();
    }

    public void generateKeyPair() {
        try {
            KeyPairGenerator keyGen = KeyPairGenerator.getInstance("ECDSA", "BC");
            SecureRandom random = SecureRandom.getInstance("SHA1PRNG");
            ECGenParameterSpec ecSpec = new ECGenParameterSpec("prime192v1");
            // Initialize the key generator and generate a KeyPair
            keyGen.initialize(ecSpec, random); // 256
            KeyPair keyPair = keyGen.generateKeyPair();
            // Set the public and private keys from the keyPair
            privateKey = keyPair.getPrivate();
            publicKey = keyPair.getPublic();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Returns balance and stores the UTXO's owned by this wallet in this.UTXOs
    public float getBalance() {
        // In a real implementation, you would iterate through the blockchain
        // and sum up all unspent transaction outputs (UTXOs) belonging to this wallet
        // For now, this is a placeholder
        return 0f;
    }

    // Generates and returns a new transaction from this wallet.
    public Transaction sendFunds(PublicKey recipient, float value) {
        // In a real implementation, you would:
        // 1. Check if wallet has enough balance
        // 2. Create transaction inputs from UTXOs
        // 3. Create transaction outputs
        // 4. Sign the transaction

        Transaction newTransaction = new Transaction(publicKey, recipient, value);
        newTransaction.generateSignature(privateKey);

        return newTransaction;
    }

    public String getAddress() {
        return StringUtil.getStringFromKey(publicKey);
    }

    @Override
    public String toString() {
        return "Wallet{" +
                "address=" + getAddress().substring(0, 20) + "..." +
                '}';
    }
}
