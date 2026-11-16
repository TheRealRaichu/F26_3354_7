import java.util.Date;

public class Appointment {
    private Date appointmentDateTime;
    private String status;   
    private StudentPatient student;
    private Service service;          
    private Provider provider;       
    private String timeSlot;

    public Appointment(StudentPatient student, Service service, Provider provider,
                       Date appointmentDateTime, String timeSlot) {
        this.student = student;
        this.service = service;
        this.provider = provider;
        this.appointmentDateTime = appointmentDateTime;
        this.timeSlot = timeSlot;
        this.status = "PENDING";
    }
 
    public boolean confirmBooking() {
        status = "CONFIRMED";
        provider.removeTimeSlot(timeSlot);
        return true;
    }

    public Date getAppointmentDateTime() { 
        return appointmentDateTime; 
    }
    public String getStatus() { 
        return status; 
    }
    public StudentPatient getStudent() { 
        return student; 
    }
    public Service getService() { 
        return service; 
    }
    public Provider getProvider() {
        return provider; 
    }
}
