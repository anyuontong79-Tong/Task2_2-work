package hospital.app;

import hospital.admin.Administrator;
import hospital.medical.Doctor;
import hospital.medical.Patient;
import hospital.reception.Receptionist;

public class Main {

    public static void main(String[] args) {
        System.out.println("===== Private Hospital Patient Records System =====");

        Doctor doctor = new Doctor("Dr. Okello", "DOC-001");
        Receptionist receptionist = new Receptionist("Nakato Ruth", "REC-001");
        Administrator admin = new Administrator("Mugisha Peter", "ADM-001");

        Patient patient1 = new Patient("P-1001", "Akello Mary", "2026-10-12");
        Patient patient2 = new Patient("P-1002", "Ssemakula John", "2026-10-13");

        System.out.println("\n--- Receptionist: basic details only ---");
        receptionist.viewBasicDetails(patient1);

        System.out.println("\n--- Doctor: access and update medical information ---");
        doctor.updateMedicalInfo(patient1, "Malaria", "Artemether-lumefantrine course");
        doctor.updateMedicalInfo(patient2, "Hypertension", "Lifestyle review and follow-up");
        doctor.viewMedicalInfo(patient1);

        System.out.println("\n--- Administrator: financial records ---");
        admin.billPatient(patient1, 150000);
        admin.billPatient(patient2, 220000);
        admin.recordPayment(patient1, 150000);
        admin.recordPayment(patient2, 100000);
        admin.printFinancialSummary();

      
    }
}
