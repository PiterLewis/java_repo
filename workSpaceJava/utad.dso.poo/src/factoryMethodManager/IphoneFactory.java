package factoryMethodManager;

public class IphoneFactory implements MobileFactory {

    @Override
    public Mobile createMobile() {
        return new Iphone();
    }
}
