import java.util.*;

abstract class MemberShip {
    public String ID;
    public String Name;
    public int Months;
    protected String planType;

    MemberShip(String ID, String Name, int Months, String planType) {
        this.ID = ID;
        this.Name = Name;
        this.Months = Months;
        this.planType = planType;
    }

    public abstract double calculateFee();

    public void freeze(int days) {
        System.out.println(Name + " : freezing not available for " + planType);
    }

    public void display() {
        System.out.printf("Created : %s %s %s %d month(s) Rs. %.2f%n", ID, Name, planType, Months, calculateFee());
    }
}

class MonthlyMemberShip extends MemberShip {
    private double monthlyRate;

    MonthlyMemberShip(String ID, String Name, int Months, double monthlyRate) {
        super(ID, Name, Months, "BASIC");
        this.monthlyRate = monthlyRate;
    }

    @Override
    public double calculateFee() {
        return Months * monthlyRate;
    }
}

class PremiumMemberShip extends MemberShip {
    private double fees;
    private int frozenDays = 0;
    private static final int MAX_FREEZE_DAYS = 30;

    PremiumMemberShip(String ID, String Name, int Months, double fees) {
        super(ID, Name, Months, "PREMIUM");
        this.fees = fees;
    }

    @Override
    public double calculateFee() {
        double total = Months * fees;
        if (Months >= 6) {
            total = total * 0.90; 
        }
        return total;
    }

    @Override
    public void freeze(int days) {
        int remaining = MAX_FREEZE_DAYS - frozenDays;
        if (days > remaining) {
            System.out.println(Name + ": Freeze limit exceeded: only " + remaining + " day(s) left");
        } else {
            frozenDays += days;
            System.out.println(Name + ": frozen " + days + " day(s)");
        }
    }
}

public class Gym {
    private static int counter = 0;
    private static int createdCount = 0;
    private static double totalFees = 0.0;

    public static MemberShip createMembership(String name, String type, int months) {
        if (months < 1 || months > 24) {
            System.out.println(" Rejected: Invalid duration: " + months + " (allowed 1 to 24) ");
            return null;
        }

        counter++;
        String id = String.format("FC%03d ", counter);
        MemberShip m;

        if (type.equalsIgnoreCase("BASIC")) {
            m = new MonthlyMemberShip(id, name, months, 1000.0);
        } 
        else {
            m = new PremiumMemberShip(id, name, months, 2500.0);
        }

        createdCount++;
        totalFees += m.calculateFee();
        m.display();
        return m;
    }

    public static void main(String[] args) {
        MemberShip m1 = createMembership("Asha", "BASIC", 3);
        MemberShip m2 = createMembership("Ravi", "BASIC", 1);
        MemberShip m3 = createMembership("Meera", "PREMIUM", 6);
        MemberShip m4 = createMembership("Karan", "PREMIUM", 12);
        MemberShip m5 = createMembership("InvalidUser", "BASIC", 0);

        if (m3 != null) {
            m3.freeze(20);
            m3.freeze(15); 
        }
        if (m4 != null) {
            m4.freeze(30);
        }
        if (m1 != null) {
            m1.freeze(10);
        }

        System.out.println("Memberships created: " + createdCount);
        System.out.printf("Total fees: Rs. %.2f%n", totalFees);
    }
}

