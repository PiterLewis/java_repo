package practica5;

import java.util.ArrayList;
import java.util.List;

public class JugadorEsqueleto implements Comparable<JugadorEsqueleto> {
    public static final String NOMBRE_DEFAULT = "sin nombre";
    public static final Integer ORDEN_RONDA_DEFAULT = 0;

    private String nombre;
    private List<Carta> cartas;
    private List<Integer> puntuacionEnRonda;
    private Integer puntacionEnJuego;
    private Integer ordenEnRonda;

    // constructores
    public JugadorEsqueleto() {
        this(NOMBRE_DEFAULT, new ArrayList<>(), ORDEN_RONDA_DEFAULT);
    }

    public JugadorEsqueleto(String nombre) {
        this(nombre, new ArrayList<>(), ORDEN_RONDA_DEFAULT);
    }

    public JugadorEsqueleto(List<Integer> puntuacionEnRonda) {
        this(NOMBRE_DEFAULT, puntuacionEnRonda, ORDEN_RONDA_DEFAULT);
    }

    public JugadorEsqueleto(String nombre, List<Integer> puntuacionEnRonda) {
        this(nombre, puntuacionEnRonda, ORDEN_RONDA_DEFAULT);
    }

    public JugadorEsqueleto(String nombre, List<Integer> puntuacionEnRonda, Integer ordenEnRonda) {
        this.nombre = nombre;
        this.cartas = new ArrayList<>();
        this.puntuacionEnRonda = puntuacionEnRonda != null ? puntuacionEnRonda : new ArrayList<>();
        this.puntacionEnJuego = 0;
        this.ordenEnRonda = ordenEnRonda;
    }

    // getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Carta> getCartas() {
        return cartas;
    }

    public void setCartas(List<Carta> cartas) {
        this.cartas = cartas;
    }

    public List<Integer> getPuntuacionEnRonda() {
        return puntuacionEnRonda;
    }

    public void setPuntuacionEnRonda(List<Integer> puntuacionEnRonda) {
        this.puntuacionEnRonda = puntuacionEnRonda;
    }

    public Integer getPuntacionEnJuego() {
        return puntacionEnJuego;
    }

    public void setPuntacionEnJuego(Integer puntacionEnJuego) {
        this.puntacionEnJuego = puntacionEnJuego;
    }

    public Integer getOrdenEnRonda() {
        return ordenEnRonda;
    }

    public void setOrdenEnRonda(Integer ordenEnRonda) {
        this.ordenEnRonda = ordenEnRonda;
    }

    @Override
    public String toString() {
        return "jugadorEsqueleto [nombre=" + nombre + ", puntacionEnJuego=" + puntacionEnJuego +
               ", ordenEnRonda=" + ordenEnRonda + ", cartas=" + cartas + "]";
    }

    // compara el orden de dos jugadores en la ronda
    @Override
    public int compareTo(JugadorEsqueleto otroJugador) {
        return this.ordenEnRonda.compareTo(otroJugador.getOrdenEnRonda());
    }

    // selecciona una carta aleatoria de la mano del jugador, la devuelve y la quita de la lista
    public Carta echarCarta() {
        if (cartas.isEmpty()) {
            System.out.println("no hay cartas para echar.");
            return null;
        }
        int posCarta = (int) (Math.random() * cartas.size());
        return cartas.remove(posCarta);
    }

    // añade la carta especificada a la mano del jugador
    public void meterCarta(Carta nuevaCarta) {
        if (nuevaCarta != null) {
            this.cartas.add(nuevaCarta);
        }
    }

    // añade una puntuación dada a la lista de puntuaciones de la ronda
    public void establecerPuntuacion(Integer puntuacion) {
        if (puntuacion != null) {
            this.puntuacionEnRonda.add(puntuacion);
        }
    }

        // calcula el total de puntuación acumulada y lo asigna como la puntuación de la partida
        public void calcularPuntuacionPartida() {
            this.puntacionEnJuego = puntuacionEnRonda.stream().mapToInt(Integer::intValue).sum();
        }
    }
