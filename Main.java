
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HospitalManager hm = new HospitalManager();

        Pharmacy pharmacy =
            new Pharmacy("Paracetamol", 100, 10);

        int choice;

        do {
            System.out.println("\n===== ADVANCED HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Add Doctor");
            System.out.println("4. View Doctors");
            System.out.println("5. Book Appointment");
            System.out.println("6. View Appointments");
            System.out.println("7. Generate Bill");
            System.out.println("8. View Pharmacy");
            System.out.println("9. Sell Medicine");
            System.out.println("10. Add Medical Record");
            System.out.println("11. View Medical Records");
            System.out.println("12. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Patient ID: ");
                    int pid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Patient Name: ");
                    String pname = sc.nextLine();

                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Disease: ");
                    String disease = sc.nextLine();

                    if (pid <= 0 || age <= 0) {
                        System.out.println("Invalid details!");
                        break;
                    }

                    hm.addPatient(
                        new Patient(pid, pname, age, disease)
                    );
                    break;

                case 2:
                    hm.showPatients();
                    break;

                case 3:
                    System.out.print("Doctor ID: ");
                    int did = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Doctor Name: ");
                    String dname = sc.nextLine();

                    System.out.print("Specialization: ");
                    String specialization = sc.nextLine();

                    if (did <= 0) {
                        System.out.println("Invalid doctor ID!");
                        break;
                    }

                    hm.addDoctor(
                        new Doctor(did, dname, specialization)
                    );
                    break;

                case 4:
                    hm.showDoctors();
                    break;

                case 5:
                    System.out.print("Appointment ID: ");
                    int aid = sc.nextInt();

                    System.out.print("Patient ID: ");
                    int patientId = sc.nextInt();

                    System.out.print("Doctor ID: ");
                    int doctorId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Appointment Date: ");
                    String date = sc.nextLine();

                    hm.bookAppointment(
                        aid, patientId, doctorId, date
                    );
                    break;

                case 6:
                    hm.showAppointments();
                    break;

                case 7:
                    System.out.print("Consultation Fee: ");
                    double consultation = sc.nextDouble();

                    System.out.print("Medicine Fee: ");
                    double medicine = sc.nextDouble();

                    System.out.print("Room Fee: ");
                    double room = sc.nextDouble();

                    if (consultation < 0 || medicine < 0 ||
                        room < 0) {
                        System.out.println("Invalid fee!");
                        break;
                    }

                    Billing bill = new Billing(
                        consultation, medicine, room
                    );

                    bill.displayBill();
                    break;

                case 8:
                    pharmacy.displayMedicine();
                    break;

                case 9:
                    System.out.print("Quantity to sell: ");
                    pharmacy.sellMedicine(sc.nextInt());
                    break;

                case 10:
                    System.out.print("Patient ID: ");
                    int recordId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Diagnosis: ");
                    String diagnosis = sc.nextLine();

                    System.out.print("Treatment: ");
                    String treatment = sc.nextLine();

                    hm.addMedicalRecord(
                        recordId, diagnosis, treatment
                    );
                    break;

                case 11:
                    hm.showMedicalRecords();
                    break;

                case 12:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 12);

        sc.close();
    }
}
