public class CabinSupervisor extends CabinCrew {

    private final String supervisoryQualification;
    private int yearsOfExperience;
    private int teamSize;
    private int leadershipExperience;

    public CabinSupervisor(String id, String name,
                           String safetyCertification,
                           String supervisoryQualification,
                           int yearsOfExperience,
                           boolean firstAidCertified,
                           java.util.List<String> languages,
                           int teamSize,
                           int leadershipExperience,
                           double salary,
                           int employeeYearsOfExperience,
                           String email,
                           String phoneNumber) {

        super(id, name, safetyCertification,
                firstAidCertified, languages,
                salary, employeeYearsOfExperience, email, phoneNumber);

        if (supervisoryQualification == null || supervisoryQualification.isBlank()) {
            throw new IllegalArgumentException("Supervisory qualification cannot be empty.");
        }
        if (yearsOfExperience < 0) {
            throw new IllegalArgumentException("Years of experience cannot be negative.");
        }
        if (teamSize < 0) {
            throw new IllegalArgumentException("Team size cannot be negative.");
        }
        if (leadershipExperience < 0) {
            throw new IllegalArgumentException("Leadership experience cannot be negative.");
        }

        this.supervisoryQualification = supervisoryQualification.trim();
        this.yearsOfExperience = yearsOfExperience;
        this.teamSize = teamSize;
        this.leadershipExperience = leadershipExperience;
    }

    public String getSupervisoryQualification() {
        return supervisoryQualification;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public int getTeamSize() {
        return teamSize;
    }

    public int getLeadershipExperience() {
        return leadershipExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        if (yearsOfExperience < 0) {
            throw new IllegalArgumentException("Years of experience cannot be negative.");
        }
        this.yearsOfExperience = yearsOfExperience;
    }

    public void setTeamSize(int teamSize) {
        if (teamSize < 0) {
            throw new IllegalArgumentException("Team size cannot be negative.");
        }
        this.teamSize = teamSize;
    }

    public void setLeadershipExperience(int leadershipExperience) {
        if (leadershipExperience < 0) {
            throw new IllegalArgumentException("Leadership experience cannot be negative.");
        }
        this.leadershipExperience = leadershipExperience;
    }

    @Override
    public String displayRoleDetails() {
        return super.displayRoleDetails()
                + " | Role: Cabin Supervisor"
                + " | Supervisory qualification: " + supervisoryQualification
                + " | Experience: " + yearsOfExperience + " years"
                + " | Team size: " + teamSize
                + " | Leadership experience: " + leadershipExperience + " years";
    }

    public String conductBriefing() {
        if (!isAvailableForDuty()) {
            return "Supervisor " + getName()
                    + " cannot conduct a briefing: "
                    + getStatus().getDescription() + ".";
        }
        return "Supervisor " + getName()
                + " is briefing the cabin crew before departure.";
    }

    public String assignCrewTasks() {
        if (!isAvailableForDuty()) {
            return "Supervisor " + getName()
                    + " cannot assign tasks: "
                    + getStatus().getDescription() + ".";
        }
        return "Supervisor " + getName()
                + " is assigning duties to the cabin crew.";
    }
}

