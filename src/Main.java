import team.Team;
import player.Player;

public class Main {
    public static void main(String[] args) {

        Team t = new Team("Barcelona");
        Player p = new Player("Robert Lewandowski");

        t.displayTeam();
        p.displayPlayer();
    }
}
