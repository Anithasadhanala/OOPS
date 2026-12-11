package org.jarwar.Basics.CreationalPatterns;

public class Factory {
    public static void main(String[] args) {
        NotificationFactory notificationFactory = new NotificationFactory();
        Notification notification = notificationFactory.createNotification("SMS");
        notification.notifyUser();

    }
    

    // we are using static subclasses because, 
    // As long as we dont use instance members of outer classs, we can use static inner classes.
    // we needed instance of outer class to create instance of inner class, but if we use static inner class, we can create instance of inner class without creating instance of outer class.
    public static class NotificationFactory {

        public Notification createNotification(String type) {
            if (type == null || type.isEmpty())
                return null;
            if ("SMS".equals(type)) {
                return new SMSNotification();
            } else if ("EMAIL".equals(type)) {
                return new EmailNotification();
            } else if ("PUSH".equals(type)) {
                return new PushNotification();
            }
            return null;
        }
    }

    // interface is implicitly static if it is under a class, so we can use static keyword or not, it will be same.
    public interface Notification {
        void notifyUser();
    }

    public static class SMSNotification implements Notification {

        @Override
        public void notifyUser() {
            System.out.println("Sending an SMS notification");
        }
    }

    public static class EmailNotification implements Notification {

        @Override
        public void notifyUser() {
            System.out.println("Sending an Emial notification");
        }
    }


    public static class PushNotification implements Notification {

        @Override
        public void notifyUser() {
            System.out.println("Sending an Push notification");
        }
    }


}
