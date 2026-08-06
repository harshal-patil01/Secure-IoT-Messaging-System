package com.harsh.iot;

import java.security.KeyPair;
import java.util.Base64;

public class KeyGeneratorTest {

    public static void main(String[] args) throws Exception {
        KeyPair keyPair = RSAUtil.generateKeyPair();

        String publicKey = Base64.getEncoder().encodeToString(keyPair.getPublic().getEncoded());
        String privateKey = Base64.getEncoder().encodeToString(keyPair.getPrivate().getEncoded());

        System.out.println("Public Key:");
        System.out.println(publicKey);
        System.out.println("\nPrivate Key:");
        System.out.println(privateKey);
    }
}