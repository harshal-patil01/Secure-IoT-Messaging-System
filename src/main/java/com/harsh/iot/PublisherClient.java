package com.harsh.iot;

import com.hivemq.client.mqtt.MqttClient;
import com.hivemq.client.mqtt.mqtt3.Mqtt3BlockingClient;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import javax.crypto.SecretKey;
import java.security.PublicKey;
import java.util.Base64;

public class PublisherClient {

    public static void main(String[] args) {

        Mqtt3BlockingClient client = MqttClient.builder()
                .useMqttVersion3()
                .identifier("publisher-client")
                .serverHost("localhost")
                .serverPort(1883)
                .buildBlocking();

        client.connect();

        long timestamp = System.currentTimeMillis();

        try {
            long totalEncryptionTime = 0;
            String encryptedPayload = null;
            String encryptedAESKey = null;

            // Load shared public key
            String publicKeyBase64 = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA3K7+X1OV4KVR+u0Mrw87pd91j4LERasXj2NaHAiwnd2Aq8THSkoQSYhg+Gdggr5wx5e3ptwuuECTy05gDLAKl1mAkZJZWhukQ2z8UcFMXBw5GekDTov/ARSo8aF/N9pzTLdN8pl979Bw6Pw0eRcaWx6RHUOs4MqB58B7YoUsaS+ERrKHgMpK2eLO6g2c7A3TzJ40bnBhEliAkMvuNPqBU3SLImCCDXPaLDhLt/lNq0rc3Ln4AKQE2nyD7FXKLbJmykQ4T4SE83nRslGZ90IbA8YHujPtLgsbRCqT/Lty8CcZZgOfwZRtc0lV1oIjrGY891KmSTtWiOzjja2JOzWglwIDAQAB";
            PublicKey publicKey = RSAUtil.loadPublicKey(publicKeyBase64);

            for (int i = 0; i < 20; i++) {
                long startEncryption = System.nanoTime();

                SecretKey secretKey = AESUtil.generateKey();
                encryptedPayload = AESUtil.encrypt("Hello from IoT Publisher 🚀", secretKey);

                // Convert AES key to Base64
                String aesKeyBase64 = Base64.getEncoder().encodeToString(secretKey.getEncoded());

                // Encrypt AES key using RSA public key
                encryptedAESKey = RSAUtil.encrypt(aesKeyBase64, publicKey);

                long endEncryption = System.nanoTime();
                totalEncryptionTime += (endEncryption - startEncryption);
            }

            double averageEncryptionTimeMs = (totalEncryptionTime / 20.0) / 1_000_000.0;
            System.out.println("Average Encryption Time (ms): " + averageEncryptionTimeMs);

            String jsonMessage = "{"
                    + "\"sender\":\"publisher-client\","
                    + "\"timestamp\":" + timestamp + ","
                    + "\"payload\":\"" + encryptedPayload + "\","
                    + "\"encryptedKey\":\"" + encryptedAESKey + "\""
                    + "}";

            client.publishWith()
                    .topic("iot/topic")
                    .qos(MqttQos.AT_LEAST_ONCE)
                    .payload(jsonMessage.getBytes())
                    .send();

            System.out.println("Message sent!");

        } catch (Exception e) {
            e.printStackTrace();
        }

        client.disconnect();
    }
}