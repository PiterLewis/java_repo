public class Authentication {
    public void readCard(){
        System.out.println("Reading Card");
    }
    public void readKey(){
        System.out.println("Reading Key");
    }
    public void checkKey(String key){
        System.out.println("Key is: "+key);
    }
    public Account getPersonalAccount(){
        return new Account(); //devuelve account si todo va bien
    }
    public void errorProcess(){
        if()
    }
}