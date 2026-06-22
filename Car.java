

public class Car extends FourWheeler {

    private String bodyType;
    private String engineType;
    private boolean hasAC;
    private boolean hasSunroof;
    private String infotainmentSystem;
    private String safetyFeatures;

    public String getBodyType() {
        return bodyType;
    }

    public void setBodyType(String bodyType) {
        this.bodyType = bodyType;
    }

    public String getEngineType() {
        return engineType;
    }

    public void setEngineType(String engineType) {
        this.engineType = engineType;
    }

    public boolean isHasAC() {
        return hasAC;
    }

    public void setHasAC(boolean hasAC) {
        this.hasAC = hasAC;
    }

    public boolean isHasSunroof() {
        return hasSunroof;
    }

    public void setHasSunroof(boolean hasSunroof) {
        this.hasSunroof = hasSunroof;
    }

    public String getInfotainmentSystem() {
        return infotainmentSystem;
    }

    public void setInfotainmentSystem(String infotainmentSystem) {
        this.infotainmentSystem = infotainmentSystem;
    }

    public String getSafetyFeatures() {
        return safetyFeatures;
    }

    public void setSafetyFeatures(String safetyFeatures) {
        this.safetyFeatures = safetyFeatures;
    }

    @Override
    public void displayDetails() {

        super.displayDetails(); 

        System.out.printf("%-25s: %s%n", "Body Type", bodyType);
        System.out.printf("%-25s: %s%n", "Engine Type", engineType);
        System.out.printf("%-25s: %s%n", "AC", hasAC);
        System.out.printf("%-25s: %s%n", "Sunroof", hasSunroof);
        System.out.printf("%-25s: %s%n", "Infotainment System", infotainmentSystem);
        System.out.printf("%-25s: %s%n", "Safety Features", safetyFeatures);

        System.out.println("----------------------------------------------------");
    }
}
