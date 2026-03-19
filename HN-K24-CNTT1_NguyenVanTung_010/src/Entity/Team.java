package src.Entity;

public class Team {
    private String teamId;
    private  String teamName;
    private int memberCount;
    private double averageWeight;

    public Team() {
    }

    public Team(String teamId, String teamName, int memberCount, double averageWeight) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.memberCount = memberCount;
        this.averageWeight = averageWeight;
    }

    public String getTeamId() {return teamId;}
    public String getTeamName() {return teamName;}
    public int getMemberCount() {return memberCount;}
    public double getAverageWeight() {return averageWeight;}
}

