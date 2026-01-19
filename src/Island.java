public class Island {
    private int islandNum = 0;
    private int numOfEnemies = 0;


    public void startIsland() {
        islandNum = 1;
        numOfEnemies = (int)(Math.random() * (2 + islandNum)) + (1 + islandNum);
    }

    public void islandComplete() {
        islandNum++;
        numOfEnemies += 2;
    }

    public boolean isIslandComplete() {
        if (numOfEnemies == 0) {
            return true;
        }
        return false;
    }

    public int getIslandNum() {
        return islandNum;
    }

    public int getNumOfEnemies() {
        return numOfEnemies;
    }

    public void enemyDefeat(){
        numOfEnemies--;
    }
}
