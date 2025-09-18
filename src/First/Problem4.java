package First;

public class Problem4 {

	public static void main(String[] args) {
		// Soliloquy text
        String text = "To be or not to be, that is the question;"
            + " Whether `tis nobler in the mind to suffer"
            + " the slings and arrows of outrageous fortune,"
            + " or to take arms against a sea of troubles,"
            + " and by opposing end them?";

        // Definition of "word": continuous letters only (ignore punctuation/numbers)
        // Split on any non-letter characters
        String[] words = text.split("[^A-Za-z]+");

        // Bubble sort
        boolean swapped;
        do {
            swapped = false;
            for (int i = 0; i < words.length - 1; i++) {
                if (words[i].compareToIgnoreCase(words[i + 1]) > 0) {
                    // Swap words[i] and words[i+1]
                    String temp = words[i];
                    words[i] = words[i + 1];
                    words[i + 1] = temp;
                    swapped = true;
                }
            }
        } while (swapped);

        // Print sorted words
        System.out.println("Sorted words (alphabetical order):");
        for (String word : words) {
            if (!word.isEmpty()) { // skip empty strings
                System.out.println(word.toLowerCase());
            }
        }

	}

}
