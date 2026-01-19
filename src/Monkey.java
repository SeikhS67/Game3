public class Monkey {
    private Enemy enemy;
    private Enemy name;
    int attack;
    private int coins = 15;


    public Monkey (int isleNum) {
        int health = (int) (Math.floor(Math.random() * (40 + 2 * isleNum) + (20 + 2 * isleNum)));
        attack = (int) (Math.floor(Math.random() * (10 + 2 * isleNum) + (1 + 2 * isleNum)));
        coins += (2 * isleNum);
        enemy = new Enemy(health, getAttack(isleNum), coins);
    }

    public int getAttack(int isleNum) {
        attack = (int) (Math.floor(Math.random() * (10 + 2 * isleNum) + (1 + 2 * isleNum)));
        return attack;
    }

    public Enemy getEnemy() {
        return enemy;
    }

    public Enemy getName() {
        return name;
    }

    public int getCoins() {
        return coins;
    }

}
