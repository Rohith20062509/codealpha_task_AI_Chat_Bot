public class NLPProcessor {

    public String process(String input) {

        input = input.toLowerCase();
        input = input.replace("?", "");
        input = input.replace(".", "");

        return input.trim();
    }
}