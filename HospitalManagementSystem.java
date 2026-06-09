import java.util.ArrayList;
import java.util.Scanner;

class Patient {
    int id;
    String name;
    int age;
    String disease;

    Patient(int id, String name, int age, String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }
}

class Doctor {
    int id;
    String name;
    String specialization;

    Doctor(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }
}

class Appointment {
    int patientId;
    int doctorId;
    String date;

    Appointment(int patientId, int doctorId, String date) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
    }
}

public class HospitalManagementSystem {

    static ArrayList<Patient> patients = new ArrayList<>();
    static ArrayList<Doctor> doctors = new ArrayList<>();
    static ArrayList<Appointment> appointments = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n========== HOSPITAL MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Add Doctor");
            System.out.println("4. View Doctors");
            System.out.println("5. Book Appointment");
            System.out.println("6. View Appointments");
            System.out.println("7. Exit");

            System.out.print("Enter Your Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addPatient();
                    break;

                case 2:
                    viewPatients();
                    break;

                case 3:
                    addDoctor();
                    break;

                case 4:
                    viewDoctors();
                    break;

                case 5:
                    bookAppointment();
                    break;

                case 6:
                    viewAppointments();
                    break;

                case 7:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // Add Patient
    static void addPatient() {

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

        patients.add(new Patient(id, name, age, disease));

        System.out.println("Patient Added Successfully!");
    }

    // View Patients
    static void viewPatients() {

        if (patients.isEmpty()) {
            System.out.println("No Patients Found!");
            return;
        }

        System.out.println("\n------ Patients List ------");

        for (Patient p : patients) {

            System.out.println(
                    "ID: " + p.id +
                    " | Name: " + p.name +
                    " | Age: " + p.age +
                    " | Disease: " + p.disease
            );
        }
    }

    // Add Doctor
    static void addDoctor() {

        System.out.print("Enter Doctor ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Doctor Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        doctors.add(new Doctor(id, name, specialization));

        System.out.println("Doctor Added Successfully!");
    }

    // View Doctors
    static void viewDoctors() {

        if (doctors.isEmpty()) {
            System.out.println("No Doctors Found!");
            return;
        }

        System.out.println("\n------ Doctors List ------");

        for (Doctor d : doctors) {

            System.out.println(
                    "ID: " + d.id +
                    " | Name: " + d.name +
                    " | Specialization: " + d.specialization
            );
        }
    }

    // Book Appointment
    static void bookAppointment() {

        System.out.print("Enter Patient ID: ");
        int patientId = sc.nextInt();

        System.out.print("Enter Doctor ID: ");
        int doctorId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Appointment Date: ");
        String date = sc.nextLine();

        appointments.add(new Appointment(patientId, doctorId, date));

        System.out.println("Appointment Booked Successfully!");
    }

    // View Appointments
    static void viewAppointments() {

        if (appointments.isEmpty()) {
            System.out.println("No Appointments Found!");
            return;
        }

        System.out.println("\n------ Appointment List ------");

        for (Appointment a : appointments) {

            System.out.println(
                    "Patient ID: " + a.patientId +
                    " | Doctor ID: " + a.doctorId +
                    " | Date: " + a.date
            );
        }
    }
}