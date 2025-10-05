public class AtmFacade {
    private Authentication auth;
    private Atm atm;
    private Account acct;

    public AtmFacade() {
        this.auth = new Authentication();
        this.atm = new Atm();
    }

    public void putPersonalData() {
        if (!auth.errorProcess()) {
            auth.readCard();
            auth.readCard();
            auth.checkKey("Fernando Contreras de Chamartín");
        }
    }
    public void extractMoney(){

    }
}
