public class World1Witch implements Witch {
    //atributos con sus respectivos valores
    private String name = "Witch";
    private Integer power = 20;
    private Integer lives = 1 * World.LEVEL1.getComplexFactor();
    private String magicPower = "Magic Wand";

    //getters
    @Override
    public String getMagicPower() {
        return this.magicPower;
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

    //toString que imprime la descrip del objeto
    @Override
    public String toString() {
        return "World1Witch{" +
                "name='" + name + '\'' +
                ", power=" + power +
                ", lives=" + lives +
                ", magicPower='" + magicPower + '\'' +
                '}';
    }
}
