package casoDeUsoPatronDecorator;

public class CertificateReward extends RewardDecorator {

    public CertificateReward(RewardComponent rewardComponent) {
        super(rewardComponent);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " con premio de buena conducta (Certificado)";
    }
}