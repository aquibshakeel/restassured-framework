
package com.bank.wealth.stubs;

public class KafkaStub {
    public static void publish(String topic, String message) {
        System.out.println("[KafkaStub] Pretend publishing to topic " + topic + " with message: " + message);
    }

    public static String consume(String topic) {
        System.out.println("[KafkaStub] Pretend consuming from topic " + topic);
        return "{\"status\":\"mocked\"}";
    }
}
