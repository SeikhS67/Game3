public class Player {
    public int coins;
    private int health;
    private final String name;
    private int level;
    private int attack;

    // Builds a player constructor
    public Player (String name) {
        this.name = name;
        health = 100;
        coins = 0;
        level = 0;
    }


    public int getCoins() {
        return coins;
    }


    public int getHealth() {
        return health;
    }


    public int getLevel() {
        return level;
    }


    public String getName() {
        return name;
    }

    public int getAttack() {
        return attack;
    }


    public void addCoins (int AddCoins) {
        coins += AddCoins;
    }

    public void takeDamage(int dmg) {
        health -= dmg;
        if (health < 0) {
            health = 0;
        }
    }

    public int attack() {
        attack = 20;
        return attack + (level * 2);
    }

    public void defeatEnemy() {
        level++;
    }


    public void Heal(int i) {
        health += 50;
        if (health > 100) {
            health = 100;
        }
    }

    // Shows the stats of the player during the game
    public void Stats() {
        System.out.println("Level: " + level);
        System.out.println("Health: " + health);
        System.out.println("Attack: " + getAttack());
        System.out.println("Coins: " + coins);
    }

}
