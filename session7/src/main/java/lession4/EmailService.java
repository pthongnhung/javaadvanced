package lession4;

class EmailService implements NotificationService {

    @Override
    public void send(String message, String recipient) {

        System.out.println("Gửi Email tới " + recipient + ": " + message);

    }

}