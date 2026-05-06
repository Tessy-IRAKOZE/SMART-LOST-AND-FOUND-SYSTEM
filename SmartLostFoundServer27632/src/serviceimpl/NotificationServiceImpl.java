package serviceimpl;

import dao.NotificationDao;
import daoimpl.NotificationDaoImpl;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Notification;
import service.NotificationService;

/**
 *
 * @author Tessy
 */

public class NotificationServiceImpl extends UnicastRemoteObject implements NotificationService {

    private NotificationDao notificationDao = new NotificationDaoImpl();

    public NotificationServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public String saveNotification(Notification notification) throws RemoteException {

        if (notification.getOtpCode() == null || notification.getOtpCode().trim().isEmpty()) {
            return "OTP code is required";
        }

        notificationDao.saveNotification(notification);
        return "Notification saved successfully";
    }

    @Override
    public String updateNotification(Notification notification) throws RemoteException {

        if (notification.getNotificationId() == null) {
            return "Notification ID is required for update";
        }

        notificationDao.updateNotification(notification);
        return "Notification updated successfully";
    }

    @Override
    public String deleteNotification(Integer notificationId) throws RemoteException {

        Notification notification = notificationDao.findNotificationById(notificationId);

        if (notification == null) {
            return "Notification not found";
        }

        notificationDao.deleteNotification(notification);
        return "Notification deleted successfully";
    }

    @Override
    public Notification getNotificationById(Integer notificationId) throws RemoteException {
        return notificationDao.findNotificationById(notificationId);
    }

    @Override
    public Notification getByOtpCode(String otpCode) throws RemoteException {
        return notificationDao.findByOtpCode(otpCode);
    }

    @Override
    public List<Notification> getAllNotifications() throws RemoteException {
        return notificationDao.findAllNotifications();
    }
}