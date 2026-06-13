public class ComputeNode extends CloudResource {
    private int cpuCores;

    public ComputeNode(String resourceId, int cpuCores) {
        super(resourceId);
        this.cpuCores = cpuCores;
    }

    @Override
    public void allocateMemory(int gigabytes) {
        System.out.println("Allocating " + gigabytes + " GB RAM for " + cpuCores + " CPU cores.");
    }

    @Override
    public String generateHealthReport() {
        if (isActive) {
            return "Healthy";
        } else {
            return "Offline";
        }
    }

    @Override
    public int getUptime() {
        return 24;
    }
}
