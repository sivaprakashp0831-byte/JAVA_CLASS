
import java.util.Scanner;

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Patient extends Person {
    int patientId;
    String disease;
    String doctorName;

    Patient(int patientId, String name, int age,
            String disease, String doctorName) {

        super(name, age);
        this.patientId = patientId;
        this.disease = disease;
        this.doctorName = doctorName;
    }

    void display() {
        System.out.println("\nPatient ID: " + patientId);
        displayPerson();
        System.out.println("Disease: " + disease);
        System.out.println("Doctor Name: " + doctorName);
    }
}

public class hospital_management{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of patients: ");
        int n = sc.nextInt();
        sc.nextLine();

        Patient patients[] = new Patient[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter Patient " + (i + 1) + " Details");

            System.out.print("Enter Patient ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Patient Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Disease: ");
            String disease = sc.nextLine();

            System.out.print("Enter Doctor Name: ");
            String doctor = sc.nextLine();

            patients[i] = new Patient(id, name, age,
                                      disease, doctor);
        }

        System.out.println("\n===== HOSPITAL DETAILS =====");

        for (int i = 0; i < n; i++) {
            patients[i].display();
        }

        sc.close();
    }
}
