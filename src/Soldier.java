public class Soldier {
    private Enemy enemy;
    private int coins = 25;
    private int health;
    private int attack;
    private int level;

    public Soldier (int isleNum) {
        int health = (int) (Math.floor(Math.random() * (90 + 2 * isleNum) + (30 + 2 * isleNum)));
        int attack = (int) (Math.floor(Math.random() * (33 + 2 * isleNum) + (5 + 2 * isleNum)));
        coins += (2 * isleNum);
        enemy = new Enemy( health, attack, coins);
    }

    public int getCoins() {
        return coins;
    }

    public Enemy getEnemy() {
        return enemy;
    }


}
