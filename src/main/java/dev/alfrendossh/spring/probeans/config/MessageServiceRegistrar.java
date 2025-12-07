package dev.alfrendossh.spring.probeans.config;

import dev.alfrendossh.spring.probeans.EmailMessageService;
import dev.alfrendossh.spring.probeans.SmsMessageService;
import org.springframework.beans.factory.BeanRegistrar;
import org.springframework.beans.factory.BeanRegistry;
import org.springframework.core.env.Environment;

public class MessageServiceRegistrar implements BeanRegistrar {
    @Override
    public void register(BeanRegistry registry, Environment env) {
        String messageType = env.getProperty("app.message-type", "email");

        switch (messageType) {
            case "email":
                registry.registerBean("emailMessageService", EmailMessageService.class);
                break;
            case "sms":
                registry.registerBean("smsMessageService", SmsMessageService.class);
                break;
            default:
                throw new IllegalArgumentException("Unknown message-type: " + messageType);
        }
    }
}
