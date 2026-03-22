# ETH 钱包生成工具

## 快速开始

### 方式一：Maven运行
```bash
cd eth-wallet
mvn compile exec:java -Dexec.mainClass="com.example.ethwallet.EthWalletUtil"
```

### 方式二：打包后运行
```bash
cd eth-wallet
mvn clean package
java -jar target/eth-wallet-1.0.0.jar
```

### 方式三：直接在IDE中运行
运行 `EthWalletUtil.java` 的 main 方法

## 功能说明

1. **创建钱包**：运行后生成随机24词助记词、钱包地址、私钥
2. **恢复钱包**：调用 `recoverWallet( mnemonic )` 方法
3. **查询余额**：需要提供RPC URL

## 依赖

- Spring Boot 3.2.0
- web3j 4.11.0 (以太坊Java库)
- Bouncy Castle (加密库)

## ⚠️ 安全提示

- 助记词和私钥请妥善保管，切勿泄露
- 建议离线生成钱包，确保安全
- 测试时请使用测试网（如Sepolia）
