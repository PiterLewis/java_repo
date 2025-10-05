public class SecondWorldFactory implements AbstractEnemyFactory{
    @Override
    public Daemon createDaemon() {
        //se podría hacer return new ... pero para llamar al toString, instanciamos una clase antes de
        //devolverla
        Daemon daemon = new World2Daemon();
        System.out.println("Creamos un demonio en el mundo 2 " + daemon.toString());
        return daemon;
    }

    @Override
    public Witch createWitch() {
        //lo mismo con witch
        Witch witch = new World2Witch();
        System.out.println("Creamos una bruja en el mundo 2 " + witch.toString());
        return witch;
    }
}
