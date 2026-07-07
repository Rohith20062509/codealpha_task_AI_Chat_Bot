import java.awt.*;
import java.time.LocalTime;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class ChatBotGUI {

    private JTextArea chatArea;
    private JTextField inputField;
    private ChatBot bot;

    public ChatBotGUI() {

        bot = new ChatBot();

        JFrame frame = new JFrame(" AI ChatBot");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        Color bgColor = new Color(24, 24, 27);
        Color panelColor = new Color(39, 39, 42);
        Color textColor = Color.WHITE;

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(bgColor);

        JPanel header = new JPanel();
        header.setBackground(new Color(59, 130, 246));
        header.setPreferredSize(new Dimension(800, 60));

        JLabel title = new JLabel(" AI Assistant");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));

        header.add(title);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setBackground(bgColor);
        chatArea.setForeground(textColor);
        chatArea.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);

        chatArea.append(
            
                "       AI ASSISTANT\n" +
              
                "Hello Rohith \n" +
                "Ask me anything about:\n" +
                "• Java\n" +
                "• OOP\n" +
                "• Programming\n" +
                "• Technology\n\n"
        );

        JScrollPane scrollPane = new JScrollPane(chatArea);
        scrollPane.setBorder(null);

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setBackground(panelColor);
        bottomPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        inputField = new JTextField();
        inputField.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        JButton sendButton = new JButton("Send ➤");
        sendButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        sendButton.setFocusPainted(false);

        sendButton.addActionListener(e -> sendMessage());

        inputField.addActionListener(e -> sendMessage());

        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    private void sendMessage() {

        String userText = inputField.getText().trim();

        if (userText.isEmpty()) {
            return;
        }

        String time =
                LocalTime.now()
                        .withNano(0)
                        .toString();

        chatArea.append(
                "\n[" + time + "] You:\n" +
                userText + "\n\n"
        );

        String response = bot.reply(userText);

        chatArea.append(
                "[" + time + "] Bot:\n" +
                response + "\n"
        );

        ChatHistory.save(userText, response);

        inputField.setText("");

        chatArea.setCaretPosition(
                chatArea.getDocument().getLength()
        );
    }
}