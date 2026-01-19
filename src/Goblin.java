public class Goblin {
    private int coins = 60;
    private int health;
    private int attack;
    private int level;
    private Enemy enemy;
    private Enemy name;


    public Goblin (int isleNum) {
        int health = (int) (Math.floor(Math.random() * (60 + 2 * isleNum) + (5 + 2 * isleNum)));
        int attack = (int) (Math.floor(Math.random() * (20 + 2 * isleNum) + (2 + 2 * isleNum)));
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
