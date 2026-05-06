package dao;

import java.util.List;
import model.Notification;

/**
 *
 * @author Tessy
 */

public interface NotificationDao {

    void saveNotification(Notification notification);

    void updateNotification(Notification notification);

    void deleteNotification(Notification notification);

    Notification findNotificationById(Integer notificationId);

    Notification findByOtpCode(String otpCode);

    List<Notification> findAllNotifications();
}