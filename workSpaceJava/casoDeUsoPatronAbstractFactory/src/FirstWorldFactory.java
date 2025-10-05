public class FirstWorldFactory implements AbstractEnemyFactory{
    // fábrica abstracta del mundo 1

    @Override
    public Daemon createDaemon() {
        // devuelve objeto del tipo demonio del mundo 1
        Daemon daemon = new World1Daemon();
        System.out.println("Creamos un demonio en el mundo 1 " + daemon.toString());
        return daemon;
    }

    @Override
    public Witch createWitch() {
        //devuelve objeto del tipo bruja del mundo 2
        Witch witch = new World2Witch();
        System.out.println("Creamos una bruja en el mundo 1 " + witch.toString());
        return witch;
    }
}
