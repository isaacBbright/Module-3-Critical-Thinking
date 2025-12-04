// UserInterfaceApp.java
// Critical Thinking Assignment (70 Points): Creating a User Interface
// Updated: Green background hue changes randomly on EVERY selection.

import javax.swing.*;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class UserInterfaceApp extends JFrame {

    private JTextArea textArea;
    private final Random rand = new Random(); // single Random instance

    public UserInterfaceApp() {
        super("User Interface Assignment");
        initUI();
    }

    // Generate a random "green-ish" color using HSB so changes are obvious
    private Color generateRandomGreen() {
        // Hue range around green (approx 0.25–0.40)
        float hue = 0.25f + rand.nextFloat() * 0.15f;
        // Random saturation and brightness for variety
        float saturation = 0.5f + rand.nextFloat() * 0.5f;   // 0.5–1.0
        float brightness = 0.6f + rand.nextFloat() * 0.4f;   // 0.6–1.0
        return Color.getHSBColor(hue, saturation, brightness);
    }

    private String toHex(Color c) {
        return String.format("#%02X%02X%02X",
                c.getRed(), c.getGreen(), c.getBlue());
    }

    private void initUI() {
        // Center text box
        textArea = new JTextArea();
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        // Menu bar and menu
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Options");

        JMenuItem showDateTimeItem = new JMenuItem("Show Date and Time");
        JMenuItem writeToFileItem = new JMenuItem("Write Text to log.txt");
        JMenuItem randomGreenItem = new JMenuItem("Green Background (Random Hue)");
        JMenuItem exitItem = new JMenuItem("Exit");

        menu.add(showDateTimeItem);
        menu.add(writeToFileItem);
        menu.add(randomGreenItem);
        menu.addSeparator();
        menu.add(exitItem);

        menuBar.add(menu);
        setJMenuBar(menuBar);

        // 1) Show date/time in text box
        showDateTimeItem.addActionListener(e -> {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String timestamp = now.format(formatter);
            textArea.append("Current date and time: " + timestamp + "\n");
        });

        // 2) Write text box contents to log.txt
        writeToFileItem.addActionListener(e -> {
            String content = textArea.getText();
            try (BufferedWriter writer =
                         new BufferedWriter(new FileWriter("log.txt", true))) {
                writer.write(content);
                writer.newLine();
                JOptionPane.showMessageDialog(
                        this,
                        "Text successfully written to log.txt",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Error writing to log.txt: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // 3) Random green background (new hue every click)
        randomGreenItem.addActionListener(e -> {
            Color newGreen = generateRandomGreen();

            // Change frame background
            getContentPane().setBackground(newGreen);

            // Lighten the text area background for readability
            textArea.setBackground(new Color(
                    Math.min(255, newGreen.getRed() + 20),
                    Math.min(255, newGreen.getGreen() + 20),
                    Math.min(255, newGreen.getBlue() + 20)
            ));

            // Update menu text to show the *current* hex color
            randomGreenItem.setText("Green Background " + toHex(newGreen));
        });

        // 4) Exit program
        exitItem.addActionListener(e -> System.exit(0));

        // Frame setup
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null); // center on screen
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new UserInterfaceApp().setVisible(true);
        });
    }
}
