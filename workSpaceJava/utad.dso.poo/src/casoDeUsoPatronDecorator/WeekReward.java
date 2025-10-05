package casoDeUsoPatronDecorator;

public class WeekReward extends RewardDecorator {

    public WeekReward(RewardComponent rewardComponent) {
        super(rewardComponent);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " es ninio de la semana";
    }
}