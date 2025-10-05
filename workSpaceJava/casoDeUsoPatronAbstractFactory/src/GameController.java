import java.util.Random;

public class GameController {
    //Singleton, atributo de si mismo y constructor privado
    private static GameController instance;
    private AbstractEnemyFactory currentFactory;
    private Integer daemonCount = 0; //stats de contadores
    private Integer witchCount = 0;
    private Random rand = new Random(); //objeto del tipo random para invocar un numero aleatorio

    private GameController() {
        //constructor privado para evitar inicializacion desde fuera
    }

    public static GameController getInstance(){
        //getter para acceder a la instancia de singleton
        if(instance == null){
            instance = new GameController();
        }
        return instance;
    }

    public void setFactory(AbstractEnemyFactory factory){
        //setter para cambiar la fabrica de produccion de enemigos(mundo 1 o mundo2).
        this.currentFactory = factory;
    }

    public void play(){

        //Seteamos la fabrica primer mundo, generamos enemigos y mostramos stats
        setFactory(new FirstWorldFactory());
        System.out.println("Empieza el juego en el Mundo 1");
        generateRandomEnemies(100, 0.5f);
        printStatistics();

        //seteamos la fabrica del segundo mundo, generamos enemigos y mostramos stats,
        setFactory(new SecondWorldFactory());
        System.out.println("Empieza el juego en el Mundo 2");
        generateRandomEnemies(100, 0.7f); //como hacemos 70-30 si el rand es menor a 70 sale un daemon
        printStatistics();

        //si queremos desarrollar más partidas o cambiar de mundo, seteamos el mundo que queramos y llamamos
        //a generateRandomEnemies + printStatistics
    }

    public void generateRandomEnemies(Integer count, Float probability){
        daemonCount = 0;
        witchCount = 0;
        //hacemos un for para generar los distintos enemigos, si prob < 50 o 70 (dep del mundo). Genera daemon, si no, bruja
        for(int i = 0; i < count; i++){
            if(rand.nextFloat() < probability){
                currentFactory.createDaemon();
                daemonCount++;
            }else{
                currentFactory.createWitch();
                witchCount++;
            }
        }

    }

    public void printStatistics(){
        //printea los stats, con los contadores de instancias creadas.
        Integer total = daemonCount + witchCount;
        Float percentage = (daemonCount * 100f) / total;

        System.out.printf("Daemons : %d, Witches : %d, Proportion of daemons : %.2f  \n", daemonCount, witchCount, percentage);
    }
}
