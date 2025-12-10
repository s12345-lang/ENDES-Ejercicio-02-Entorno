package ejercicio2;

// clase que representa una carta de la baraja
public class Card {
    private int value;      // valor numérico de la carta
    private String suit;    // palo de la carta

    // constructor que crea una carta con un valor y un palo
    public Card(int value, String suit) {
        this.value = value;
        this.suit = suit;
    }

    // método que devuelve la carta en forma de texto
    @Override
    public String toString() {
        return value + " de " + suit;
    }
}

