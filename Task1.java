/* Topic: Collections / Arrays

        Part: 1

        1. Find in Google song ""beatles yellow submarine""
        2. Save this song as String
        3. Remove all "","" , ""\n "" and convert all words to lowercase (Programmatically!)
        4. Make an array[] (not a List) from the string (array of words)
        5. Print to consol word and how many times it appeared in the array"

        Part: 2

        1. Update Task #1 to use collections to count the words.  (Put song from array to List)
        2. Remove all duplicate words from the song and print to console
        3. Sort song words by String length. "

        Part: 3

        1. Take List<String> of song from task1
        2. Remove all world ""yellow"" and ""submarine""
        3. Print the result."

        Part 4:

        1. Save song ""beatles yellow submarine"" to txt file
        2. Read song from file (serialization, use a try with resources)
        3. Define a custom exception : BeatlesException extending Exception, add a ""Beatles"" to a caught exception message
        4. Create a method which verifies if some random string (ex: ""Show must go on!"") can be found in song above
        5. Throw BeatlesException defined above if a given random string is not found in your song text."
*/
package Part2;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Task1 {

    public static class BeatlesException extends Exception {
        public BeatlesException(String message) {
            super(message);
        }

        public BeatlesException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    public static void main(String[] args) {
        String song = """
                In the town where I was born
                Lived a man who sailed to sea
                And he told us of his life
                In the land of submarines
                So we sailed on to the sun
                'Til we found the sea of green
                And we lived beneath the waves
                In our yellow submarine
                We all live in a yellow submarine
                Yellow submarine, yellow submarine
                We all live in a yellow submarine
                Yellow submarine, yellow submarine
                And our friends are all aboard
                Many more of them live next door
                And the band begins to play
                We all live in a yellow submarine
                Yellow submarine, yellow submarine
                We all live in a yellow submarine
                Yellow submarine, yellow submarine
                Full steam ahead, Mister Boatswain, full steam ahead
                Full steam ahead it is, Sergeant
                Cut the cable! Drop the cable!
                Aye sir, aye
                Captain! Captain!
                As we live a life of ease (a life of ease)
                Every one of us (every one of us), has all we need (has all we need)
                Sky of blue (sky of blue) and sea of green (sea of green)
                In our yellow (in our yellow) submarine (submarine, ha-ha)
                We all live in a yellow submarine
                Yellow submarine, yellow submarine
                We all live in a yellow submarine
                Yellow submarine, yellow submarine
                We all live in a yellow submarine
                Yellow submarine, yellow submarine
                We all live in a yellow submarine
                Yellow submarine, yellow submarine
                """;

        String cleaned = song
                .replace(",", "")
                .replace("\"", "")
                .replace("\n", " ")
                .toLowerCase();

        String[] wordsArray = cleaned.trim().split("\\s+");

        System.out.println("------PART 1------");
        for (int i = 0; i < wordsArray.length; i++) {
            if (wordsArray[i] != null && !wordsArray[i].isBlank()) {
                String currentWord = wordsArray[i];
                int count = 0;
                for (String word : wordsArray) {
                    if (currentWord.equals(word)) {
                        count++;
                    }
                }
                boolean alreadyPrinted = false;
                for (int j = 0; j < i; j++) {
                    if (currentWord.equals(wordsArray[j])) {
                        alreadyPrinted = true;
                        break;
                    }
                }
                if (!alreadyPrinted) {
                    System.out.println(currentWord + " -> " + count);
                }
            }
        }

        System.out.println("\n------PART 2------");

        List<String> wordsList = new ArrayList<>(Arrays.asList(wordsArray));

        Map<String, Integer> wordCount = new HashMap<>();
        for (String word : wordsList) {
            if (word != null && !word.isBlank()) {
                wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
            }
        }

        System.out.println("Word counts using collections:");
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        Set<String> uniqueWords = new LinkedHashSet<>();
        for (String word : wordsList) {
            if (word != null && !word.isBlank()) {
                uniqueWords.add(word);
            }
        }

        System.out.println("\nSong without duplicates:");
        System.out.println(String.join(" ", uniqueWords));

        List<String> sortedByLength = new ArrayList<>(uniqueWords);
        sortedByLength.sort(Comparator.comparingInt(String::length));

        System.out.println("\nUnique words sorted by length:");
        for (String word : sortedByLength) {
            System.out.println(word + " (length: " + word.length() + ")");
        }

        System.out.println("\n------PART 3------ ");

        List<String> songWithoutYellowSubmarine = new ArrayList<>(wordsList);
        songWithoutYellowSubmarine.removeIf(word ->
                word.equalsIgnoreCase("yellow") || word.equalsIgnoreCase("submarine"));

        System.out.println("Song without 'yellow' and 'submarine':");
        System.out.println(String.join(" ", songWithoutYellowSubmarine));

        System.out.println("\n------PART 4------");

        String filePath = "yellow_submarine.txt";

        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(song);
            System.out.println("Song successfully written to: " + filePath);
        } catch (IOException e) {
            System.out.println("Error writing song to file: " + e.getMessage());
        }

        StringBuilder songFromFile = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                songFromFile.append(line).append("\n");
            }
            System.out.println("Song successfully read from file.");
        } catch (IOException e) {
            System.out.println("Error reading song from file: " + e.getMessage());
        }

        String searchString1 = "yellow submarine";
        String searchString2 = "Show must go on!";

        try {
            verifyStringInSong(songFromFile.toString(), searchString1);
            System.out.println("\"" + searchString1 + "\" was found in the song.");
        } catch (BeatlesException e) {
            System.out.println("BeatlesException caught: " + e.getMessage());
        }

        try {
            verifyStringInSong(songFromFile.toString(), searchString2);
            System.out.println("\"" + searchString2 + "\" was found in the song.");
        } catch (BeatlesException e) {
            System.out.println("BeatlesException caught: " + e.getMessage());
        }
    }

    public static void verifyStringInSong(String songText, String searchString) throws BeatlesException {
        if (songText == null || searchString == null
                || !songText.toLowerCase().contains(searchString.toLowerCase())) {
            throw new BeatlesException("Beatles: string \"" + searchString + "\" was not found in the song!");
        }
    }
}

