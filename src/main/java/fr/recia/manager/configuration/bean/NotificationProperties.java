package fr.recia.manager.configuration.bean;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "notification-api")
public class NotificationProperties {
    private String url;
    private String serviceName;
    private String apiKey;
    private String titleMdp;
    private String messageMdp;
    private String titleMail;
    private String messageMail;
}
