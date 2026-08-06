package com.harsh.iot;

import com.hivemq.client.mqtt.MqttClient;
import com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import org.springframework.web.bind.annotation.*;

import javax.crypto.SecretKey;
import java.security.PublicKey;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class MessageController {

    @PostMapping("/send")
    public Map<String, Object> sendMessage(@RequestBody String message) throws Exception {

        long totalEncryptionTime = 0;
        String encryptedPayload = null;
        String encryptedAESKey = null;

        String publicKeyBase64 = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA3K7+X1OV4KVR+u0Mrw87pd91j4LERasXj2NaHAiwnd2Aq8THSkoQSYhg+Gdggr5wx5e3ptwuuECTy05gDLAKl1mAkZJZWhukQ2z8UcFMXBw5GekDTov/ARSo8aF/N9pzTLdN8pl979Bw6Pw0eRcaWx6RHUOs4MqB58B7YoUsaS+ERrKHgMpK2eLO6g2c7A3TzJ40bnBhEliAkMvuNPqBU3SLImCCDXPaLDhLt/lNq0rc3Ln4AKQE2nyD7FXKLbJmykQ4T4SE83nRslGZ90IbA8YHujPtLgsbRCqT/Lty8CcZZgOfwZRtc0lV1oIjrGY891KmSTtWiOzjja2JOzWglwIDAQAB";
        PublicKey publicKey = RSAUtil.loadPublicKey(publicKeyBase64);

        for (int i = 0; i < 20; i++) {
            long startEncryption = System.nanoTime();

            SecretKey secretKey = AESUtil.generateKey();
            encryptedPayload = AESUtil.encrypt(message, secretKey);

            String aesKeyBase64 = Base64.getEncoder()
                    .encodeToString(secretKey.getEncoded());

            encryptedAESKey = RSAUtil.encrypt(aesKeyBase64, publicKey);

            long endEncryption = System.nanoTime();
            totalEncryptionTime += (endEncryption - startEncryption);
        }

        double averageEncryptionTimeMs = (totalEncryptionTime / 20.0) / 1_000_000.0;

        String jsonMessage = "{"
                + "\"sender\":\"web-client\","
                + "\"timestamp\":" + System.currentTimeMillis() + ","
                + "\"payload\":\"" + encryptedPayload + "\","
                + "\"encryptedKey\":\"" + encryptedAESKey + "\""
                + "}";

        Mqtt3AsyncClient client = MqttClient.builder()
                .useMqttVersion3()
                .serverHost("localhost")
                .serverPort(1883)
                .buildAsync();

        client.connect().join();

        client.publishWith()
                .topic("iot/topic")
                .qos(MqttQos.AT_LEAST_ONCE)
                .payload(jsonMessage.getBytes())
                .send()
                .join();

        client.disconnect();

        Map<String, Object> response = new HashMap<>();
        response.put("encryptionTime", averageEncryptionTimeMs);
        response.put("encryptedPayload", encryptedPayload);

        return response;

    }

    @PostMapping("/revoke")
    public String revokeUser() {

        System.out.println("Revoke API triggered!");

        String controlMessage = "{"
                + "\"type\":\"revoke\","
                + "\"user\":\"subscriber-client\""
                + "}";

        Mqtt3AsyncClient client = MqttClient.builder()
                .useMqttVersion3()
                .serverHost("localhost")
                .serverPort(1883)
                .buildAsync();

        client.connect().join();

        System.out.println("Publishing revoke message...");

        client.publishWith()
                .topic("iot/control")
                .qos(MqttQos.AT_LEAST_ONCE)
                .payload(controlMessage.getBytes())
                .send()
                .join();

        client.disconnect();

        return "User revoked successfully!";
    }
}