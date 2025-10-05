package casoDeUsoPatronDecorator;

public class KinderGardenBaby implements RewardComponent {
    private String firstName;
    private String nickName;
    private int age;

    // Constructores encadenados
    public KinderGardenBaby(String firstName) {
        this(firstName, 0);
    }

    public KinderGardenBaby(String firstName, int age) {
        this(firstName, "", age);
    }

    public KinderGardenBaby(String firstName, String nickName, int age) {
        this.firstName = firstName;
        this.nickName = nickName;
        this.age = age;
    }

    @Override
    public String getDescription() {
        return "Apodo: " + this.nickName + " Nombre: " + this.firstName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getNickName() {
        return nickName;
    }

    public int getAge() {
        return age;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return getDescription();
    }
}