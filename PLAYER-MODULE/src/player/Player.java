package player;

public class Player {
    String playerName;

    public Player(String playerName) {
        this.playerName = playerName;
    }


    public void displayPlayer() {
        System.out.println("Player Name: " + playerName);
    }
}
