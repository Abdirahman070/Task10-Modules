package team;

public class Team {
    String teamName;
    int age;


    public Team(String teamName, int age) {
        this.teamName = teamName;
        this.age = age;
    }


    public void displayTeam() {
        System.out.println("Team Name: " + teamName);
    }
}
