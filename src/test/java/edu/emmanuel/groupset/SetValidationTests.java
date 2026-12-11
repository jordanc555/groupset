package edu.emmanuel.groupset;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SetValidationTests {

    private List<Card> generateAllCards() {
        List<Card> cards = new ArrayList<>();

        for (int color = 0; color < 3; color++) {
            for (int shape = 0; shape < 3; shape++) {
                for (int shade = 0; shade < 3; shade++) {
                    for (int number = 0; number < 3; number++) {
                        cards.add(new Card(color, shape, shade, number));
                    }
                }
            }
        }

        return cards;
    }

    @Test
    void generatesCompleteDeck() {
        List<Card> cards = generateAllCards();

        assertEquals(81, cards.size());
    }
}
