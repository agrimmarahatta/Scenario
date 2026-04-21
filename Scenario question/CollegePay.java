public class CollegePay {
    public static void main(String[] args) {
        
        Teacher prof = new Teacher(105, "Arya Pokhrel", 4000.0, "Java Programming", 3000.0);
        System.out.println("--- Teacher Details ---");
        System.out.println("Name: " + prof.name);
        System.out.println("Annual Salary (with bonus): $" + prof.calculateAnnualSalary());
        
        Staff assistant = new Staff(204, "Ram Dhakal", 0.0, 170, 30.0);
        System.out.println("\n--- Staff Details ---");
        System.out.println("Name: " + assistant.name);
        System.out.println("Staff Salary: $" + assistant.calculateSalary());
    
        System.out.println("\n--- Institution Info ---");
        System.out.println("College Name: " + Person.collegeName);
    }
}