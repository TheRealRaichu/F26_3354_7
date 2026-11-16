public interface ClinicDatabase {
    Service findService(String serviceID);
    Provider findProvider(String providerID);
}
