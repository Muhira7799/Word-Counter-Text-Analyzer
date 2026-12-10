import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;
public class WordAnalyzer {
	
	public static void main(String[] args) {
	    System.out.println("===== WORD COUNTER & TEXT ANALYZER =====");
	    String article = readFile("sample_article.txt");

	    String cleanedText = cleanText(article);

	    System.out.println("Cleaned text:");
	    System.out.println(cleanedText);
	    String[] words = cleanedText.split("\\s+");

	    System.out.println("Total words: " + words.length);
	    Map<String, Integer> wordFrequency = new HashMap<>();

	    for (String word : words) {
	        wordFrequency.put(word, wordFrequency.getOrDefault(word, 0) + 1);
	    }

	    System.out.println("Unique words: " + wordFrequency.size());
	    String[] sentences = article.split("[.!?]+");

	    int sentenceCount = sentences.length;

	    double averageSentenceLength = (double) words.length / sentenceCount;

	    System.out.println("Total sentences: " + sentenceCount);
	    System.out.println("Average sentence length: " + averageSentenceLength);
	    
	    List<Map.Entry<String, Integer>> sortedWords =
	            new ArrayList<>(wordFrequency.entrySet());

	    sortedWords.sort(
	    	    Map.Entry.<String, Integer>comparingByValue(
	    	        Comparator.reverseOrder()
	    	    ).thenComparing(Map.Entry.comparingByKey())
	    	);
	    System.out.println("\nTop 10 most frequent words:");

	    for (int i = 0; i < Math.min(10, sortedWords.size()); i++) {
	        System.out.println(
	                sortedWords.get(i).getKey() + " : "
	                + sortedWords.get(i).getValue()
	        );
	    }
	    
	}
	public static String readFile(String fileName) {
	    StringBuilder content = new StringBuilder();

	    try (BufferedReader reader =
	             new BufferedReader(new FileReader(fileName))) {

	        String line;

	        while ((line = reader.readLine()) != null) {
	            content.append(line).append(" ");
	        }

	    } catch (IOException e) {
	        System.out.println("Error reading file: " + e.getMessage());
	    }

	    return content.toString();
	}
	public static String cleanText(String text) {
	    return text.toLowerCase()
	               .replaceAll("[^a-z0-9\\s]", " ")
	               .replaceAll("\\s+", " ")
	               .trim();
	}
}
