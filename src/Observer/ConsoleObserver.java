package Observer;

public class ConsoleObserver implements Observer {
    @Override
    public void update(String action, int id) {
        System.out.println("[Observer] Action: " + action + ", Book ID: " + id);
    }
}

