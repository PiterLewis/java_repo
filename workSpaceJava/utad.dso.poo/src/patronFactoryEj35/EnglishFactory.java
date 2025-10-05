package patronFactoryEj35;

public class EnglishFactory implements MobileFactory {
    public Mobile createMobile(TypeMobile typeMobile) {
        Mobile mobile = null;
        switch (typeMobile) {
            case IPHONE:
                mobile = new Iphone("en");
                break;
            case SAMSUNG:
                mobile = new SamsungMobile("en");
        }
        return mobile;
    }
}
