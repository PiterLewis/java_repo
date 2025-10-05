package casoDeUsoPatronDecorator;

public abstract class RewardDecorator implements RewardComponent {
    protected RewardComponent rewardComponent;
    
    //constructor por param
    public RewardDecorator(RewardComponent rewardComponent) {
        this.rewardComponent = rewardComponent;
    }

    //metodo para imprimir la descripcion del componente
    @Override
    public String getDescription() {
        return rewardComponent.getDescription();
    }
    
    //obtener el anterior solo
    public RewardComponent getPreviousComponent() {
        return this.rewardComponent;
    }
    
    //obtener el anterior decorador hasta el base (recursivo)
    public RewardComponent getBaseComponent() {
        if (rewardComponent instanceof RewardDecorator) {
            return ((RewardDecorator) rewardComponent).getBaseComponent();
        }
        return rewardComponent;
    }
    
    //eliminar capa por nombre del decorador
    public RewardComponent removeDecoration(String decorationName) {
        if (this.getClass().getSimpleName().equals(decorationName)) {
            return rewardComponent; // devuelve la anterior
        } else if (rewardComponent instanceof RewardDecorator) {
            rewardComponent = ((RewardDecorator) rewardComponent).removeDecoration(decorationName);
        }
        return this;
    }
}