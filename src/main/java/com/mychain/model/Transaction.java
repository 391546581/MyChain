package com.mychain.model;

import java.security.*;
import com.mychain.util.StringUtil;

public class Transaction {

    public String transactionId; // Hash of transaction
    public PublicKey sender; // Sender's address/public key
    public PublicKey recipient; // Recipient's address/public key
    public float value; // Amount to transfer
    public byte[] signature; // Digital signature to prove ownership

    private static int sequence = 0; // Count of transactions generated

    // Constructor
    public Transaction(PublicKey from, PublicKey to, float value) {
        this.sender = from;
        this.recipient = to;
        this.value = value;
    }

    // Calculate transaction hash (will be used as transaction ID)
    private String calculateHash() {
        sequence++; // Increase sequence to avoid identical transactions having same hash
        return StringUtil.applySha256(
                StringUtil.getStringFromKey(sender) +
                        StringUtil.getStringFromKey(recipient) +
                        Float.toString(value) + sequence);
    }

    // Signs all the data we don't want to be tampered with
    public void generateSignature(PrivateKey privateKey) {
        String data = StringUtil.getStringFromKey(sender) +
                StringUtil.getStringFromKey(recipient) +
                Float.toString(value);
        signature = StringUtil.applyECDSASig(privateKey, data);
    }

    // Verifies the signature to ensure data hasn't been tampered with
    public boolean verifySignature() {
        String data = StringUtil.getStringFromKey(sender) +
                StringUtil.getStringFromKey(recipient) +
                Float.toString(value);
        return StringUtil.verifyECDSASig(sender, data, signature);
    }

    // Process transaction (simplified - in real blockchain would check UTXO)
    public boolean processTransaction() {

        if (verifySignature() == false) {
            System.out.println("#Transaction Signature failed to verify");
            return false;
        }

        transactionId = calculateHash();
        return true;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "from=" + StringUtil.getStringFromKey(sender).substring(0, 10) + "..." +
                ", to=" + StringUtil.getStringFromKey(recipient).substring(0, 10) + "..." +
                ", value=" + value +
                '}';
    }
}
