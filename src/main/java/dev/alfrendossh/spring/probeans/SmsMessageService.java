package dev.alfrendossh.spring.probeans;

public class SmsMessageService implements MessageService {
    @Override
    public String getMessage() {
        return "SMS message";
    }
}
