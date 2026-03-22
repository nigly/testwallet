package com.example.ethwallet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EthWalletApplication {

    public static void main(String[] args) {
        // 直接运行钱包创建
        EthWalletUtil.createWallet();
        
        // 启动Spring Boot（如果需要REST API可以保留，否则可以注释掉）
        // SpringApplication.run(EthWalletApplication.class, args);
    }
}
