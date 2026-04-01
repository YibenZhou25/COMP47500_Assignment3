package service;

import core.BinaryMaxHeap;
import model.Patient;

import java.util.Comparator;
import java.util.NoSuchElementException;

/**
 * Emergency room service built on top of a max heap.
 */
public class EmergencyRoomSystem {

    private static final int DEFAULT_CAPACITY = 16;

    private long nextArrivalOrder = 1;

    private final BinaryMaxHeap<Patient> waitingQueue =
            new BinaryMaxHeap<Patient>(
                    new Comparator<Patient>() {
                        @Override
                        public int compare(Patient p1, Patient p2) {
                            int severityCompare = Integer.compare(p1.getSeverityLevel(), p2.getSeverityLevel());
                            if (severityCompare != 0) {
                                return severityCompare;
                            }

                            return Long.compare(p2.getArrivalOrder(), p1.getArrivalOrder());
                        }
                    },
                    DEFAULT_CAPACITY
            );

    public void registerPatient(String patientId, String name, int severityLevel) {
        Patient patient = new Patient(patientId, name, severityLevel, nextArrivalOrder++);
        waitingQueue.insert(patient);
    }

    public Patient nextPatient() {
        if (waitingQueue.isEmpty()) {
            throw new NoSuchElementException("No patients are waiting.");
        }
        return waitingQueue.extractMax();
    }

    public Patient peekNextPatient() {
        if (waitingQueue.isEmpty()) {
            throw new NoSuchElementException("No patients are waiting.");
        }
        return waitingQueue.peek();
    }

    public int waitingCount() {
        return waitingQueue.size();
    }

    public boolean hasPatients() {
        return !waitingQueue.isEmpty();
    }

    public void clearAll() {
        waitingQueue.clear();
        nextArrivalOrder = 1;
    }
}