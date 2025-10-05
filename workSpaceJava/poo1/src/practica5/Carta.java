package practica5;

import java.util.List;

public class Carta implements Comparable<Carta> {

    public static final Integer MAX_CARTA_NUM = 7;
    public static final Integer MIN_CARTA_NUM = 1;
    public static final Integer MAX_CARTA_FIG = 12;
    public static final Integer MIN_CARTA_FIG = 10;
    public static final Integer DEFAULT_POSICION = 0;

    private Integer numero;
    private Palo palo;
    private Integer posicionEnMazo;

    // constructor que recibe el número y el palo de la carta
    public Carta(Integer numero, Palo palo) {
        this(numero, palo, Carta.DEFAULT_POSICION);
    }

    // constructor que recibe el número, el palo y la posición en el mazo
    public Carta(Integer numero, Palo palo, Integer posicionEnMazo) {
        this.numero = numero;
        this.palo = palo;
        this.posicionEnMazo = posicionEnMazo;
    }

    @Override
    public String toString() {
        return "[ numero= " + this.numero + " palo= " + this.palo + " posicion= " + this.posicionEnMazo + " ]";
    }

    // getters y setters
    public Integer getNumero() {
        return this.numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Palo getPalo() {
        return this.palo;
    }

    public void setPalo(Palo palo) {
        this.palo = palo;
    }

    public Integer getPosicionEnMazo() {
        return this.posicionEnMazo;
    }

    public void setPosicionEnMazo(Integer posicionEnMazo) {
        this.posicionEnMazo = posicionEnMazo;
    }

    // compara la posición de dos cartas en el mazo
    @Override
    public int compareTo(Carta otraCarta) {
        return this.posicionEnMazo.compareTo(otraCarta.posicionEnMazo);
    }

    // encuentra la carta más alta en una lista de cartas
    public static Integer cartaMasAlta(List<Carta> cartas) {
        Integer indiceCartaAlta = 0;
        Carta cartaMayor = cartas.get(0);
        for (int i = 1; i < cartas.size(); i++) {
            if (cartaMayor.getNumero() < cartas.get(i).getNumero()) {
                indiceCartaAlta = i;
            }
        }
        return indiceCartaAlta;
    }
}
