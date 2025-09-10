public class UNbuPhasa {
    private String subject = "RPL";
    private String name =  "Phasa";
    private double salary = 3000000;
    private int age = 30;

    // Constructor
    public UNbuPhasa(String subject, String name, double salary, int age) {
        this.subject = subject;
        this.name = name;
        this.salary = salary;
        this.age = age;
    }

    public UNbuPhasa() {
    }

    // Getter dan Setter
    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = "RPL";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = "Phasa";
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Method print
    public void print() {
        System.out.println("Teacher Info:");
        System.out.println("Name    : " + name);
        System.out.println("Subject : " + subject);
        System.out.println("Age     : " + age);
        System.out.println("Salary  : " + salary);
    }

    // Main untuk mengetes class Teacher
    public static void main(String[] args) {
        UNbuPhasa t1 = new UNbuPhasa("RPL", "Phasa", 5000000, 30);
        t1.print();

        // contoh update data lewat setter
        t1.setSalary(5500000);
        System.out.println("\nAfter salary update:");
        t1.print();
    }
}
