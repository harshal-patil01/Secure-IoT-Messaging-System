package com.harsh.iot;

import com.hivemq.client.mqtt.MqttClient;
import com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import java.security.PrivateKey;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class SubscriberClient {

        public static void main(String[] args) throws Exception {

                // Load shared private key (prototype pre-configured)
                String privateKeyBase64 = "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQDcrv5fU5XgpVH67QyvDzul33WPgsRFqxePY1ocCLCd3YCrxMdKShBJiGD4Z2CCvnDHl7em3C64QJPLTmAMsAqXWYCRkllaG6RDbPxRwUxcHDkZ6QNOi/8BFKjxoX832nNMt03ymX3v0HDo/DR5FxpbHpEdQ6zgyoHnwHtihSxpL4RGsoeAykrZ4s7qDZzsDdPMnjRucGESWICQy+40+oFTdIsiYIINc9osOEu3+U2rStzcufgApATafIPsVcotsmbKRDhPhITzedGyUZn3QhsDxge6M+0uCxtEKpP8u3LwJxlmA5/BlG1zSVXWgiOsZjz3UqZJO1aI7OONrYk7NaCXAgMBAAECggEABwSFzNaSOp0TrUFZhxLv/bPanD5pI/chJUfgXIYxG53Tb0Z2Y7SOA0JiJUJK+8ZFWYRkM4WuK8TMKtDcR56QZP2bk8V/sDwk5wrjeFCHku/WJ+d/S3qIGLH6qSTcvmlzA4U91+3X9TicDa9PCBaF0qXazZvu75tGTtG8iPE5iQoJ1W+TNNWXTTjahcPrvj2MCvDRhgQvLdbEJFqzkHcp7F9MGNTYutM5YqJjV3m5nO9pLF/ukaVjD9kLp+k3KcuPks99Nr4SjGrSNFg8HWBBfQVVggXqys5grtXeUE3klsU5kDMqZ4LhQ1FoMFGX5llAKVGWwA1vn94NmovSdtWSvQKBgQDpM6RZMex2OEgXrIe3pRWd5BVCBfN9SMtOBNZfJ2rRUlG7d6zPs6SIOL4pJC9nqXRFBr1REOzJ6c3GBuHvUeMf413973OAYD0EYTsZpG+VSL+7GU/S1W/7Jxq38jQDqaGY1yLoQO1UlBbmTIsfXQG038oTLbXMDgI74VzfyE6OIwKBgQDyQg8JdE8eJSam8yNmQdYPpV+jEZNIm09bpDml5NVIIJihNG4aDWIh/J9IXddYWWCg6UeqN1Qb6JUks/HEjjXXhJLteJeLL4zswaRH9i9Jwj0+vPR2hZWj2dfVjOxBoM11Ivwag9v+JOEqDa/heqymS2pLJ7pYmuFbZHwaqI64/QKBgCAgykKzmxVKebwxO910M/81viwDb+FR1xifl/0yDAhcpAAE490VrdRKpQA8CP/qG6eq3wg9IbJLsNrYdeYnzPfGtltW0v3bxGxHDQJiYjEZ/bhEK3griar7XzX6e2oJw8av1RJUZ54gbOs7nmsqwCJwNoHf6Uz8nRgs20PFb/UrAoGAbIeLlQC2MRsTpddnFHiKHZhIsBU/lld9xeBcsyVBJ37y4cVLTgCQ5gj2ksT3pGzmDTB1GpyO4bHgnwC+XwAWvuZ1rE1KFuDGkYpuvo5bwP9z0Jd2LWLLFwyQ1Oq9LOmNIdz6dCZ+d+ytstlO4gTDM/y1MdYqdWdtbjQmJQs+ZUECgYEAna7b1vspflzZzFtwITw5WkEoxwzTsD7z65ok5XGpCxyHYSSaTamU8XG5iL9s4YA7FrqYYITvTROLZqSA2fpHW0UONxYCB75b4dO0KJsojXqLpSPLf+3DVUfFEOTjVy7ulVjrmEb16WBZrnEN+C2fC6TuJ4YL2tqvnNJlV3vsrJY=";
                PrivateKey privateKey = RSAUtil.loadPrivateKey(privateKeyBase64);

                // Uncomment the line below to simulate user revocation
                // AccessControlManager.revokeUser("subscriber-client");

                Mqtt3AsyncClient client = MqttClient.builder()
                                .useMqttVersion3()
                                .identifier("subscriber-client")
                                .serverHost("localhost")
                                .serverPort(1883)
                                .buildAsync();

                client.connect()
                                .thenCompose(connAck -> client.subscribeWith()
                                                .topicFilter("iot/#")
                                                .qos(MqttQos.AT_LEAST_ONCE)
                                                .callback(publish -> {
                                                        try {

                                                                String message = new String(publish.getPayloadAsBytes());
                                                                String topic = publish.getTopic().toString();

                                                                System.out.println("Raw Received: " + message);

                                                                // HANDLE CONTROL MESSAGE (AUTO REVOKE)
                                                                if (topic.equals("iot/control")) {
                                                                        if (message.contains("\"type\":\"revoke\"")) {
                                                                                AccessControlManager.revokeUser(
                                                                                                "subscriber-client");
                                                                                System.out.println(
                                                                                                "User revoked via control message!");
                                                                        }
                                                                        return;
                                                                }

                                                                // Extract encryptedPayload and encryptedKey from JSON
                                                                String encryptedPayload = message
                                                                                .split("\"payload\":\"")[1]
                                                                                .split("\"")[0];
                                                                String encryptedAESKey = message
                                                                                .split("\"encryptedKey\":\"")[1]
                                                                                .split("\"")[0];

                                                                String userId = "subscriber-client";

                                                                if (AccessControlManager.isUserRevoked(userId)) {
                                                                        System.out.println(
                                                                                        "Access denied: User revoked.");
                                                                        return;
                                                                }

                                                                if (!AccessControlManager.isUserAuthorized(userId,
                                                                                topic)) {
                                                                        System.out.println(
                                                                                        "Access denied: Unauthorized topic.");
                                                                        return;
                                                                }

                                                                long totalTime = 0;
                                                                String decryptedMessage = null;

                                                                for (int i = 0; i < 20; i++) {
                                                                        long startDecryption = System.nanoTime();

                                                                        // Decrypt AES key using RSA private key
                                                                        String decryptedAESKeyString = RSAUtil.decrypt(
                                                                                        encryptedAESKey, privateKey);

                                                                        byte[] decodedKey = Base64.getDecoder()
                                                                                        .decode(decryptedAESKeyString);
                                                                        SecretKey originalAESKey = new SecretKeySpec(
                                                                                        decodedKey, 0,
                                                                                        decodedKey.length, "AES");

                                                                        // Decrypt payload
                                                                        decryptedMessage = AESUtil.decrypt(
                                                                                        encryptedPayload,
                                                                                        originalAESKey);

                                                                        long endDecryption = System.nanoTime();
                                                                        totalTime += (endDecryption - startDecryption);
                                                                }

                                                                double averageTimeMs = (totalTime / 20.0) / 1_000_000.0;
                                                                System.out.println("Average Decryption Time (ms): "
                                                                                + averageTimeMs);
                                                                System.out.println("Decrypted Message: "
                                                                                + decryptedMessage);
                                                        } catch (Exception e) {
                                                                e.printStackTrace();
                                                        }
                                                })
                                                .send())
                                .thenAccept(subAck -> System.out.println("Subscriber connected and listening..."))
                                .join();
        }
}