package EnemyAbstractFactory;

public class WitchSecondWorldSubject implements Witch{

    private Integer lifePoints;
    private String magicPower;

    //constr por defecto
    public WitchSecondWorldSubject(){
        lifePoints = 2;
        magicPower = "magic wand & magic broom";
    }

    public WitchSecondWorldSubject(String magicPower) {
        this(magicPower, 2);
    }

    public WitchSecondWorldSubject(Integer lifePoints) {
        this("no power defined", lifePoints);
    }

    public WitchSecondWorldSubject(String magicPower, Integer lifePoints) {
        this.magicPower = magicPower;
        this.lifePoints = lifePoints;
    }
    @Override
    public String getMagicPower() {
        return magicPower;
    }
}
