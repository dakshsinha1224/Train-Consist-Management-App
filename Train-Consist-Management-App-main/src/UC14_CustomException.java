class InvalidCapacityException extends Exception {
    public InvalidCapacityException(String msg) {
        super(msg);
    }
}

class PassengerBogie {
    int capacity;

    PassengerBogie(int capacity) throws InvalidCapacityException {
        if (capacity <= 0) {
            throw new InvalidCapacityException("Capacity must be > 0");
        }
        this.capacity = capacity;
    }
}

public class UC14_Test {
    public static void main(String[] args) {
        try {
            PassengerBogie b = new PassengerBogie(-5);
        } catch (InvalidCapacityException e) {
            System.out.println(e.getMessage());
        }
    }
}