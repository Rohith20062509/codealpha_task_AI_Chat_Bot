import java.io.FileWriter;

public class ChatHistory {

    public static void save(
            String user,
            String bot) {

        try {

            FileWriter writer =
                    new FileWriter(
                            "chat_history.txt",
                            true);

            writer.write(
                    "User: "
                    + user + "\n");

            writer.write(
                    "Bot: "
                    + bot + "\n\n");

            writer.close();

        } catch(Exception e) {

            System.out.println(
                    "History save failed"
            );
        }
    }
}