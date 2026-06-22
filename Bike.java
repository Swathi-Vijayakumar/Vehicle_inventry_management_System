

public class Bike extends TwoWheeler {

    private int numberOfGears;
    private String bikeType;
    private boolean hasKickStart;
    private boolean hasSelfStart;

    public int getNumberOfGears() {
        return numberOfGears;
    }

    public void setNumberOfGears(int numberOfGears) {
        this.numberOfGears = numberOfGears;
    }

    public String getBikeType() {
        return bikeType;
    }

    public void setBikeType(String bikeType) {
        this.bikeType = bikeType;
    }

    public boolean isHasKickStart() {
        return hasKickStart;
    }

    public void setHasKickStart(boolean hasKickStart) {
        this.hasKickStart = hasKickStart;
    }

    public boolean isHasSelfStart() {
        return hasSelfStart;
    }

    public void setHasSelfStart(boolean hasSelfStart) {
        this.hasSelfStart = hasSelfStart;
    }

    @Override
    public void displayDetails() {

        super.displayDetails(); 

        System.out.printf("%-25s: %s%n", "Bike Type", bikeType);
        System.out.printf("%-25s: %d%n", "Number Of Gears", numberOfGears);
        System.out.printf("%-25s: %-3s%n", "Kick Start Available", hasKickStart ? "Yes" : "No");
        System.out.printf("%-25s: %-3s%n", "Self Start Available", hasSelfStart ? "Yes" : "No");

        System.out.println("----------------------------------------------------");
    }
}
