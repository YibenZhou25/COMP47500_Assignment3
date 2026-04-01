package model;

/**
 * Patient record for the emergency triage system.
 * Higher severity means higher priority.
 * If severity is equal, earlier arrival gets higher priority.
 */
public class Patient {
    private final String patientId;
    private final String name;
    private final int severityLevel;
    private final long arrivalOrder;

    public Patient(String patientId, String name, int severityLevel, long arrivalOrder) {
        if (patientId == null || patientId.isBlank()) {
            throw new IllegalArgumentException("Patient ID must not be blank.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank.");
        }
        if (severityLevel < 1 || severityLevel > 10) {
            throw new IllegalArgumentException("Severity level must be between 1 and 10.");
        }

        this.patientId = patientId;
        this.name = name;
        this.severityLevel = severityLevel;
        this.arrivalOrder = arrivalOrder;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getSeverityLevel() {
        return severityLevel;
    }

    public long getArrivalOrder() {
        return arrivalOrder;
    }

    @Override
    public String toString() {
        return "Patient{id='" + patientId + "', name='" + name
                + "', severity=" + severityLevel
                + ", arrivalOrder=" + arrivalOrder + "}";
    }
}
