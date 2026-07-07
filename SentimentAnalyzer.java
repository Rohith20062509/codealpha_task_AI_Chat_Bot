public class SentimentAnalyzer {

    public String analyze(String text) {

        text = text.toLowerCase();

        if(text.contains("happy")
                || text.contains("good"))
            return "positive";

        if(text.contains("sad")
                || text.contains("bad"))
            return "negative";

        return "neutral";
    }
}