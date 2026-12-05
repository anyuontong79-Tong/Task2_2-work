package hospital.reception;

import hospital.common.Staff;
import hospital.medical.Patient;

public class Receptionist extends Staff {

    public Receptionist(String name, String staffId) {
        super(name, staffId);
    }

    @Override
    public String getRole() {
        return "Receptionist";
    }

    public void viewBasicDetails(Patient patient) {
        System.out.println("Patient     : " + patient.getName());
        System.out.println("Appointment : " + patient.getAppointmentDate());
        logAction("viewed basic details of " + patient.getName());

        // patient.getDiagnosis();   // COMPILE ERROR: package-private in hospital.medical
    }
}
