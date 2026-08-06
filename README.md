# 🔐 Secure IoT Messaging System using MQTT & Hybrid Cryptography

A secure end-to-end encrypted IoT messaging system developed using **Java**, **Spring Boot**, **MQTT (HiveMQ)**, and **Hybrid Cryptography (RSA + AES)**. The project enables secure real-time communication between IoT devices by combining the speed of AES encryption with the secure key exchange provided by RSA.

---

## 🚀 Project Overview

This project was developed to address the security challenges of IoT communication over MQTT. It ensures that messages exchanged between the publisher and subscriber remain confidential and protected from unauthorized access.

The application follows a **hybrid encryption approach**, where:

- RSA securely exchanges the AES encryption key.
- AES encrypts the actual message payload.
- MQTT (HiveMQ Broker) enables lightweight real-time message transmission.
- The subscriber decrypts the received message securely using the exchanged AES key.

---

## ✨ Features

- 🔐 End-to-End Encrypted Communication
- 🔑 Hybrid RSA-AES Cryptography
- 📡 MQTT Publish/Subscribe Messaging
- ⚡ Secure Real-Time Communication
- ☕ Java-based Publisher & Subscriber
- 🌐 Spring Boot Integration
- 📦 Maven Build Management
- 🛡️ Secure Key Exchange

---

## 🏗️ System Architecture

```text
                +------------------+
                |    Publisher     |
                +------------------+
                         |
          Generate AES Session Key
                         |
             Encrypt AES Key (RSA)
                         |
          Encrypt Message (AES-256)
                         |
                  Publish via MQTT
                         |
                  HiveMQ Broker
                         |
                 Receive MQTT Message
                         |
          Decrypt AES Key (RSA)
                         |
           Decrypt Message (AES)
                         |
                +------------------+
                |    Subscriber    |
                +------------------+
```

---

## 🛠️ Technologies Used

| Technology | Purpose |
|------------|---------|
| Java | Application Development |
| Spring Boot | Backend Framework |
| MQTT | IoT Messaging Protocol |
| HiveMQ | MQTT Broker |
| RSA | Secure Key Exchange |
| AES | Message Encryption |
| Maven | Dependency Management |

---

## 📂 Project Structure

```text
Secure-IoT-Messaging-System
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   │
│   └── test/
│
├── pom.xml
├── README.md
└── .gitignore
```

---

## 🔄 Encryption Workflow

1. Publisher generates a random AES session key.
2. AES encrypts the message.
3. RSA encrypts the AES session key.
4. Publisher sends encrypted data via MQTT.
5. Subscriber receives the encrypted payload.
6. Subscriber decrypts the AES key using RSA.
7. Subscriber decrypts the message using AES.

---

## ▶️ Getting Started

### Clone the Repository

```bash
git clone https://github.com/harshal-patil01/Secure-IoT-Messaging-System.git
```

### Navigate to Project

```bash
cd Secure-IoT-Messaging-System
```

### Build using Maven

```bash
mvn clean install
```

### Run the Application

Start the MQTT broker and execute the Publisher and Subscriber applications.

---

## 📸 Screenshots

Add screenshots here.

Example:

- Publisher Console
- Subscriber Console
- Encrypted MQTT Message
- Decrypted Output

---

## 🎯 Future Enhancements

- Secure File Transfer
- Digital Signatures
- Authentication & Authorization
- Web Dashboard
- Cloud Deployment
- Multi-Client Communication
- AES-256 Key Rotation

---

## 👨‍💻 Author

**Harshal Patil**

- GitHub: https://github.com/harshal-patil01
- LinkedIn: https://www.linkedin.com/in/harshal-patil-b7b305224/

---

## ⭐ Support

If you found this project useful, consider giving it a ⭐ on GitHub.
