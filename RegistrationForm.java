import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.util.ArrayList;

public class RegistrationForm extends JFrame {

    JTextField firstName, lastName;
    JPasswordField password;
    JList<String> countryList;
    JCheckBox lang1, lang2, lang3, lang4, lang5;
    JRadioButton male, female;
    JTextArea infoArea;
    JLabel fileLabel, photoLabel;
    File selectedPhoto;

    public RegistrationForm() {

        setTitle("STUDENT REGISTRATION FORM");
        setSize(650, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ----------- Background Image Panel -----------
        JPanel mainPanel = new JPanel() {
            Image bgImage;
            {
                try {
                    bgImage = ImageIO.read(new File("123.png")); // set your background image path
                } catch (IOException e) {
                    System.out.println("Background image not found!");
                }
                setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
            }

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (bgImage != null) {
                    g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        mainPanel.setOpaque(false);

        // ----------- Personal Info Panel -----------
        JPanel personalPanel = createPanelWithBorder("Personal Information", new Color(255, 255, 255, 180));
        personalPanel.setLayout(new GridLayout(3, 2, 10, 10));

        firstName = new JTextField();
        lastName = new JTextField();
        password = new JPasswordField();

        limitTextField(firstName, 15);
        limitTextField(lastName, 15);

        setTextHighlight(firstName, Color.BLUE);
        setTextHighlight(lastName, Color.BLUE);
        setTextHighlight(password, Color.RED);

        personalPanel.add(new JLabel("First Name"));
        personalPanel.add(firstName);
        personalPanel.add(new JLabel("Last Name"));
        personalPanel.add(lastName);
        personalPanel.add(new JLabel("Password"));
        personalPanel.add(password);

        // ----------- Address Panel -----------
        JPanel addressPanel = createPanelWithBorder("Select Your Country (EAC)", new Color(255, 255, 255, 180));
        String[] countries = { "Rwanda", "Burundi", "Kenya", "Uganda", "Tanzania", "South Sudan", "DR Congo" };
        countryList = new JList<>(countries);
        countryList.setVisibleRowCount(4);
        countryList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        addressPanel.add(new JScrollPane(countryList));

        // ----------- Language Panel -----------
        JPanel langPanel = createPanelWithBorder("Languages You Speak", new Color(255, 255, 255, 180));
        lang1 = new JCheckBox("English");
        lang2 = new JCheckBox("French");
        lang3 = new JCheckBox("Kinyarwanda");
        lang4 = new JCheckBox("Swahili");
        lang5 = new JCheckBox("Spanish");

        langPanel.add(lang1);
        langPanel.add(lang2);
        langPanel.add(lang3);
        langPanel.add(lang4);
        langPanel.add(lang5);

        // ----------- Gender Panel -----------
        JPanel genderPanel = createPanelWithBorder("Gender", new Color(255, 255, 255, 180));
        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        male.setOpaque(false);
        female.setOpaque(false);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        genderPanel.add(male);
        genderPanel.add(female);

        // ----------- Additional Info Panel -----------
        JPanel infoPanel = createPanelWithBorder("Additional Information", new Color(255, 255, 255, 180));
        infoArea = new JTextArea(4, 30);
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);
        infoPanel.add(new JScrollPane(infoArea));

        // ----------- File Upload Panel with Photo Display -----------
        JPanel filePanel = createPanelWithBorder("Attach Your Picture", new Color(255, 255, 255, 180));
        JButton uploadBtn = new JButton("Choose File");
        fileLabel = new JLabel("No file selected");
        photoLabel = new JLabel();
        photoLabel.setPreferredSize(new Dimension(100, 100));
        photoLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        uploadBtn.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            int result = chooser.showOpenDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                selectedPhoto = chooser.getSelectedFile();
                fileLabel.setText(selectedPhoto.getName());
                try {
                    BufferedImage img = ImageIO.read(selectedPhoto);
                    Image scaled = img.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
                    photoLabel.setIcon(new ImageIcon(scaled));
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        });

        filePanel.add(uploadBtn);
        filePanel.add(fileLabel);
        filePanel.add(photoLabel);

        // ----------- Buttons Panel -----------
        JPanel buttonPanel = createPanelWithBorder("", new Color(255, 255, 255, 180));
        JButton submitBtn = new JButton("Submit");
        JButton clearBtn = new JButton("Clear Form");

        // ---- Customize Buttons Colors ----
        submitBtn.setBackground(new Color(34, 139, 34)); // green
        submitBtn.setForeground(Color.WHITE);
        clearBtn.setBackground(new Color(220, 20, 60)); // red
        clearBtn.setForeground(Color.WHITE);

        // Hover effects
        addHoverEffect(submitBtn, new Color(50, 205, 50));
        addHoverEffect(clearBtn, new Color(255, 69, 0));

        clearBtn.addActionListener(e -> clearForm());
        submitBtn.addActionListener(e -> submitForm());

        buttonPanel.add(submitBtn);
        buttonPanel.add(clearBtn);

        // Add panels to mainPanel with spacing
        mainPanel.add(personalPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(addressPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(langPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(genderPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(infoPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(filePanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(buttonPanel);

        add(mainPanel);
    }

    private JPanel createPanelWithBorder(String title, Color bgColor) {
        JPanel panel = new JPanel();
        panel.setBorder(new TitledBorder(title));
        panel.setBackground(bgColor);
        return panel;
    }

    private void limitTextField(JTextField field, int limit) {
        AbstractDocument doc = (AbstractDocument) field.getDocument();
        doc.setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr)
                    throws BadLocationException {
                if ((fb.getDocument().getLength() + string.length()) <= limit)
                    super.insertString(fb, offset, string, attr);
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                    throws BadLocationException {
                if ((fb.getDocument().getLength() - length + text.length()) <= limit)
                    super.replace(fb, offset, length, text, attrs);
            }
        });
    }

    private void setTextHighlight(JTextComponent field, Color color) {
        field.setCaretColor(color);
        field.setForeground(Color.BLACK);
        field.addCaretListener(e -> field.setSelectionColor(color));
    }

    private void clearForm() {
        firstName.setText("");
        lastName.setText("");
        password.setText("");
        countryList.clearSelection();
        lang1.setSelected(false);
        lang2.setSelected(false);
        lang3.setSelected(false);
        lang4.setSelected(false);
        lang5.setSelected(false);
        male.setSelected(false);
        female.setSelected(false);
        infoArea.setText("");
        fileLabel.setText("No file selected");
        photoLabel.setIcon(null);
        selectedPhoto = null;
    }

    private void submitForm() {
        String first = firstName.getText();
        String last = lastName.getText();
        String pass = new String(password.getPassword());
        String country = countryList.getSelectedValue();
        ArrayList<String> languages = new ArrayList<>();
        if (lang1.isSelected())
            languages.add("English");
        if (lang2.isSelected())
            languages.add("French");
        if (lang3.isSelected())
            languages.add("Kinyarwanda");
        if (lang4.isSelected())
            languages.add("Swahili");
        if (lang5.isSelected())
            languages.add("Spanish");
        String gender = male.isSelected() ? "Male" : female.isSelected() ? "Female" : "";
        String info = infoArea.getText();
        String photo = selectedPhoto != null ? selectedPhoto.getAbsolutePath() : "No photo";

        JOptionPane.showMessageDialog(this,
                "First Name: " + first + "\n" +
                        "Last Name: " + last + "\n" +
                        "Password: " + pass + "\n" +
                        "Country: " + country + "\n" +
                        "Languages: " + languages + "\n" +
                        "Gender: " + gender + "\n" +
                        "Additional Info: " + info + "\n" +
                        "Photo Path: " + photo,
                "Registration Info",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void addHoverEffect(JButton button, Color hoverColor) {
        Color original = button.getBackground();
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(original);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RegistrationForm().setVisible(true));
    }
}