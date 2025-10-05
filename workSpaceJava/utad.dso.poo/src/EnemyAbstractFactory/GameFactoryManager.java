package EnemyAbstractFactory;

//singleton
public class GameFactoryManager {
    private GameFactoryManager gameFactoryManager;

    private GameFactoryManager(GameFactoryManager gameFactoryManager) {
        this.gameFactoryManager = gameFactoryManager;
    }
    public static GameFactoryManager getInstance(GameFactoryManager gameFactoryManager) {
        
    }


}
