package factoryMethodManager;


public class MobileFactoryManagerTest {
    public static void main(String[] args) {
        //Crear la instancia Singleton con SamsungFactory
        MobileFactoryManager manager = MobileFactoryManager.getInstance(new SamsungFactory());

        // Crear un móvil
        Mobile samsung = manager.getMobileFactory().createMobile();
        System.out.println("Marca del móvil: " + samsung.getBrand());

        // Cambiar la fábrica a IphoneFactory
        manager.setFactory(new IphoneFactory());

        // Crear otro móvil
        Mobile iphone = manager.getMobileFactory().createMobile();
        System.out.println("Marca del móvil: " + iphone.getBrand());
    }
}
