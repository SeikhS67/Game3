public class Enemy {
    private int health;
    private int attack;
    private int coins;
    private Island island = new Island();

    public Enemy(int health, int attack, int coins) {
        this.health = health;
        this.attack = attack;
        this.coins = coins;

//        if(enemyType.equals("Monkey")){
//            Monkey monkey = new Monkey(island.getIslandNum());
//            this.attack = monkey.getAttack(island.getIslandNum());
//        }
//        if(enemyType.equals("Soldier")){
//            this.attack = attack;
//        }
//        if(enemyType.equals("Goblin")){
//            this.attack = attack;
//        }
//        if(enemyType.equals("Pirate")){
//            this.attack = attack;
//        }
    }
//    public Enemy(int health, int attack, int coins) {
//        this.health = health;
//        this.attack = attack;
//        this.coins = coins;
//    }

    public int getHealth() {
        return health;
    }
    public int getAttack() {
        return attack;
    }
    public int getCoins() {
        return coins;
    }

    public void takeDamage(int dmg) {
        health -= dmg;
        if (health < 0) {
            health = 0;
        }
    }

    public boolean defeated() {
        return health <= 0;
    }
}
