public class World2Daemon implements Daemon{
    //atributos de los demonios del 2º mundo
    private String name = "Big Daemon";
    private Integer power = 20;
    private Integer lives = 1*World.LEVEL2.getComplexFactor();
    private String color = "Green";

    //getters heredades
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

    //descripcion del objeto
    @Override
    public String toString() {
        return "World2Daemon{" +
                "name='" + name + '\'' +
                ", power=" + power +
                ", lives=" + lives +
                ", color='" + color + '\'' +
                '}';
    }
}
