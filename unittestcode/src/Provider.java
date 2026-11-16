import java.util.ArrayList;
import java.util.List;

public class Provider {
    private String providerID;
    private String name;
    private List<String> availableTimeSlots = new ArrayList<>(); 
    private List<Service> servicesProvided = new ArrayList<>();  

    public Provider(String providerID, String name) {
        this.providerID = providerID;
        this.name = name;
    }

    public void addTimeSlot(String timeSlot) { availableTimeSlots.add(timeSlot); }
    public void addService(Service service) { servicesProvided.add(service); }

    public boolean checkAvailability(String timeSlot) {
        return availableTimeSlots.contains(timeSlot);
    }

    public boolean providesService(Service service) {
        return servicesProvided.contains(service);
    }

    public void removeTimeSlot(String timeSlot) {
        availableTimeSlots.remove(timeSlot);
    }

    public String getProviderID() { 
        return providerID; 
    }
    public String getName() { 
        return name; 
    }
}
