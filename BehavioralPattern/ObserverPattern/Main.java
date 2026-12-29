package BehavioralPattern.ObserverPattern;

import java.util.ArrayList;
import java.util.List;

interface Observer {
    void update(String status);
}

interface Subject {
    void attach(Observer observer);
    void detach(Observer observer);
    void notifyObservers();
}

class Order implements Subject {
    private String status;
    private List<Observer> observers = new ArrayList<>();

    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(status);
        }
    }

    public void setStatus(String status) {
        this.status = status;
        notifyObservers();
    }
}

class EmailNotification implements Observer {
    @Override
    public void update(String status) {
        System.out.println(
            "Email: Status pesanan " + status
        );
    }
}

class SMSNotification implements Observer {
    @Override
    public void update(String status) {
        System.out.println(
            "SMS: Status pesanan " + status
        );
    }
}

public class Main {
    public static void main(String[] args) {
        Order order = new Order();

        Observer email = new EmailNotification();
        Observer sms = new SMSNotification();

        order.attach(email);
        order.attach(sms);

        order.setStatus("Diproses");
        order.setStatus("Dikirim");

        order.detach(sms);

        order.setStatus("Diterima");
    }
}