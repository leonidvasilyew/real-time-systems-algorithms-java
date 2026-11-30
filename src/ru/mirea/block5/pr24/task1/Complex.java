package ru.mirea.block5.pr24.task1;

public class Complex {
    private final int real;
    private final int image;

    public Complex(int real, int image) {
        this.real = real;
        this.image = image;
    }

    public int getReal() {return real;}
    public int getImage() {return image;}

    public String toString() {
        return real + (image < 0 ? " - " : " + ") + Math.abs((long) image) + "i";
    }
}
