public enum World {
    //enum de cada nivel, con el factor de complejidad se establece las vidas.
    LEVEL1(1), LEVEL2(2);
    private int complexFactor;

    private World(int complexFactor) {
        this.complexFactor = complexFactor;
    }

    //getter para acceder a complejidad del Enumerado
    public int getComplexFactor() {
        return this.complexFactor;
    }
}
