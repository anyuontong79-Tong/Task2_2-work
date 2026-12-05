package hospital.admin;

// No 'public' keyword: this class is package-private and invisible outside hospital.admin
class FinancialRecord {

    private final String patientId;
    private double amountBilled;
    private double amountPaid;

    FinancialRecord(String patientId) {
        this.patientId = patientId;
    }

    void addBill(double amount) {
        amountBilled += amount;
    }

    void addPayment(double amount) {
        amountPaid += amount;
    }

    String getPatientId() {
        return patientId;
    }

    double getAmountBilled() {
        return amountBilled;
    }

    double getAmountPaid() {
        return amountPaid;
    }

    double getBalance() {
        return amountBilled - amountPaid;
    }
}
