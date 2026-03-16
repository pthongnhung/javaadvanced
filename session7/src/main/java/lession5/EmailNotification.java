package lession5;

class EmailNotification implements NotificationService {

    public void send(String message, String recipient) {
        System.out.println("Gửi email tới " + recipient);
    }
}
