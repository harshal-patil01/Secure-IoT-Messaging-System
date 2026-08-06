# 🔐 Secure IoT Messaging System using MQTT & Hybrid Cryptography

<p align="center">

![Java](https://img.shields.io/badge/Java-17-red?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![MQTT](https://img.shields.io/badge/MQTT-HiveMQ-blue?style=for-the-badge)
![RSA](https://img.shields.io/badge/RSA-Encryption-orange?style=for-the-badge)
![AES-256](https://img.shields.io/badge/AES-256-purple?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

</p>

---

## 📖 Overview

Secure IoT Messaging System is a Java-based application that enables **secure end-to-end communication** between IoT devices using **MQTT (HiveMQ)** and **Hybrid Cryptography (RSA + AES)**.

The system encrypts message data using **AES**, securely exchanges the encryption key using **RSA**, and transmits encrypted payloads through an MQTT broker, ensuring confidentiality and secure real-time communication between publisher and subscriber applications.

---

## ✨ Key Features

- 🔐 End-to-End Encrypted Communication
- 🔑 Hybrid RSA + AES Encryption
- 📡 MQTT Publish/Subscribe Architecture
- ⚡ Secure Real-Time Message Transmission
- ☕ Java & Spring Boot Implementation
- 📦 Maven-based Project
- 🛡️ Secure AES Key Exchange using RSA

---

## 🛠️ Tech Stack

| Category | Technologies |
|-----------|--------------|
| Language | Java |
| Framework | Spring Boot |
| Messaging | MQTT (HiveMQ) |
| Cryptography | RSA, AES |
| Build Tool | Maven |
| Version Control | Git & GitHub |

---

## 🏗️ System Architecture

```text
                 +----------------------+
                 |      Publisher       |
                 +----------------------+
                            │
                            ▼
             Generate AES Session Key
                            │
                            ▼
              Encrypt Message (AES)
                            │
                            ▼
            Encrypt AES Key (RSA)
                            │
                            ▼
                 Publish via MQTT
                            │
                            ▼
                ╔════════════════════╗
                ║    HiveMQ Broker   ║
                ╚════════════════════╝
                            │
                            ▼
                 Receive Encrypted Data
                            │
                            ▼
            Decrypt AES Key (RSA)
                            │
                            ▼
             Decrypt Message (AES)
                            │
                            ▼
                 +----------------------+
                 |      Subscriber      |
                 +----------------------+
```

---

## 📂 Project Structure

```text
Secure-IoT-Messaging-System
│
├── src/
│   ├── main/
│   └── test/
│
├── pom.xml
├── README.md
└── .gitignore
```

---

## 🚀 Getting Started

### Clone the repository

```bash
git clone https://github.com/harshal-patil01/Secure-IoT-Messaging-System.git
```

### Navigate to the project

```bash
cd Secure-IoT-Messaging-System
```

### Build the project

```bash
mvn clean install
```

### Run

Start the HiveMQ MQTT broker and execute the Publisher and Subscriber applications.

---

## 📸 Screenshots

| Publisher | Subscriber |
|-----------|------------|
| *Add publisher console screenshot here* | *Add subscriber console screenshot here* |

---

## 🌟 Future Enhancements

- Multi-client communication
- Secure file transfer
- Digital signatures
- Web dashboard
- Cloud deployment

---

## 👨‍💻 Author

**Harshal Patil**

- 🌐 GitHub: https://github.com/harshal-patil01
- 💼 LinkedIn: https://www.linkedin.com/in/harshal-patil-b7b305224/
- 📧 Email: hp24052004@gmail.com

---

<p align="center">

⭐ **If you found this project interesting, consider giving it a Star!**

</p>
