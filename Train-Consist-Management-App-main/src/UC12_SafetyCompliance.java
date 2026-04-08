import java.util.*;

class Bogie {
    String type;
    String cargo;

    Bogie(String type, String cargo) {
        this.type = type;
        this.cargo = cargo;
    }
}

public class UC12_SafetyCheck {
    public static void main(String[] args) {
        List<Bogie> bogies = Arrays.asList(
                new Bogie("Cylindrical", "Petroleum"),
                new Bogie("Rectangular", "Coal")
        );

        boolean isSafe = bogies.stream().allMatch(b ->
                (b.type.equals("Cylindrical") && b.cargo.equals("Petroleum")) ||
                        (!b.type.equals("Cylindrical"))
        );

        System.out.println("Safety Compliance: " + isSafe);
    }
}