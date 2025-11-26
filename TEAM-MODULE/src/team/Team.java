package team;

public class Team {
    String teamName;
    int age;


    public Team(String teamName) {
        this.teamName = teamName;
    }


    public void displayTeam() {
        System.out.println("Team Name: " + teamName);
    }
}
