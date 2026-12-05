package hospital.medical;

public class Patient {

    private final String patientId;
    private final String name;
    private final String appointmentDate;
    private String diagnosis;
    private String treatment;

    public Patient(String patientId, String name, String appointmentDate) {
        this.patientId = patientId;
        this.name = name;
        this.appointmentDate = appointmentDate;
        this.diagnosis = "Not yet assessed";
        this.treatment = "None";
    }

    // PUBLIC: basic details that receptionists are allowed to see
    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    // PACKAGE-PRIVATE (no modifier): only classes inside hospital.medical, i.e. Doctor
    String getDiagnosis() {
        return diagnosis;
    }

    String getTreatment() {
        return treatment;
    }

    void updateMedicalInfo(String newDiagnosis, String newTreatment) {
        this.diagnosis = newDiagnosis;
        this.treatment = newTreatment;
    }
}
