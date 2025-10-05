public class World2Witch implements Witch{
    //atributos de la bruja mundo 2
    private String name = "Big Witch";
    private Integer power = 30;
    private Integer lives = 2*World.LEVEL2.getComplexFactor();
    private String magicPower = "Magic wand and magic broom";


    //getters heredados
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

    //toString que imprime la informacion del objeto
    @Override
    public String toString() {
        return "World2Witch{" +
                "name='" + name + '\'' +
                ", power=" + power +
                ", lives=" + lives +
                ", magicPower='" + magicPower + '\'' +
                '}';
    }
}
