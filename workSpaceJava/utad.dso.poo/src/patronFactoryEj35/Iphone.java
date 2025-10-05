package patronFactoryEj35;

public class Iphone implements Mobile{
    private String language;

    public Iphone(String language) {
        this.language = language;
    }

    @Override
    public String getBrand() {
        return "iphone";
    }

    @Override
    public String getLanguage() {
        return "";
    }
}
