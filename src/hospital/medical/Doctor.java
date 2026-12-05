package hospital.medical;

import hospital.common.Staff;

public class Doctor extends Staff {

    public Doctor(String name, String staffId) {
        super(name, staffId);
    }

    @Override
    public String getRole() {
        return "Doctor";
    }

    public void viewMedicalInfo(Patient patient) {
        System.out.println("Patient   : " + patient.getName());
        System.out.println("Diagnosis : " + patient.getDiagnosis());
        System.out.println("Treatment : " + patient.getTreatment());
        logAction("viewed medical record of " + patient.getName());
    }

    public void updateMedicalInfo(Patient patient, String diagnosis, String treatment) {
        patient.updateMedicalInfo(diagnosis, treatment);
        logAction("updated medical record of " + patient.getName());
    }
}
