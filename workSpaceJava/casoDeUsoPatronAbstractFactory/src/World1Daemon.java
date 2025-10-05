public class World1Daemon implements Daemon {
    //Demonio del mundo 1, con poder 10, vidas, y color rojo.
    private String name = "Daemon";
    private Integer power = 10;
    private Integer lives = 1* World.LEVEL1.getComplexFactor();
    private String color = "Red";

    //getters heredados de Daemon
    @Override
    public String getColor() {
        return this.color;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public Integer getPower() {
        return this.power;
    }

    @Override
    public Integer getLives() {
        return this.lives;
    }

    //toString que imprime la info del demonio
    @Override
    public String toString() {
        return "World1Daemon{" +
                "name='" + name + '\'' +
                ", power=" + power +
                ", lives=" + lives +
                ", color='" + color + '\'' +
                '}';
    }
}
