package hospital.admin;

import hospital.common.Staff;
import hospital.medical.Patient;

import java.util.LinkedHashMap;
import java.util.Map;

public class Administrator extends Staff {

    private final Map<String, FinancialRecord> records = new LinkedHashMap<>();

    public Administrator(String name, String staffId) {
        super(name, staffId);
    }

    @Override
    public String getRole() {
        return "Administrator";
    }

    public void billPatient(Patient patient, double amount) {
        getOrCreateRecord(patient).addBill(amount);
        logAction("billed " + patient.getName() + " UGX " + String.format("%,.0f", amount));
    }

    public void recordPayment(Patient patient, double amount) {
        getOrCreateRecord(patient).addPayment(amount);
        logAction("recorded payment from " + patient.getName() + " UGX " + String.format("%,.0f", amount));
    }

    public void printFinancialSummary() {
        System.out.println("Patient ID   Billed (UGX)   Paid (UGX)   Balance (UGX)");
        for (FinancialRecord record : records.values()) {
            System.out.printf("%-10s %,14.0f %,12.0f %,15.0f%n", record.getPatientId(),
                    record.getAmountBilled(), record.getAmountPaid(), record.getBalance());
        }
    }

    private FinancialRecord getOrCreateRecord(Patient patient) {
        return records.computeIfAbsent(patient.getPatientId(), FinancialRecord::new);
    }
}
