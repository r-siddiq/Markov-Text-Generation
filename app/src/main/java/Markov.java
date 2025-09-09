/**
 * @author Rahim Siddiq
 * Markov Text Generator
 * 07/18/2024
 */

import java.io.*;
import java.util.*;

public class Markov {
    /**
     * Constant Fields
     */
    private static final String BEGINS_SENTENCE = "__$";
    private static final String PUNCTUATION_MARKS = ".!?";

    /**
     * Member Fields
     */
    private HashMap<String, ArrayList<String>> words;
    private String prevWord;

    /**
     * Constructor for Markov Class
     * Initializes the HashMap words with the key BEGINS_SENTENCE and a value of a new ArrayList
     * Sets preWord to BEGINS_SENTENCE.
     */
    public Markov() {
        words = new HashMap<>();
        words.put(BEGINS_SENTENCE, new ArrayList<>());
        prevWord = BEGINS_SENTENCE;
    }

    /**
     * Getter for the words HashMap
     * @return words
     */
    public HashMap<String, ArrayList<String>> getWords() {
        return words;
    }

    /**
     * Reads in file specified by String filename
     * @param filename of file being read
     */
    public void addFromFile(String filename) {
        try {
            Scanner scanner = new Scanner(new File(filename));
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                addLine(line);
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * Takes String line as input and parses into words send to addWord
     * @param line being read
     */
    public void addLine(String line) {
        if (line.length() > 0) {
            String[] wordsArray = line.split("\\s+");
            for (String word : wordsArray) {
                addWord(word);
            }
        }
    }

    /**
     * Adds word to HashMap words
     * @param word being read
     */
    public void addWord(String word) {
        if (prevWord != null && endsWithPunctuation(prevWord)) {
            words.get(BEGINS_SENTENCE).add(word);
        } else {
            words.computeIfAbsent(prevWord, k -> new ArrayList<>()).add(word);
        }
        prevWord = word;
    }

    /**
     * Generates a random sentence based on words HashMap
     * @return a random sentence
     */
    public String getSentence() {
        StringBuilder sentence = new StringBuilder();
        String currentWord = randomWord(BEGINS_SENTENCE);

        while (!endsWithPunctuation(currentWord)) {
            sentence.append(currentWord).append(" ");
            currentWord = randomWord(currentWord);
        }
        sentence.append(currentWord);
        return sentence.toString().trim();
    }

    /**
     * Generates a randomWord
     * @param word the word to use as key
     * @return randomWord a random word from
     */
    public String randomWord(String word) {
        ArrayList<String> wordList = words.get(word);
        if (wordList == null || wordList.isEmpty()) {
            return BEGINS_SENTENCE;
        }
        Random random = new Random();
        return wordList.get(random.nextInt(wordList.size()));
    }

    /**
     * Checks if word ends with punctuation
     * @param word word to check if it ends in punctuation
     * @return true if ends in punctuation otherwise false
     */
    public static boolean endsWithPunctuation(String word) {
        if (word.isEmpty()) return false;
        char lastChar = word.charAt(word.length() - 1);
        return PUNCTUATION_MARKS.indexOf(lastChar) != -1;
    }

    /**
     * Shows list of words in HashMap
     * @return string of words
     */
    @Override
    public String toString() {
        return words.toString();
    }
}