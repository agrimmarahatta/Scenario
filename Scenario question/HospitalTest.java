class Patient {
    String patientName;
    int age;
    int daysAdmitted;
    double dailyCharge;
    
    Patient(String patientName, int age, int daysAdmitted, double dailyCharge) {
        this.patientName = patientName;
        this.age = age;
        this.daysAdmitted = daysAdmitted;
        this.dailyCharge = dailyCharge;
    }
    
    double calculateTotalBill() {
        double total = daysAdmitted * dailyCharge;
        if (daysAdmitted > 7) {
            total = total * 0.90;
        }
        return total;
    }
    
    void displayDetails() {
        System.out.println("Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Days Admitted: " + daysAdmitted);
        System.out.println("Daily Charge: Rs. " + dailyCharge);
    }
}

public class HospitalTest {
    public static void main(String[] args) {
        
        Patient p1 = new Patient ("Ram", 38, 4, 3000);
        Patient p2 = new Patient ("Gopal", 44, 8, 5000);
        
        System.out.println("--- Patient 1 ---");
        p1.displayDetails();
        System.out.println("Total Bill: Rs. " + p1.calculateTotalBill());
        
        System.out.println("\n--- Patient 2 ---");
        p2.displayDetails();
        System.out.println ("Total Bill: Rs. " + p2.calculateTotalBill());
    }
}