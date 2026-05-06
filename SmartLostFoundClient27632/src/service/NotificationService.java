package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Notification;

/**
 *
 * @author Tessy
 */

public interface NotificationService extends Remote {

    String saveNotification(Notification notification) throws RemoteException;

    String updateNotification(Notification notification) throws RemoteException;

    String deleteNotification(Integer notificationId) throws RemoteException;

    Notification getNotificationById(Integer notificationId) throws RemoteException;

    Notification getByOtpCode(String otpCode) throws RemoteException;

    List<Notification> getAllNotifications() throws RemoteException;
}