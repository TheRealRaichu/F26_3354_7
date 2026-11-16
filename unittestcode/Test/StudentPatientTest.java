import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StudentPatientTest {
    private ClinicDatabaseStub database;
    private StudentPatient student;
    private Provider providerA;

    @BeforeEach
    public void setUp() {
        database = new ClinicDatabaseStub();

        Service allergyVisit = new Service("S1", "Allergy Visit");
        Service counseling = new Service("S2", "Counseling Session");
        database.addService(allergyVisit);
        database.addService(counseling);

        providerA = new Provider("P1", "Dr. A");
        providerA.addService(allergyVisit);
        providerA.addTimeSlot("2027-11-02 10:00");
        providerA.addTimeSlot("2027-11-02 11:00");
        providerA.addTimeSlot("2020-01-15 09:00");
        database.addProvider(providerA);

        student = new StudentPatient("2021001234", "Student One", database);
    }

    @Test
    @DisplayName("TC-1: Valid booking is confirmed and the slot is no longer available")
    public void tc1_validBookingIsConfirmed() {
        Appointment appointment = student.bookAppointment("S1", "P1", "2027-11-02 10:00");

        assertEquals("CONFIRMED", appointment.getStatus());
        assertEquals(student, appointment.getStudent());
        assertEquals("S1", appointment.getService().getServiceID());
        assertEquals("P1", appointment.getProvider().getProviderID());
        assertEquals(1, student.getAppointments().size());
        assertFalse(providerA.checkAvailability("2027-11-02 10:00"));
    }

    @Test
    @DisplayName("TC-2: Booking a slot that is already taken is rejected")
    public void tc2_takenSlotIsRejected() {
        StudentPatient otherStudent = new StudentPatient("2021005678", "Student Two", database);
        otherStudent.bookAppointment("S1", "P1", "2027-11-02 10:00");

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> student.bookAppointment("S1", "P1", "2027-11-02 10:00"));
        assertEquals("Time slot is not available.", error.getMessage());
        assertTrue(student.getAppointments().isEmpty());
    }

    @Test
    @DisplayName("TC-3: Provider who does not offer the service is rejected")
    public void tc3_providerWithoutServiceIsRejected() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> student.bookAppointment("S2", "P1", "2027-11-02 11:00"));
        assertEquals("Provider does not offer this service.", error.getMessage());
        assertTrue(student.getAppointments().isEmpty());
        assertTrue(providerA.checkAvailability("2027-11-02 11:00"));
    }

    @Test
    @DisplayName("TC-4: Time slot that has already passed is rejected")
    public void tc4_pastSlotIsRejected() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> student.bookAppointment("S1", "P1", "2020-01-15 09:00"));
        assertEquals("Time slot has already passed.", error.getMessage());
        assertTrue(student.getAppointments().isEmpty());
    }
}
