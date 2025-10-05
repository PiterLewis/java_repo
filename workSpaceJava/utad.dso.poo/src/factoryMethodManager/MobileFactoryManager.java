package factoryMethodManager;

public class MobileFactoryManager {
    private static MobileFactoryManager instance; // ← instancia única
    private MobileFactory mobileFactory;


    private MobileFactoryManager(MobileFactory mobileFactory) {
        this.mobileFactory = mobileFactory;
    }

    // Método público para obtener la instancia única
    public static MobileFactoryManager getInstance(MobileFactory mobileFactory) {
        if (instance == null) {
            instance = new MobileFactoryManager(mobileFactory);
        }
        return instance;
    }

    // Método sobrecargado para obtener la instancia sin cambiar la fábrica
    public static MobileFactoryManager getInstance() {
        return instance;
    }

    public MobileFactory getMobileFactory() {
        return this.mobileFactory;
    }

    public void setFactory(MobileFactory mobileFactory) {
        this.mobileFactory = mobileFactory;
    }

    public void createMobile(){
        if(mobileFactory != null){
            mobileFactory.createMobile();
        }
    }
}