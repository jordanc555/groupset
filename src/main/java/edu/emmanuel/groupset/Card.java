package edu.emmanuel.groupset;

public class Card {
    int color;
    int shape;
    int shade;
    int number;

    public Card(int color, int shape, int shade, int number) {
        //todo make sure values are only 0, 1, 2
        if (color < 0 || color > 2) {
            throw new IllegalArgumentException("Color must be 0, 1, or 2");
        }
        if (shape < 0 || shape > 2) {
            throw new IllegalArgumentException("Shape must be 0,1, or 2");
        }
        this.color = color;
        this.shape = shape;
        this.shade = shade;
        this.number = number;
    }
}