
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.io.File;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/*
 * Project: TMF2954 Java Programming Group Assignment
 * File: LearningModule.java
 * Creator: Member 1
 * Tester: To be confirmed
 *
 * Purpose:
 * Manages educational lessons and provides
 * a graphical learning interface for Java.
 */

public class LearningModule extends JFrame {

    private final ArrayList<Lesson> lessons = new ArrayList<>();

    private int currentIndex = 0;
    private boolean changingSelection = false;

    private JLabel lessonTitleLabel;
    private JLabel lessonCountLabel;
    private JLabel imageLabel;

    private JProgressBar progressBar;
    private JComboBox<String> lessonSelector;

    private JTextArea explanationArea;
    private JTextArea codeArea;
    private JTextArea outputArea;

    private JButton previousButton;
    private JButton nextButton;

    // Constructor
    public LearningModule() {

        super("Java Learning Module");

        createLessons();
        buildInterface();
        showLesson(0);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(460, 760);
        setMinimumSize(new Dimension(390, 650));
        setLocationRelativeTo(null);
    }

    // Prepare all educational lessons
    private void createLessons() {

        lessons.add(new Lesson(
            "Introduction to Java",
            "Java is a high-level, object-oriented programming language. "
            + "It is commonly used to develop desktop, web and mobile applications. "
            + "Java is also known for its platform independence.",
            "public class Main {\n"
            + "    public static void main(String[] args) {\n"
            + "        System.out.println(\"Hello Java!\");\n"
            + "    }\n"
            + "}",
            "Hello Java!",
            "images/lesson1.png"
        ));

        lessons.add(new Lesson(
            "Java Environment",
            "Java uses three important components: JDK, JRE and JVM. "
            + "The JDK provides development tools such as the compiler. "
            + "The JVM executes Java bytecode.",
            "public class Main {\n"
            + "    public static void main(String[] args) {\n"
            + "        System.out.println(\"Java Environment Ready\");\n"
            + "    }\n"
            + "}",
            "Java Environment Ready",
            "images/lesson2.png"
        ));

        lessons.add(new Lesson(
            "Java Syntax",
            "Java syntax refers to the rules used when writing Java programs. "
            + "A Java program can contain classes and methods. "
            + "Statements normally end with a semicolon.",
            "public class Main {\n"
            + "    public static void main(String[] args) {\n"
            + "        System.out.println(\"Learning Java Syntax\");\n"
            + "    }\n"
            + "}",
            "Learning Java Syntax",
            "images/lesson3.png"
        ));

        lessons.add(new Lesson(
            "Variables",
            "Variables are used to store information in a program. "
            + "Each variable has a name and a data type. "
            + "The stored value can be used and changed during execution.",
            "public class Main {\n"
            + "    public static void main(String[] args) {\n"
            + "        String name = \"Amelia\";\n"
            + "        int age = 21;\n"
            + "        System.out.println(name);\n"
            + "        System.out.println(age);\n"
            + "    }\n"
            + "}",
            "Amelia\n21",
            "images/lesson4.png"
        ));

        lessons.add(new Lesson(
            "Data Types",
            "Data types determine what kind of values a variable can store. "
            + "Common primitive types include int, double, char and boolean. "
            + "String is commonly used to store text.",
            "public class Main {\n"
            + "    public static void main(String[] args) {\n"
            + "        int number = 10;\n"
            + "        double price = 5.50;\n"
            + "        char grade = 'A';\n"
            + "        boolean passed = true;\n"
            + "        System.out.println(number);\n"
            + "        System.out.println(price);\n"
            + "        System.out.println(grade);\n"
            + "        System.out.println(passed);\n"
            + "    }\n"
            + "}",
            "10\n5.5\nA\ntrue",
            "images/lesson5.png"
        ));

        lessons.add(new Lesson(
            "Operators",
            "Operators perform operations on values and variables. "
            + "Arithmetic operators include addition, subtraction, "
            + "multiplication, division and modulus.",
            "public class Main {\n"
            + "    public static void main(String[] args) {\n"
            + "        int a = 10;\n"
            + "        int b = 5;\n"
            + "        System.out.println(a + b);\n"
            + "        System.out.println(a - b);\n"
            + "        System.out.println(a * b);\n"
            + "    }\n"
            + "}",
            "15\n5\n50",
            "images/lesson6.png"
        ));

        lessons.add(new Lesson(
            "Conditional Statements",
            "Conditional statements allow a program to make decisions. "
            + "The if and else statements execute different blocks "
            + "depending on whether a condition is true or false.",
            "public class Main {\n"
            + "    public static void main(String[] args) {\n"
            + "        int mark = 85;\n"
            + "        if (mark >= 50) {\n"
            + "            System.out.println(\"Passed\");\n"
            + "        } else {\n"
            + "            System.out.println(\"Failed\");\n"
            + "        }\n"
            + "    }\n"
            + "}",
            "Passed",
            "images/lesson7.png"
        ));

        lessons.add(new Lesson(
            "Loops",
            "Loops are used to repeat a block of code. "
            + "Java supports for, while and do-while loops. "
            + "A loop continues according to its specified condition.",
            "public class Main {\n"
            + "    public static void main(String[] args) {\n"
            + "        for (int i = 1; i <= 5; i++) {\n"
            + "            System.out.println(i);\n"
            + "        }\n"
            + "    }\n"
            + "}",
            "1\n2\n3\n4\n5",
            "images/lesson8.png"
        ));

        lessons.add(new Lesson(
            "Methods",
            "Methods are reusable blocks of code that perform "
            + "specific tasks. A method can receive parameters "
            + "and return a value to the calling program.",
            "public class Main {\n"
            + "    static void greet() {\n"
            + "        System.out.println(\"Welcome!\");\n"
            + "    }\n"
            + "\n"
            + "    public static void main(String[] args) {\n"
            + "        greet();\n"
            + "    }\n"
            + "}",
            "Welcome!",
            "images/lesson9.png"
        ));

        lessons.add(new Lesson(
            "Arrays",
            "An array stores multiple values of the same data type "
            + "under one variable name. Each element is accessed "
            + "using its index, starting from zero.",
            "public class Main {\n"
            + "    public static void main(String[] args) {\n"
            + "        int[] numbers = {10, 20, 30};\n"
            + "        System.out.println(numbers[0]);\n"
            + "        System.out.println(numbers[1]);\n"
            + "        System.out.println(numbers[2]);\n"
            + "    }\n"
            + "}",
            "10\n20\n30",
            "images/lesson10.png"
        ));
    }

    // Build the graphical user interface
    private void buildInterface() {

        JPanel root = new JPanel(new BorderLayout(10, 12));
        root.setBackground(new Color(245, 247, 251));

        root.setBorder(
            BorderFactory.createEmptyBorder(18, 18, 18, 18)
        );

        setContentPane(root);

        // Header
        JPanel header = new JPanel(new BorderLayout(5, 8));
        header.setOpaque(false);

        JLabel heading = new JLabel("JAVA LEARNING");
        heading.setFont(new Font("SansSerif", Font.BOLD, 23));
        heading.setForeground(new Color(34, 48, 76));

        JLabel subtitle = new JLabel("Learn Java step by step");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));

        lessonCountLabel = new JLabel();
        lessonCountLabel.setFont(
            new Font("SansSerif", Font.BOLD, 13)
        );

        JPanel headingContent = new JPanel(new BorderLayout());
        headingContent.setOpaque(false);
        headingContent.add(heading, BorderLayout.NORTH);
        headingContent.add(subtitle, BorderLayout.SOUTH);

        header.add(headingContent, BorderLayout.NORTH);
        header.add(lessonCountLabel, BorderLayout.SOUTH);

        JPanel selectionPanel = new JPanel(new BorderLayout(5, 5));
        selectionPanel.setOpaque(false);

        lessonSelector = new JComboBox<>();

        for (Lesson lesson : lessons) {
            lessonSelector.addItem(lesson.getTitle());
        }

        selectionPanel.add(
            new JLabel("Choose lesson:"), BorderLayout.WEST
        );

        selectionPanel.add(
            lessonSelector, BorderLayout.CENTER
        );

        progressBar = new JProgressBar(0, lessons.size());
        progressBar.setStringPainted(true);

        JPanel headerBottom = new JPanel(new BorderLayout(5, 5));
        headerBottom.setOpaque(false);
        headerBottom.add(selectionPanel, BorderLayout.NORTH);
        headerBottom.add(progressBar, BorderLayout.SOUTH);

        JPanel completeHeader = new JPanel(new BorderLayout(5, 12));
        completeHeader.setOpaque(false);
        completeHeader.add(header, BorderLayout.NORTH);
        completeHeader.add(headerBottom, BorderLayout.SOUTH);

        root.add(completeHeader, BorderLayout.NORTH);

        // Main lesson content
        JPanel content = new JPanel();
        content.setLayout(
            new javax.swing.BoxLayout(content,
                javax.swing.BoxLayout.Y_AXIS)
        );

        content.setBackground(Color.WHITE);
        content.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        lessonTitleLabel = new JLabel();
        lessonTitleLabel.setFont(
            new Font("SansSerif", Font.BOLD, 21)
        );
        lessonTitleLabel.setForeground(
            new Color(34, 48, 76)
        );
        lessonTitleLabel.setAlignmentX(LEFT_ALIGNMENT);

        content.add(lessonTitleLabel);
        content.add(javax.swing.Box.createVerticalStrut(12));

        // Lesson image area
        imageLabel = new JLabel(
            "Lesson illustration",
            SwingConstants.CENTER
        );

        imageLabel.setPreferredSize(new Dimension(340, 155));
        imageLabel.setMinimumSize(new Dimension(200, 155));
        imageLabel.setMaximumSize(new Dimension(340, 155));
        imageLabel.setOpaque(true);
        imageLabel.setBackground(new Color(232, 240, 250));
        imageLabel.setAlignmentX(LEFT_ALIGNMENT);

        content.add(imageLabel);
        content.add(javax.swing.Box.createVerticalStrut(15));

        // Explanation section
        explanationArea = createTextArea(4);
        content.add(
            createSection("LESSON EXPLANATION", explanationArea)
        );

        content.add(javax.swing.Box.createVerticalStrut(12));

        // Code example section
        codeArea = createTextArea(8);
        codeArea.setFont(
            new Font("Monospaced", Font.PLAIN, 12)
        );

        content.add(
            createSection("JAVA CODE EXAMPLE", codeArea)
        );

        content.add(javax.swing.Box.createVerticalStrut(12));

        // Expected output section
        outputArea = createTextArea(3);
        outputArea.setFont(
            new Font("Monospaced", Font.PLAIN, 13)
        );

        content.add(
            createSection("EXPECTED OUTPUT", outputArea)
        );

        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        root.add(scrollPane, BorderLayout.CENTER);

        // Navigation buttons
        JPanel navigation = new JPanel(new BorderLayout(10, 0));
        navigation.setOpaque(false);

        previousButton = new JButton("Previous");
        nextButton = new JButton("Next Lesson");

        previousButton.addActionListener(this::previousLesson);
        nextButton.addActionListener(this::nextLesson);

        navigation.add(previousButton, BorderLayout.WEST);
        navigation.add(nextButton, BorderLayout.EAST);

        root.add(navigation, BorderLayout.SOUTH);

        // Lesson selection listener
        lessonSelector.addActionListener(e -> {

            if (!changingSelection) {
                showLesson(lessonSelector.getSelectedIndex());
            }

        });
    }

    // Create a text area for lesson information
    private JTextArea createTextArea(int rows) {

        JTextArea area = new JTextArea(rows, 25);

        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(
            new Font("SansSerif", Font.PLAIN, 13)
        );

        area.setBackground(new Color(248, 250, 253));
        area.setBorder(
            BorderFactory.createEmptyBorder(8, 8, 8, 8)
        );

        return area;
    }

    // Create a labelled content section
    private JPanel createSection(String title, JTextArea area) {

        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setOpaque(false);
        panel.setAlignmentX(LEFT_ALIGNMENT);

        JLabel label = new JLabel(title);
        label.setFont(
            new Font("SansSerif", Font.BOLD, 12)
        );

        panel.add(label, BorderLayout.NORTH);
        panel.add(area, BorderLayout.CENTER);

        panel.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 300)
        );

        return panel;
    }

    // Display a selected lesson
    private void showLesson(int index) {

        if (index < 0 || index >= lessons.size()) {
            return;
        }

        currentIndex = index;

        Lesson lesson = lessons.get(currentIndex);

        lessonTitleLabel.setText(lesson.getTitle());

        lessonCountLabel.setText(
            "Lesson " + (currentIndex + 1)
            + " of " + lessons.size()
        );

        progressBar.setValue(currentIndex + 1);
        progressBar.setString(
            ((currentIndex + 1) * 100 / lessons.size()) + "% completed"
        );

        explanationArea.setText(lesson.getExplanation());
        codeArea.setText(lesson.getCodeExample());
        outputArea.setText(lesson.getExpectedOutput());

        loadLessonImage(lesson);

        previousButton.setEnabled(currentIndex > 0);
        nextButton.setText(
            currentIndex == lessons.size() - 1
                ? "Finish"
                : "Next Lesson"
        );

        changingSelection = true;
        lessonSelector.setSelectedIndex(currentIndex);
        changingSelection = false;
    }

    // Load the lesson image
    private void loadLessonImage(Lesson lesson) {

        File imageFile = new File(lesson.getImagePath());

        if (imageFile.exists()) {

            ImageIcon original = new ImageIcon(
                lesson.getImagePath()
            );

            Image scaled = original.getImage().getScaledInstance(
                340, 155, Image.SCALE_SMOOTH
            );

            imageLabel.setIcon(new ImageIcon(scaled));
            imageLabel.setText("");

        } else {

            imageLabel.setIcon(null);
            imageLabel.setText(
                "<html><center>Lesson illustration<br><br>"
                + "Add image: " + lesson.getImagePath()
                + "</center></html>"
            );
        }
    }

    // Navigate to the previous lesson
    private void previousLesson(ActionEvent event) {

        if (currentIndex > 0) {
            showLesson(currentIndex - 1);
        }
    }

    // Navigate to the next lesson
    private void nextLesson(ActionEvent event) {

        if (currentIndex < lessons.size() - 1) {

            showLesson(currentIndex + 1);

        } else {

            javax.swing.JOptionPane.showMessageDialog(
                this,
                "Congratulations! You have completed all 10 lessons!",
                "Learning Completed",
                javax.swing.JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    // Inner class representing each lesson
    // Implements the Learnable interface
    private static class Lesson implements Learnable {

        private final String title;
        private final String explanation;
        private final String codeExample;
        private final String expectedOutput;
        private final String imagePath;

        public Lesson(
            String title,
            String explanation,
            String codeExample,
            String expectedOutput,
            String imagePath
        ) {

            this.title = title;
            this.explanation = explanation;
            this.codeExample = codeExample;
            this.expectedOutput = expectedOutput;
            this.imagePath = imagePath;
        }

        @Override
        public String getTitle() {
            return title;
        }

        @Override
        public String getExplanation() {
            return explanation;
        }

        @Override
        public String getCodeExample() {
            return codeExample;
        }

        @Override
        public String getExpectedOutput() {
            return expectedOutput;
        }

        @Override
        public String getImagePath() {
            return imagePath;
        }
    }

    // Main method to run the learning module
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            LearningModule module = new LearningModule();
            module.setVisible(true);

        });
    }
}
