package dso.weatherState;

public class WeatherTest {
    public static void main(String[] args) {
        WeatherState estado = new WeatherState();
        PullModelObservador observador = new PullModelObservador();

        // Añadir observador
        estado.addObserver(observador);

        // Cambiar estado del clima
        estado.setWeather("Soleado");
        estado.setWeather("Lluvia");
        estado.setWeather("Tormenta");
    }
}

