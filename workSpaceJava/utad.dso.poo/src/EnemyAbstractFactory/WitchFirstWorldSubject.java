package EnemyAbstractFactory;

public class WitchFirstWorldSubject implements Witch {

    private Integer lifePoints;
    private String magicPower;

    //constructor por defecto que inicializa las variables
    public WitchFirstWorldSubject() {
        lifePoints = 2;
        magicPower = "magicWand";
    }

    //constr con magicPowerAlternativo que inicializa vidas por defecto
    public WitchFirstWorldSubject(String magicPower) {
        this(magicPower, 2);
    }
    public WitchFirstWorldSubject(String magicPower, Integer lifePoints) {
        this.magicPower = magicPower;
        this.lifePoints = lifePoints;
    }

    @Override
    public String getMagicPower() {
        return this.magicPower;
    }
}
