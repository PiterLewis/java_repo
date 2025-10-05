package AbstractFactory;

public abstract class Iphone implements Mobile {
    protected String language;
    public String getLanguage() {
        return language;
    }
    public void setLanguage(String language) {
        this.language = language;
    }
}
