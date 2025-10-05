package casoDeUsoPatronState;

//clase que representa a un usuario de la biblioteca
public class LibraryUser implements PullPushObserver {

    private final String name; //nombre del usuario
    private final String email; //correo del usuario
    private final boolean active; //si la cuenta esta activa o no
    private final UserType userType; //tipo de usuario (alumno o profesor)

    //constructor que guarda los datos del usuario
    public LibraryUser(String name, String email, boolean active, UserType userType) {
        this.name = name;
        this.email = email;
        this.active = active;
        this.userType = userType;
    }

    //devuelve si el usuario tiene la cuenta activa
    public boolean isActive() {
        return active;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public UserType getUserType() {
        return userType;
    }

    //esto se llama cuando hay una notificacion, pero no hacemos nada aqui
    @Override
    public void update(PullPushModelObservable observable, Object o) {
        //no hacemos nada
    }
}
