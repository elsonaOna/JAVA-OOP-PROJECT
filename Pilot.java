
public class Pilot extends Employee {

    private final String licenseNumber;
    private double flightHours;

    // New attributes
    private String licenseType;
    private String aircraftType;

    public Pilot(String id, String name, String licenseNumber, double flightHours) {
        super(id, name, Department.FLIGHT_OPERATIONS);

        if (licenseNumber == null || licenseNumber.isBlank()) {
            throw new IllegalArgumentException("Pilot license number cannot be empty.");
        }
        if (!Double.isFinite(flightHours) || flightHours < 0) {
            throw new IllegalArgumentException("Flight hours cannot be negative or invalid.");
        }

        this.licenseNumber = licenseNumber.trim();
        this.flightHours = flightHours;
        this.licenseType = "Not specified";
        this.aircraftType = "Not specified";
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public double getFlightHours() {
        return flightHours;
    }

    public void addFlightHours(double hours) {
        if (!Double.isFinite(hours) || hours <= 0) {
            throw new IllegalArgumentException("Hours to add must be greater than zero.");
        }
        flightHours += hours;
    }

    public String getLicenseType() {
        return licenseType;
    }

    public void setLicenseType(String licenseType) {
        if (licenseType == null || licenseType.isBlank()) {
            throw new IllegalArgumentException("License type cannot be empty.");
        }
        this.licenseType = licenseType.trim();
    }

    public String getAircraftType() {
        return aircraftType;
    }

    public void setAircraftType(String aircraftType) {
        if (aircraftType == null || aircraftType.isBlank()) {
            throw new IllegalArgumentException("Aircraft type cannot be empty.");
        }
        this.aircraftType = aircraftType.trim();
    }

    private boolean canOperate() {
        return getStatus() == EmploymentStatus.ACTIVE;
    }

    @Override
    public String displayRoleDetails() {
        return super.displayRoleDetails()
                + " | Role: Pilot"
                + " | License: " + licenseNumber
                + " | Flight hours: " + flightHours
                + " | License type: " + licenseType
                + " | Aircraft type: " + aircraftType;
    }

    public String flyAircraft() {
        if (!canOperate()) {
            return "Pilot " + getName() + " cannot fly: "
                    + getStatus().getDescription() + ".";
        }
        return "Pilot " + getName() + " is operating the aircraft.";
    }

    public String performPreFlightCheck() {
        if (!canOperate()) {
            return "Pilot " + getName() + " cannot run the pre-flight check: "
                    + getStatus().getDescription() + ".";
        }
        return "Pilot " + getName()
                + " completed the pre-flight check: the aircraft is ready for departure.";
    }
}

