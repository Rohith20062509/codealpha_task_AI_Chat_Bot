public class ResponseGenerator {

    private KnowledgeBase kb;
    private SentimentAnalyzer sentiment;

    public ResponseGenerator() {

        kb = new KnowledgeBase();
        sentiment = new SentimentAnalyzer();
    }

    public String generateResponse(String input) {

        if(kb.contains(input))
            return kb.get(input);

        String mood =
                sentiment.analyze(input);

        if(mood.equals("positive"))
            return "That's wonderful to hear!";

        if(mood.equals("negative"))
            return "I'm sorry to hear that.";

        if(input.contains("how are you"))
            return "I'm doing great!";

        return "Sorry, I don't understand.";
    }
}