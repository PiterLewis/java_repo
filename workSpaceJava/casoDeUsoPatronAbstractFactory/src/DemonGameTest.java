public class DemonGameTest {
    public static void main(String[] args) {
        //la clase game llama a la instancia de singleton
        GameController game = GameController.getInstance();
        game.play(); //llamamos al metodo para que inicie la secuencia de llamadas
        System.out.println("Juego finalizado");
    }
}
