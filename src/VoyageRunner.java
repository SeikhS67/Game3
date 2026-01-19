import java.util.Random;
import java.util.Scanner;
public class VoyageRunner {

    public static void main(String[] args) {
        System.out.println("Welcome, traveler!\nYou are at spawn now. Your goal is to get 1000 coins by the end.\nThere will be enemies that you must defeat and each islands have different number of enemies.\nThe game gets harder as you level up.\nGood luck!!!!!!\n");
        Scanner scanner2 = new Scanner(System.in);
        System.out.println("Type your name: ");
        String player_Name = scanner2.nextLine();
        System.out.println("Your name is " + player_Name);
        Player player = new Player(player_Name);
        player.Stats();
        if (player.getCoins() == 0) {
            System.out.println("You are broke, man!! You got no coin.");
        }
        Island island1 = new Island();
        island1.startIsland();
        VoyageRunner vor = new VoyageRunner();

        for (int i = 0; i < island1.getNumOfEnemies(); i++) {
            System.out.println("You are on Island " + island1.getIslandNum());
            Enemy enemy = vor.spawnEnemy(island1.getIslandNum());
            vor.fight(player, enemy, island1.getIslandNum());

            if (player.getHealth() <= 0) {
                System.out.println("Game Over.");
                return;
            }

            if(island1.isIslandComplete()){
                System.out.println("You completed the island. Going to next island.");
                island1.islandComplete();
            };
        }

    }

    public String randomEnemyType() {
        int n = (int)(Math.random() * 4);

        if (n == 0) {
            return "Soldier";
        }
        if (n == 1) return "Monkey";
        if (n == 2) return "Pirate";
        return "Goblin";
    }

    public Enemy spawnEnemy(int isleNum) {
        String type = randomEnemyType();
        System.out.println("----------------------------------");
        System.out.println("A " + type + " has spawned!");

        if (type.equals("Soldier")) {
            Soldier s = new Soldier(isleNum);
            return s.getEnemy();
        }

        if (type.equals("Monkey")) {
            Monkey m = new Monkey(isleNum);
            return m.getEnemy();
        }

        if (type.equals("Pirate")) {
            Pirate p = new Pirate(isleNum);
            return p.getEnemy();
        }

        Goblin g = new Goblin(isleNum);
        return g.getEnemy();
    }

    public void fight(Player player, Enemy enemy, int isleNum) {
        System.out.println("Enemy health: " + enemy.getHealth());
        System.out.println("----------------------------------");

        while (!enemy.defeated() && player.getHealth() > 0) {
            Scanner scanner1 = new Scanner(System.in);
            System.out.println("Choose one option:\n Heal (1) or Attack (2)");
            String option = scanner1.nextLine();
            if (option.equals("Heal") || option.equals("1")) {
                System.out.println("You ate your Veggies!!!");
                int healAmount = (int) (Math.random() * 100 + 0 );
                System.out.println("You heal " + healAmount + " health");
                player.Heal(healAmount);
                System.out.println("Your health is now: " + player.getHealth());

            }
            if (option.equals("Attack") || option.equals("2")) {
                int playerDmg = player.attack();
                enemy.takeDamage(playerDmg);
                System.out.println("You hit for " + playerDmg + ". Enemy health: " + enemy.getHealth());
            }

            if (enemy.defeated()) {
                System.out.println("Enemy defeated!");
                player.addCoins(enemy.getCoins());
                System.out.println("You gained " + enemy.getCoins() + " coins");
                player.Stats();
                player.defeatEnemy();
                return;
            }

            int enemyDmg = enemy.getAttack();
            player.takeDamage(enemyDmg);
            System.out.println("Enemy hits you for " + enemyDmg + ". Your health: " + player.getHealth());
        }

        if (player.getHealth() <= 0) {
            System.out.println("You died.");
        }
    }


}
