package EnemyAbstractFactory;

public interface AbstractSecondWorldFactory extends AbstractEnemyFactory{
    public Enemy createDaemon();
    public Enemy createWitch();
    public Enemy createDaemonSecondWorld();
    public Enemy createWitchSecondWorld();
}
