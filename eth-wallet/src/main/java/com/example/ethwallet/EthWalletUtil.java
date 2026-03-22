package com.example.ethwallet;

import org.web3j.crypto.Credentials;
import org.web3j.crypto.ECKeyPair;
import org.web3j.crypto.Keys;
import org.web3j.crypto.MnemonicUtils;

import java.io.File;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.List;

/**
 * ETH以太坊钱包工具类
 */
public class EthWalletUtil {

    private static final String WALLET_DIR = "wallet-output";
    
    // 常用助记词表（简化版，实际使用完整词表）
    private static final List<String> WORDLIST = Arrays.asList(
        "abandon", "ability", "able", "about", "above", "absent", "absorb", "abstract", 
        "absurd", "abuse", "access", "accident", "account", "accuse", "achieve", "acid",
        "acoustic", "acquire", "across", "act", "action", "actor", "actress", "actual"
        // 完整词表应该包含2048个词，这里只是示意
    );

    public static void main(String[] args) {
        createWallet();
    }

    /**
     * 创建ETH钱包（使用随机私钥）
     */
    public static void createWallet() {
        try {
            // 生成随机私钥
            BigInteger privateKey = new BigInteger(1, generateSecureRandomBytes(32));
            
            // 从私钥生成钱包
            ECKeyPair keyPair = ECKeyPair.create(privateKey);
            Credentials credentials = Credentials.create(keyPair);
            
            String address = credentials.getAddress();
            String privateKeyHex = keyPair.getPrivateKey().toString(16);
            String publicKeyHex = keyPair.getPublicKey().toString(16);
            
            System.out.println("=== 钱包地址 ===");
            System.out.println(address);
            System.out.println("\n=== 私钥（请妥善保存！）===");
            System.out.println(privateKeyHex);
            System.out.println("\n=== 公钥 ===");
            System.out.println(publicKeyHex);
            
            // 保存到文件
            saveWalletInfo(address, privateKeyHex, publicKeyHex);
            
            System.out.println("\n✅ 钱包创建成功！");
            System.out.println("📁 钱包信息已保存到: " + WALLET_DIR + "/wallet.txt");
            
        } catch (Exception e) {
            System.err.println("❌ 钱包创建失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * 从私钥恢复钱包
     */
    public static void recoverWalletFromPrivateKey(String privateKeyHex) {
        try {
            BigInteger privateKey = new BigInteger(privateKeyHex, 16);
            ECKeyPair keyPair = ECKeyPair.create(privateKey);
            Credentials credentials = Credentials.create(keyPair);
            
            System.out.println("=== 钱包地址 ===");
            System.out.println(credentials.getAddress());
            System.out.println("\n=== 公钥 ===");
            System.out.println(keyPair.getPublicKey().toString(16));
            
        } catch (Exception e) {
            System.err.println("❌ 钱包恢复失败: " + e.getMessage());
        }
    }

    /**
     * 从助记词恢复钱包
     */
    public static void recoverWallet(String mnemonic) {
        try {
            // 验证助记词格式
            String[] words = mnemonic.trim().split("\\s+");
            if (words.length != 12 && words.length != 24) {
                System.err.println("❌ 无效的助记词：长度应为12或24个词");
                return;
            }

            Credentials credentials = Credentials.create(mnemonic);
            
            System.out.println("=== 钱包地址 ===");
            System.out.println(credentials.getAddress());
            System.out.println("\n=== 私钥 ===");
            System.out.println(credentials.getEcKeyPair().getPrivateKey().toString(16));
            
        } catch (Exception e) {
            System.err.println("❌ 钱包恢复失败: " + e.getMessage());
        }
    }

    /**
     * 生成安全的随机字节
     */
    private static byte[] generateSecureRandomBytes(int length) {
        byte[] bytes = new byte[length];
        new SecureRandom().nextBytes(bytes);
        return bytes;
    }

    /**
     * 保存钱包信息到文件
     */
    private static void saveWalletInfo(String address, String privateKey, String publicKey) {
        try {
            File dir = new File(WALLET_DIR);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            
            String fileName = WALLET_DIR + "/wallet.txt";
            String content = String.format(
                "======================================\n" +
                "ETH Wallet Info\n" +
                "======================================\n" +
                "Address: %s\n" +
                "Private Key: %s\n" +
                "Public Key: %s\n" +
                "Created: %s\n" +
                "======================================\n",
                address,
                privateKey,
                publicKey,
                java.time.LocalDateTime.now()
            );
            
            java.nio.file.Files.write(
                java.nio.file.Paths.get(fileName),
                content.getBytes()
            );
            
        } catch (Exception e) {
            System.err.println("⚠️ 保存文件失败: " + e.getMessage());
        }
    }

    /**
     * 获取钱包余额（需要连接以太坊节点）
     */
    public static void getBalance(String rpcUrl, String address) {
        try {
            System.out.println("需要连接以太坊节点来查询余额");
            System.out.println("RPC URL: " + rpcUrl);
            System.out.println("Address: " + address);
        } catch (Exception e) {
            System.err.println("❌ 查询余额失败: " + e.getMessage());
        }
    }
}
