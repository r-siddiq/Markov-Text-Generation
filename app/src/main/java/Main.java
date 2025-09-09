/**
 * @author Rahim Siddiq
 * Markov Text Generator
 * 07/18/2024
 */

public class Main {
    public static void main(String[] args) {
        Markov markov = new Markov();
        markov.addFromFile("spam.txt");
        markov.addFromFile("cloudy.txt");
        markov.addFromFile("phrases.txt");
        markov.addFromFile("azkaban.txt");
        markov.addFromFile("hamlet.txt");
        markov.addFromFile("twok.txt");

        System.out.println(markov);
        for (int i = 0; i < 150; i ++){
            System.out.println(markov.getSentence());
        }
    }
}