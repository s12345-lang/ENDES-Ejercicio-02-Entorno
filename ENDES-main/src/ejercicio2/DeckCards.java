package ejercicio2;

import java.util.ArrayList;
import java.util.Collections;

// clase que representa una baraja de cartas
public class DeckCards {

	private ArrayList<Card> deck; // lista donde se guardan todas las cartas

	// constructor que crea todas las cartas de la baraja
	public DeckCards() {
		deck = new ArrayList<Card>();

		// creación de las cartas de la baraja
		// aquí se generan todos los valores y palos
		String[] suits = { "corazones", "picas", "treboles", "diamantes" };

		for (String suit : suits) {
			for (int i = 1; i <= 13; i++) {
				deck.add(new Card(i, suit));
			}
		}
	}

	// método que mezcla la baraja
	public void shuffle() {
		Collections.shuffle(deck);
	}

	// método que devuelve la carta en la posición indicada
	public Card getCard(int index) {
		return deck.get(index);
	}

	// método que devuelve cuántas cartas hay en la baraja
	public int size() {
		return deck.size();
	}
}
