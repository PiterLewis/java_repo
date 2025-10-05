public interface AbstractEnemyFactory {
    //la interfaz de la factoria abstracta, que contiene los metodos de creacion
    //de los bichos
    Daemon createDaemon();
    Witch createWitch();
}
