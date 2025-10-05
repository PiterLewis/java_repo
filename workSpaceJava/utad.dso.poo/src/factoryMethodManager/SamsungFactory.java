package factoryMethodManager;

public class SamsungFactory implements MobileFactory {
    @Override
    public Mobile createMobile() {
        return new SamsungMobile();
    }
}
