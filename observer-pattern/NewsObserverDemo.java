// File: NewsObserverDemo.java
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/** 1) Observer contract: anything that wants updates implements this. */
interface Observer {
    void update(String headline);
}

/** 2) Subject contract: allows observers to subscribe/unsubscribe + notification hook. */
interface Subject {
    void register(Observer o);
    void unregister(Observer o);
    void notifyObservers(String headline);
}

/** 3) Concrete Subject: holds a list of observers and broadcasts headlines. */
class NewsAgency implements Subject {
    private final List<Observer> observers = new CopyOnWriteArrayList<>();

    @Override
    public void register(Observer o) {
        observers.add(o);
    }

    @Override
    public void unregister(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers(String headline) {
        for (Observer o : observers) {
            o.update(headline);
        }
    }

    // Convenience method: publish a new headline (state change)
    public void publish(String headline) {
        System.out.println("\n[Agency] BREAKING: " + headline);
        notifyObservers(headline);
    }
}

/** 4) Concrete Observers: different apps react in their own way. */
class MobileApp implements Observer {
    private final String name;

    public MobileApp(String name) { this.name = name; }

    @Override
    public void update(String headline) {
        System.out.println("📱 " + name + " push: " + headline);
    }
}

class EmailClient implements Observer {
    private final String address;

    public EmailClient(String address) { this.address = address; }

    @Override
    public void update(String headline) {
        System.out.println("✉️  Email to " + address + ": Headline — \"" + headline + "\"");
    }
}

/** 5) Client: wires subject+observers, triggers a few events. */
public class NewsObserverDemo {
    public static void main(String[] args) {
        NewsAgency agency = new NewsAgency();

        Observer phone = new MobileApp("DailyBuzz");
        Observer mail  = new EmailClient("reader@example.com");

        // subscribe
        agency.register(phone);
        agency.register(mail);

        // publish a couple of headlines
        agency.publish("New Java LTS released!");
        agency.publish("Space agency announces lunar mission.");

        // unsubscribe one observer and publish again
        agency.unregister(mail);
        agency.publish("Local team wins the championship!");
    }
}
