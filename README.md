Project: Secure IoT Messaging System

Requirements:
- Java 21
- Maven
- HiveMQ Broker

Steps to Run:

1. Download HiveMQ from:
   https://www.hivemq.com/downloads/

2. Start HiveMQ:
   ./bin/run.sh

3. Run Subscriber:
   mvn exec:java -Dexec.mainClass="com.harsh.iot.SubscriberClient"

4. Run Spring Boot:
   mvn spring-boot:run

5. Open browser:
   http://localhost:8080
