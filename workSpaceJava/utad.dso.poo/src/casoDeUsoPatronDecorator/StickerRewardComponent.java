package casoDeUsoPatronDecorator;

public class StickerRewardComponent extends RewardDecorator {

    public StickerRewardComponent(RewardComponent rewardComponent) {
        super(rewardComponent);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " con Sticker";
    }
}