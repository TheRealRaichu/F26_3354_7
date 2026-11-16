import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class StudentPatient extends User {
    private String name;
    private List<Appointment> appointments = new ArrayList<>();
    private ClinicDatabase clinicDatabase;

    public StudentPatient(String studentID, String name, ClinicDatabase clinicDatabase) {
        super(studentID);
        this.name = name;
        this.clinicDatabase = clinicDatabase;
    }

    // books an appointment if the provider offers the service and the time slot is valid and open
    public Appointment bookAppointment(String serviceID, String providerID, String timeSlot) {
        Service service = clinicDatabase.findService(serviceID);
        Provider provider = clinicDatabase.findProvider(providerID);
        if (service == null || provider == null) 
            throw new IllegalArgumentException("Service or provider not found.");

        if (!provider.providesService(service))
            throw new IllegalArgumentException("Provider does not offer this service.");
 
        Date appointmentDateTime;
        try {
            appointmentDateTime = new SimpleDateFormat("yyyy-MM-dd HH:mm").parse(timeSlot);
        } catch (ParseException e) {
            throw new IllegalArgumentException("Invalid time slot format.");
        }
        if (appointmentDateTime.before(new Date()))
            throw new IllegalArgumentException("Time slot has already passed.");

        if (!provider.checkAvailability(timeSlot))
            throw new IllegalArgumentException("Time slot is not available.");

        Appointment appointment = new Appointment(this, service, provider, appointmentDateTime, timeSlot);
        appointment.confirmBooking();
        appointments.add(appointment);
        return appointment;
    }

    public String getName() { 
        return name; 
    }
    public List<Appointment> getAppointments() { 
        return appointments; 
    }
}
