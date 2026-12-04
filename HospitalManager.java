
import java.util.ArrayList;

public class HospitalManager {

    ArrayList<Patient> patients = new ArrayList<>();
    ArrayList<Doctor> doctors = new ArrayList<>();
    ArrayList<Appointment> appointments = new ArrayList<>();
    ArrayList<MedicalRecord> records = new ArrayList<>();

    public void addPatient(Patient p) {
        for (Patient old : patients) {
            if (old.getPatientId() == p.getPatientId()) {
                System.out.println("Patient ID already exists!");
                return;
            }
        }
        patients.add(p);
        System.out.println("Patient registered successfully!");
    }

    public void addDoctor(Doctor d) {
        for (Doctor old : doctors) {
            if (old.getDoctorId() == d.getDoctorId()) {
                System.out.println("Doctor ID already exists!");
                return;
            }
        }
        doctors.add(d);
        System.out.println("Doctor added successfully!");
    }

    public void showPatients() {
        for (Patient p : patients) {
            System.out.println("----------------");
            p.displayPatient();
        }
    }

    public void showDoctors() {
        for (Doctor d : doctors) {
            System.out.println("----------------");
            d.displayDoctor();
        }
    }

    public Patient findPatient(int id) {
        for (Patient p : patients) {
            if (p.getPatientId() == id) {
                return p;
            }
        }
        return null;
    }

    public Doctor findDoctor(int id) {
        for (Doctor d : doctors) {
            if (d.getDoctorId() == id) {
                return d;
            }
        }
        return null;
    }

    public void bookAppointment(int id, int pid,
                                int did, String date) {
        Patient p = findPatient(pid);
        Doctor d = findDoctor(did);

        if (p != null && d != null) {
            appointments.add(
                new Appointment(id, p, d, date)
            );
            System.out.println("Appointment booked!");
        } else {
            System.out.println("Patient or doctor not found!");
        }
    }

    public void showAppointments() {
        for (Appointment a : appointments) {
            a.displayAppointment();
        }
    }

    public void addMedicalRecord(int pid,
                                 String diagnosis,
                                 String treatment) {
        Patient p = findPatient(pid);

        if (p != null) {
            records.add(
                new MedicalRecord(p, diagnosis, treatment)
            );
            System.out.println("Medical record added!");
        } else {
            System.out.println("Patient not found!");
        }
    }

    public void showMedicalRecords() {
        for (MedicalRecord r : records) {
            r.displayRecord();
        }
    }
}
