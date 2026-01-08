# 🔗 MyChain - 区块链学习项目

[![Java](https://img.shields.io/badge/Java-1.8+-orange.svg)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.6+-blue.svg)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)
[![PRs Welcome](https://img.shields.io/badge/PRs-welcome-brightgreen.svg)](CONTRIBUTING.md)

> 一个为 Java 开发者设计的区块链学习项目，从零开始构建完整的区块链系统

[English](README.md) | [中文文档](README_CN.md)

---

## 🎯 项目简介

**MyChain** 是一个教育性质的区块链实现项目，专为希望学习区块链开发的 Java 开发者设计。通过这个项目，你将：

✅ 从零开始构建一个完整的区块链  
✅ 理解工作量证明（POW）共识机制  
✅ 实现数字签名和交易系统  
✅ 掌握区块链核心概念  
✅ 为职业转型做好准备  

![Blockchain Architecture](blockchain_architecture_1767836907222.png)

---

## 🚀 快速开始

### 前置要求
- Java 8 或更高版本
- Maven 3.6+ 或 Maven Daemon (mvnd)
- Git

### 运行项目

```bash
# 克隆项目
git clone https://github.com/yourusername/MyChain.git
cd MyChain

# 运行基础区块链演示（POW 挖矿）
mvnd compile exec:java

# 运行交易演示（数字签名）
mvnd compile exec:java -Ptransaction
```

---

## 📚 项目结构

```
MyChain/
├── src/main/java/com/mychain/
│   ├── MyChainApp.java           # 基础区块链演示
│   ├── TransactionDemo.java      # 交易和签名演示
│   ├── model/
│   │   ├── Block.java            # 区块结构（含 POW）
│   │   ├── Transaction.java      # 交易（含签名）
│   │   └── Wallet.java           # 钱包（密钥管理）
│   └── util/
│       └── StringUtil.java       # 加密工具（SHA-256, ECDSA）
├── docs/                         # 详细文档
│   ├── START_HERE.md            # 👈 从这里开始！
│   ├── BLOCKCHAIN_CONCEPTS.md   # 区块链概念深度解析
│   ├── QUICK_REFERENCE.md       # 快速参考手册
│   └── INDEX.md                 # 完整索引
├── .agent/workflows/            # 学习工作流
└── pom.xml                      # Maven 配置
```

---

## 🎓 学习路径

### 第一阶段：基础区块链 ✅
**已完成的内容：**
- [x] 区块结构实现
- [x] SHA-256 哈希
- [x] 工作量证明（POW）挖矿
- [x] 链验证
- [x] 不可篡改性演示

### 第二阶段：交易系统 ✅
**已完成的内容：**
- [x] 公钥/私钥对生成（ECDSA）
- [x] 数字签名
- [x] 交易验证
- [x] 篡改检测

### 第三阶段：高级功能 🔜
**即将实现：**
- [ ] UTXO 模型
- [ ] 余额追踪
- [ ] 交易费用
- [ ] Merkle 树
- [ ] REST API
- [ ] 持久化存储

---

## 💡 核心概念演示

### 1. 工作量证明（Proof of Work）
```java
public void mineBlock(int difficulty) {
    String target = "00000"; // 5个前导零
    while(!hash.startsWith(target)) {
        nonce++;
        hash = calculateHash();
    }
}
```

### 2. 数字签名（Digital Signatures）
```java
// 使用私钥签名
Transaction tx = wallet.sendFunds(recipient, 100f);
tx.generateSignature(privateKey);

// 使用公钥验证
boolean valid = tx.verifySignature(); // true
```

![Digital Signatures](digital_signatures_1767836928669.png)

### 3. 链验证（Chain Validation）
```java
// 检查三个条件：
1. 当前哈希是否匹配计算的哈希（未被篡改）
2. 前一个哈希是否匹配实际的前一个区块（链完整）
3. 哈希是否满足难度要求（正确挖矿）
```

---

## 🛠️ 技术栈

- **语言**: Java 8
- **构建工具**: Maven / Maven Daemon
- **加密库**: Bouncy Castle (ECDSA)
- **JSON**: Gson
- **测试**: JUnit 4

---

## 📖 文档导航

| 文档 | 描述 | 阅读时间 |
|------|------|---------|
| [START_HERE.md](START_HERE.md) | 完整学习总结和职业路径 | 15-20 分钟 |
| [BLOCKCHAIN_CONCEPTS.md](BLOCKCHAIN_CONCEPTS.md) | 区块链概念深度解析 | 1-2 小时 |
| [QUICK_REFERENCE.md](QUICK_REFERENCE.md) | 快速参考和实验指南 | 10-15 分钟 |
| [INDEX.md](INDEX.md) | 完整项目索引 | 5 分钟 |

---

## 🎯 适合人群

- ✅ Java 开发者想要学习区块链
- ✅ 希望理解区块链底层原理
- ✅ 计划转型区块链开发
- ✅ 对加密货币技术感兴趣
- ✅ 需要区块链项目经验

---

## 🌟 特色功能

- 📚 **完整的学习路径** - 从基础到高级的系统化学习
- 💻 **可运行的代码** - 所有概念都有实际代码演示
- 📖 **详尽的文档** - 超过 2000 行的中英文文档
- 🎨 **可视化图表** - 帮助理解复杂概念
- 🚀 **职业指导** - 区块链开发职业转型路径
- 🔧 **实践项目** - 可以扩展的真实项目

---

## 🤝 贡献

欢迎贡献！请查看 [CONTRIBUTING.md](CONTRIBUTING.md) 了解详情。

### 贡献方式
- 🐛 报告 Bug
- 💡 提出新功能
- 📝 改进文档
- 🔧 提交代码

---

## 📜 许可证

本项目采用 MIT 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情。

---

## 🔗 相关资源

### 官方文档
- [Bitcoin 白皮书](https://bitcoin.org/bitcoin.pdf)
- [Ethereum 白皮书](https://ethereum.org/en/whitepaper/)
- [Web3j 文档](https://docs.web3j.io/)
- [Hyperledger Fabric](https://hyperledger-fabric.readthedocs.io/)

### 学习资源
- [Coursera 区块链专项课程](https://www.coursera.org/specializations/blockchain)
- [Udemy 以太坊和 Solidity](https://www.udemy.com/topic/ethereum/)
- [Hyperledger 免费培训](https://www.hyperledger.org/learn/training)

---

## 📞 联系方式

- 📧 Email: your.email@example.com
- 💬 Discord: [加入我们的社区](#)
- 🐦 Twitter: [@yourhandle](#)

---

## ⭐ Star History

如果这个项目对你有帮助，请给个 Star！⭐

---

## 🙏 致谢

感谢所有为区块链技术做出贡献的开发者和研究者。

特别感谢：
- Bitcoin 和 Ethereum 社区
- Hyperledger 项目
- Bouncy Castle 加密库

---

**开始你的区块链学习之旅！** 🚀

从 [START_HERE.md](START_HERE.md) 开始阅读。

---

*最后更新: 2026-01-08*
