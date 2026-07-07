import java.util.HashMap;

public class KnowledgeBase {

    private HashMap<String,String> data;

    public KnowledgeBase() {

        data = new HashMap<>();

        data.put("hello","Hello! How can I help you?");
        data.put("hi","Hi there!");
        data.put("java","Java is an Object Oriented Programming language.");
        data.put("oop","OOP stands for Object Oriented Programming.");
        data.put("bye","Goodbye!");
    }

    public boolean contains(String key) {

        return data.containsKey(key);
    }

    public String get(String key) {

        return data.get(key);
    }

    public void learn(String q,String a) {

        data.put(q,a);
    }
}