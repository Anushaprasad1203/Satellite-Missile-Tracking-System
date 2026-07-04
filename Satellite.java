public class Satellite {

    private String name;
    private String agency;
    private String orbit;
    private String launchDate;
    private String status;

    public Satellite(String name, String agency, String orbit, String launchDate, String status) {
        this.name = name;
        this.agency = agency;
        this.orbit = orbit;
        this.launchDate = launchDate;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public String getAgency() {
        return agency;
    }

    public String getOrbit() {
        return orbit;
    }

    public String getLaunchDate() {
        return launchDate;
    }

    public String getStatus() {
        return status;
    }
}
