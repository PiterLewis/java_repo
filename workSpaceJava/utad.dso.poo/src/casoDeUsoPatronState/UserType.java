package casoDeUsoPatronState;

//esta clase representa los tipos de usuarios que hay en la biblioteca
//cada tipo tiene un número de días para devolver el libro
public enum UserType {
    ALUMNO(15), //los alumnos tienen 15 días para devolver
    PROFESOR(10); //los profesores tienen 10 días para devolver

    private final int loanDays; //guarda los días que tiene ese tipo de usuario

    //constructor para asignar los días cuando se crea el tipo
    UserType(int loanDays) {
        this.loanDays = loanDays;
    }

    //devuelve los días que tiene este tipo de usuario
    public int getLoanDays() {
        return loanDays;
    }
}