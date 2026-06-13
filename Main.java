public class Main {
    public static void main(String[] args) {
        DatacenterConfig.printSop();

        ComputeNode node1 = new ComputeNode("C-01", 16);
        DatabaseNode dbNode1 = new DatabaseNode("DB-01", 1024);

        CloudResource[] resources = { node1, dbNode1 };
        for (CloudResource resource : resources) {
            resource.togglePower();
            resource.allocateMemory(32);
            System.out.println(resource.generateHealthReport());
        }
    }
}
