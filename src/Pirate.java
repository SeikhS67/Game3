public class Pirate {
    private Enemy enemy;
    private Enemy name;
    private int coins = 50;
    private int health;
    private int attack;
    private int level;


    public Pirate(int isleNum) {
        int health = (int) (Math.floor(Math.random() * (70 + 2 * isleNum) + (50 + 2 * isleNum)));
        int attack = (int) (Math.floor(Math.random() * (40 + 2 * isleNum) + (6 + 2 * isleNum)));
        coins += (2 * isleNum);
        enemy = new Enemy( health, attack, coins);
    }

    public int getCoins() {
        return coins;
    }

    public Enemy getEnemy() {
        return enemy;
    }

    public Enemy getName() {
        return name;
    }
}
