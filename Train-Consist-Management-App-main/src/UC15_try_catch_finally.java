class CargoSafetyException extends RuntimeException {
    public CargoSafetyException(String msg) {
        super(msg);
    }
}

public class UC15_CargoCheck {
    public static void main(String[] args) {
        String shape = "Rectangular";
        String cargo = "Petroleum";

        try {
            if (shape.equals("Rectangular") && cargo.equals("Petroleum")) {
                throw new CargoSafetyException("Unsafe cargo assignment!");
            }
            System.out.println("Cargo Assigned Safely");
        } catch (CargoSafetyException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Operation Completed");
        }
    }
}