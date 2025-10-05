package patronFactoryEj35;

public class SamsungMobile implements Mobile {
    private String language;

    @Override
    public String getBrand() {
        return "Samsung";
    }

    @Override
    public String getLanguage() {
        return "";
    }
}
