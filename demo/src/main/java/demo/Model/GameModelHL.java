package demo.Model;

import java.util.*;

public class GameModelHL {
    private final List<SearchTerm> searchTerms = new ArrayList<>();
    private final Map<String, String> termImages = new HashMap<>();
    private int currentScore = 0;
    private int highScore = 0;
    private SearchTerm currentTerm;
    private SearchTerm nextTerm;
    
    public GameModelHL() {
        initializeSearchTerms();
        setupImageMap();
    }
    
    private void initializeSearchTerms() {
        String[] terms = {"Java", "Python", "JavaScript", "C++", "C#", "PHP", "Swift", "Kotlin", "Go", "Rust",
                "Machine Learning", "Artificial Intelligence", "Data Science", "Web Development", 
                "Mobile Apps", "Cloud Computing", "Cybersecurity", "Blockchain", "IoT", "DevOps",
                "React", "Angular", "Vue", "Node.js", "Spring Boot", "Django", "Flask", "Laravel",
                "TensorFlow", "PyTorch", "Keras", "Hadoop", "Spark", "AWS", "Azure", "Google Cloud",
                "Docker", "Kubernetes", "Git", "Jenkins", "SQL", "NoSQL", "MongoDB", "PostgreSQL",
                "Redis", "Kafka", "GraphQL", "REST API", "Microservices", "Serverless"};
        
        Random rand = new Random();
        for (String term : terms) {
            searchTerms.add(new SearchTerm(term, rand.nextInt(1000000) + 50000));
        }
    }

    private void setupImageMap() {
        termImages.put("Java", "https://cdn-icons-png.flaticon.com/512/226/226777.png");
        termImages.put("Python", "https://cdn-icons-png.flaticon.com/512/5968/5968350.png");
        termImages.put("JavaScript", "https://cdn-icons-png.flaticon.com/512/5968/5968292.png");
        termImages.put("C++", "https://cdn-icons-png.flaticon.com/512/6132/6132222.png");
        termImages.put("C#", "https://cdn-icons-png.flaticon.com/512/6132/6132221.png");
        termImages.put("PHP", "https://cdn-icons-png.flaticon.com/512/5968/5968332.png");
        termImages.put("Swift", "https://cdn-icons-png.flaticon.com/512/5968/5968353.png");
        termImages.put("Kotlin", "https://cdn-icons-png.flaticon.com/512/5968/5968354.png");
        termImages.put("Go", "https://cdn-icons-png.flaticon.com/512/6132/6132220.png");
        termImages.put("Rust", "https://cdn-icons-png.flaticon.com/512/6213/6213731.png");
        termImages.put("Machine Learning", "https://cdn-icons-png.flaticon.com/512/2103/2103783.png");
        termImages.put("Artificial Intelligence", "https://cdn-icons-png.flaticon.com/512/2103/2103783.png");
        termImages.put("Data Science", "https://cdn-icons-png.flaticon.com/512/2103/2103783.png");
        termImages.put("React", "https://cdn-icons-png.flaticon.com/512/1183/1183672.png");
        termImages.put("Angular", "https://cdn-icons-png.flaticon.com/512/5968/5968381.png");
        termImages.put("Vue", "https://cdn-icons-png.flaticon.com/512/1183/1183672.png");
        termImages.put("Node.js", "https://cdn-icons-png.flaticon.com/512/919/919825.png");
        termImages.put("Spring Boot", "https://cdn-icons-png.flaticon.com/512/226/226777.png");
        termImages.put("Django", "https://cdn-icons-png.flaticon.com/512/5968/5968350.png");
        termImages.put("Flask", "https://cdn-icons-png.flaticon.com/512/5968/5968350.png");
        termImages.put("Laravel", "https://cdn-icons-png.flaticon.com/512/5968/5968332.png");
        termImages.put("AWS", "https://cdn-icons-png.flaticon.com/512/873/873107.png");
        termImages.put("Azure", "https://cdn-icons-png.flaticon.com/512/873/873107.png");
        termImages.put("Google Cloud", "https://cdn-icons-png.flaticon.com/512/873/873107.png");
        termImages.put("Docker", "https://cdn-icons-png.flaticon.com/512/919/919853.png");
        termImages.put("Kubernetes", "https://cdn-icons-png.flaticon.com/512/919/919853.png");
        termImages.put("Git", "https://cdn-icons-png.flaticon.com/512/4494/4494748.png");
        termImages.put("Jenkins", "https://cdn-icons-png.flaticon.com/512/2103/2103790.png");
        termImages.put("MongoDB", "https://cdn-icons-png.flaticon.com/512/873/873107.png");
        termImages.put("PostgreSQL", "https://cdn-icons-png.flaticon.com/512/873/873107.png");
        termImages.put("Redis", "https://cdn-icons-png.flaticon.com/512/873/873107.png");
        termImages.put("Kafka", "https://cdn-icons-png.flaticon.com/512/2103/2103790.png");
        termImages.put("GraphQL", "https://cdn-icons-png.flaticon.com/512/2103/2103790.png");
        termImages.put("REST API", "https://cdn-icons-png.flaticon.com/512/2103/2103790.png");
    }
    
    public void pickNewTerms() {
        Collections.shuffle(searchTerms);
        currentTerm = searchTerms.get(0);
        nextTerm = searchTerms.get(1);
    }
    
    public boolean checkGuess(boolean isHigher) {
        return isHigher ? 
            nextTerm.volume() > currentTerm.volume() : 
            nextTerm.volume() < currentTerm.volume();
    }
    
    public void advanceRound() {
        currentTerm = nextTerm;
        nextTerm = searchTerms.get((searchTerms.indexOf(nextTerm) + 1) % 33);
    }
    
    public void updateScores() {
        currentScore++;
        if (currentScore > highScore) {
            highScore = currentScore;
        }
    }
    
    public void resetGame() {
        currentScore = 0;
    }
    
    // Getters
    public int getCurrentScore() { return currentScore; }
    public int getHighScore() { return highScore; }
    public SearchTerm getCurrentTerm() { return currentTerm; }
    public SearchTerm getNextTerm() { return nextTerm; }
    public Map<String, String> getTermImages() { return termImages; }
    
    public record SearchTerm(String term, int volume) {}
}
