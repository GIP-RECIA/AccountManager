package fr.recia.manager.services;

import fr.recia.manager.configuration.bean.NotificationProperties;
import fr.recia.notifications.event_rest_client_kafka.HttpNotificationClient;
import fr.recia.notifications.model_kafka.model.Channel;
import fr.recia.notifications.model_kafka.model.Priority;
import fr.recia.notifications.model_kafka.model.TargetType;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

@Component
@Slf4j
@Data
public class NotificationService {

    private final HttpNotificationClient notificationClient;
    private final NotificationProperties notificationProperties;

    public NotificationService(NotificationProperties notificationProperties){
        this.notificationProperties = notificationProperties;
        this.notificationClient = new HttpNotificationClient(notificationProperties.getUrl(), notificationProperties.getServiceName(), notificationProperties.getApiKey());
    }

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy 'à' HH:mm", Locale.FRENCH);

    private String buildMessage(String template) {
        return template + ZonedDateTime.now().format(DATE_TIME_FORMATTER);
    }

    public void notifPasswordChange(UserDto userDto) {
        try {
            final String uid = userDto.getUid();
            final String title = notificationProperties.getTitleMdp();
            final String message = buildMessage(notificationProperties.getMessageMdp());
            final List<Channel> channel = List.of(Channel.WEB);
            final String idLink = "";
            final Priority priority = Priority.HIGH;
            final TargetType targetType = TargetType.UID;
            notificationClient.sendNotification(title, message, idLink, uid, channel, priority, targetType);
            log.debug("Une notification pour changement de mot de passe de {} a été envoyée", uid);
        } catch (Exception e) {
            log.error("Erreur: la notification n'a pas pu être envoyée", e);
        }
    }

    public void notifEmailChange(UserDto userDto) {
        try {
            final String uid = userDto.getUid();
            final String title = notificationProperties.getTitleMail();
            final String message = buildMessage(notificationProperties.getMessageMail());
            final List<Channel> channel = List.of(Channel.WEB);
            final String idLink = "";
            final Priority priority = Priority.HIGH;
            final TargetType targetType = TargetType.UID;
            notificationClient.sendNotification(title, message, idLink, uid, channel, priority, targetType);
            log.debug("Une notification pour changement pour changement de mail {} a été envoyée", uid);
        } catch (Exception e) {
            log.error("Erreur: la notification n'a pas pu être envoyée", e);
        }
    }
}
