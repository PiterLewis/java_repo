package EnemyAbstractFactory;

public interface AbstractFirstWorldFactory extends AbstractEnemyFactory{
    public Enemy createDaemon();
    public Enemy createWitch();
    public Enemy createWitchFirstWorld();
    public Enemy createDaemonFirstWorld();
}
