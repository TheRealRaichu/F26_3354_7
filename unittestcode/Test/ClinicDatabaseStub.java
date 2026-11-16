import java.util.HashMap;
import java.util.Map;

public class ClinicDatabaseStub implements ClinicDatabase {
    private Map<String, Service> services = new HashMap<>();
    private Map<String, Provider> providers = new HashMap<>();

    public void addService(Service service) { 
        services.put(service.getServiceID(), service); 
    }
    public void addProvider(Provider provider) { 
        providers.put(provider.getProviderID(), provider); 
    }

    @Override
    public Service findService(String serviceID) { 
        return services.get(serviceID); 
    }

    @Override
    public Provider findProvider(String providerID) { 
        return providers.get(providerID); 
    }
}
 