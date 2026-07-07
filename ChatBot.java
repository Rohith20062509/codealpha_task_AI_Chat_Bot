public class ChatBot {

    private NLPProcessor nlp;
    private ResponseGenerator generator;

    public ChatBot() {

        nlp = new NLPProcessor();
        generator = new ResponseGenerator();
    }

    public String reply(String message) {

        String processed = nlp.process(message);

        return generator.generateResponse(processed);
    }
}