import java.util.*;

public class DataStore {
    public static HashMap<String, Integer> votes = new HashMap<>();
    public static ArrayList<String> candidates = new ArrayList<>();
    public static HashSet<String> votedUsers = new HashSet<>();

    static {
        candidates.add("Alice");
        candidates.add("Bob");
        candidates.add("Charlie");

        for (String candidate : candidates) {
            votes.put(candidate, 0);
        }
    }

    public static void vote(String candidate) {
        votes.put(candidate, votes.get(candidate) + 1);
    }

    public static Map<String, Integer> getResults() {
        return votes;
    }
}
