package dev.alfrendossh.spring.probeans;

public class EmailMessageService implements MessageService {
    @Override
    public String getMessage() {
        return "EMAIL message";
    }
}
