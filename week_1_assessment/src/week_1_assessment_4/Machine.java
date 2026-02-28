package week_1_assessment_4;

class Machine {

    private int machineId;
    private String machineType;
    private static int machineCount;
    static {
        System.out.println("Factory Monitoring System Started");
        machineCount = 0;
    }
    {
        System.out.println("Machine Object Created");
    }
    public Machine(int machineId, String machineType) {
        this.machineId = machineId;
        this.machineType = machineType;
        machineCount++;
    }
    public void displayDetails() {
        System.out.println(machineId + " " + machineType);
    }
    public static int getMachineCount() {
        return machineCount;
    }
}

