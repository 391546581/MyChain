---
description: Step-by-step blockchain learning workflow
---

# Blockchain Learning Workflow

## Phase 1: Basic Blockchain ✅ COMPLETED

### Step 1.1: Run the basic blockchain
// turbo
```bash
mvnd compile exec:java
```

### Step 1.2: Experiment with difficulty
- Open `MyChainApp.java`
- Change `difficulty = 5` to `difficulty = 3`
- Observe faster mining
- Change to `difficulty = 6`
- Observe slower mining (exponentially harder!)

### Step 1.3: Understand the output
- Each block shows its hash starting with N zeros (N = difficulty)
- Higher nonce = more attempts needed
- Blockchain validation checks integrity

## Phase 2: Add Transactions (NEXT)

### Step 2.1: Create Transaction class
- Create `Transaction.java` in `model` package
- Fields: sender, recipient, amount, timestamp
- Add transaction list to Block

### Step 2.2: Implement transaction validation
- Check sender has sufficient balance
- Verify transaction signature
- Prevent double-spending

### Step 2.3: Calculate balances
- Iterate through blockchain
- Sum all transactions for each address
- Display wallet balances

## Phase 3: Digital Signatures & Wallets

### Step 3.1: Generate key pairs
- Use `java.security.KeyPairGenerator`
- ECDSA algorithm (same as Bitcoin)
- Store public/private keys

### Step 3.2: Sign transactions
- Hash transaction data
- Sign with private key
- Attach signature to transaction

### Step 3.3: Verify signatures
- Extract public key from signature
- Verify transaction authenticity
- Reject invalid transactions

## Phase 4: REST API

### Step 4.1: Add Spring Boot
```bash
mvnd spring-boot:run
```

### Step 4.2: Create endpoints
- GET `/blockchain` - view chain
- POST `/transaction` - submit transaction
- POST `/mine` - mine new block
- GET `/balance/{address}` - check balance

## Phase 5: Network & Consensus

### Step 5.1: P2P communication
- WebSocket connections
- Broadcast new blocks
- Sync with peers

### Step 5.2: Consensus
- Longest chain rule
- Resolve conflicts
- Fork handling

## Quick Commands

// turbo-all
```bash
# Run blockchain
mvnd compile exec:java

# Clean build
mvnd clean compile

# Run tests (when we add them)
mvnd test

# Package as JAR
mvnd package
```

## Learning Checkpoints

After each phase, you should be able to:
- [ ] Phase 1: Explain POW, hashing, chain validation
- [ ] Phase 2: Implement UTXO model, prevent double-spend
- [ ] Phase 3: Understand public-key cryptography
- [ ] Phase 4: Build blockchain API
- [ ] Phase 5: Understand decentralization
