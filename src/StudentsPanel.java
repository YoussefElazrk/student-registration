import javax.swing.*;
import javax.swing.plaf.FontUIResource;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.StyleContext;
import java.awt.*;
import java.util.Locale;
import java.util.Random;

public class StudentsPanel extends JFrame {
    private JPanel mainPanel;
    private JTable studentTable;
    private JButton addNewButton;
    private JButton deleteButton;
    private JButton editButton;

    public StudentsPanel() {
        setTitle("Student Registration");
        setSize(800, 600);
        setContentPane(mainPanel);

        String[] columnNames = {
                "ID",
                "Name",
                "Age",
                "Email",
                "Phone"
        };


        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        studentTable.setModel(model);
        model.addRow(new Object[]{"1", "Youssef Elazrk", "20", "youssefelazrk9@gmail.com", "01097300964"});
        model.addRow(new Object[]{"2", "Salma Ibrahim", "21", "salma@gmail.com", "01123456789"});
        model.addRow(new Object[]{"3", "Omar Adel", "22", "omar@gmail.com", "01234567890"});
        model.addRow(new Object[]{"4", "Mariam Hassan", "19", "mariam@gmail.com", "01555667788"});
        model.addRow(new Object[]{"5", "Nour Adel", "23", "nour.adel@gmail.com", "01234567890"});
        model.addRow(new Object[]{"6", "Hassan Mostafa", "21", "hassan.mostafa@gmail.com", "01011223344"});
        model.addRow(new Object[]{"7", "Aya Khaled", "20", "aya.khaled@gmail.com", "01122334455"});
        model.addRow(new Object[]{"8", "Karim Fouad", "24", "karim.fouad@gmail.com", "01233445566"});
        model.addRow(new Object[]{"9", "Salma Tarek", "22", "salma.tarek@gmail.com", "01555667788"});
        model.addRow(new Object[]{"10", "Omar Sherif", "19", "omar.sherif@gmail.com", "01066778899"});
        model.addRow(new Object[]{"11", "Menna Ibrahim", "23", "menna.ibrahim@gmail.com", "01177889900"});
        model.addRow(new Object[]{"12", "Ahmed Samir", "20", "ahmed.samir@gmail.com", "01288990011"});


        deleteButton.addActionListener(e -> {
            int selectedRow = studentTable.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a student first.");
                return;
            }

            String name = model.getValueAt(selectedRow, 1).toString();
            int answer = JOptionPane.showConfirmDialog(this, "Delete " + name + "?", "Delete Student", JOptionPane.YES_NO_OPTION);

            if (answer == JOptionPane.YES_OPTION) {
                model.removeRow(selectedRow);
            }

        });

        addNewButton.addActionListener(e -> {
            JTextField nameField = new JTextField();
            JTextField ageField = new JTextField();
            JTextField emailField = new JTextField();
            JTextField phoneField = new JTextField();

            Object[] message = {"Name:", nameField, "Age:", ageField, "Email:", emailField, "Phone:", phoneField};

            int result = JOptionPane.showConfirmDialog(this, message, "Add New Student", JOptionPane.OK_CANCEL_OPTION);

            if (result == JOptionPane.OK_OPTION) {
                String name = nameField.getText().trim();
                String age = ageField.getText().trim();

                if (name.isEmpty() || age.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Name and Age cannot be empty.");
                    return;
                }

                int maxId = 0;
                for (int i = 0; i < model.getRowCount(); i++) {
                    int id = Integer.parseInt(model.getValueAt(i, 0).toString());
                    if (id > maxId) {
                        maxId = id;
                    }
                }

                String id = String.valueOf(maxId + 1);
                model.addRow(new Object[]{id, name, age, emailField.getText(), phoneField.getText()});
            }
        });

        editButton.addActionListener(e -> {
            int selectedRow = studentTable.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a student first.");
                return;
            }

            JTextField nameField = new JTextField(model.getValueAt(selectedRow, 1).toString());
            JTextField ageField = new JTextField(model.getValueAt(selectedRow, 2).toString());
            JTextField emailField = new JTextField(model.getValueAt(selectedRow, 3).toString());
            JTextField phoneField = new JTextField(model.getValueAt(selectedRow, 4).toString());

            Object[] message = {"Name:", nameField, "Age:", ageField, "Email:", emailField, "Phone:", phoneField};

            int result = JOptionPane.showConfirmDialog(this, message, "Edit Student", JOptionPane.OK_CANCEL_OPTION);

            if (result == JOptionPane.OK_OPTION) {
                model.setValueAt(nameField.getText(), selectedRow, 1);
                model.setValueAt(ageField.getText(), selectedRow, 2);
                model.setValueAt(emailField.getText(), selectedRow, 3);
                model.setValueAt(phoneField.getText(), selectedRow, 4);
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    {
// GUI initializer generated by IntelliJ IDEA GUI Designer
// >>> IMPORTANT!! <<<
// DO NOT EDIT OR ADD ANY CODE HERE!
        $$$setupUI$$$();
    }

    /**
     * Method generated by IntelliJ IDEA GUI Designer
     * >>> IMPORTANT!! <<<
     * DO NOT edit this method OR call it in your code!
     *
     * @noinspection ALL
     */
    private void $$$setupUI$$$() {
        mainPanel = new JPanel();
        mainPanel.setLayout(new com.intellij.uiDesigner.core.GridLayoutManager(3, 3, new Insets(10, 10, 10, 10), -1, -1));
        final JLabel label1 = new JLabel();
        Font label1Font = this.$$$getFont$$$(null, -1, 22, label1.getFont());
        if (label1Font != null) label1.setFont(label1Font);
        label1.setText("Welcome, Abdallah");
        mainPanel.add(label1, new com.intellij.uiDesigner.core.GridConstraints(0, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label2 = new JLabel();
        Font label2Font = this.$$$getFont$$$(null, -1, 22, label2.getFont());
        if (label2Font != null) label2.setFont(label2Font);
        label2.setText("Student CRUD System");
        mainPanel.add(label2, new com.intellij.uiDesigner.core.GridConstraints(0, 2, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_EAST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JScrollPane scrollPane1 = new JScrollPane();
        mainPanel.add(scrollPane1, new com.intellij.uiDesigner.core.GridConstraints(1, 0, 1, 3, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_BOTH, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_WANT_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_WANT_GROW, null, null, null, 0, false));
        studentTable = new JTable();
        scrollPane1.setViewportView(studentTable);
        addNewButton = new JButton();
        addNewButton.setBackground(new Color(-14787906));
        addNewButton.setForeground(new Color(-1));
        addNewButton.setText("Add New");
        mainPanel.add(addNewButton, new com.intellij.uiDesigner.core.GridConstraints(2, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        deleteButton = new JButton();
        deleteButton.setBackground(new Color(-1831123));
        deleteButton.setForeground(new Color(-1));
        deleteButton.setText("Delete");
        mainPanel.add(deleteButton, new com.intellij.uiDesigner.core.GridConstraints(2, 2, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        editButton = new JButton();
        editButton.setBackground(new Color(-14826439));
        editButton.setForeground(new Color(-1));
        editButton.setText("Edit");
        mainPanel.add(editButton, new com.intellij.uiDesigner.core.GridConstraints(2, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
    }

    /**
     * @noinspection ALL
     */
    private Font $$$getFont$$$(String fontName, int style, int size, Font currentFont) {
        if (currentFont == null) return null;
        String resultName;
        if (fontName == null) {
            resultName = currentFont.getName();
        } else {
            Font testFont = new Font(fontName, Font.PLAIN, 10);
            if (testFont.canDisplay('a') && testFont.canDisplay('1')) {
                resultName = fontName;
            } else {
                resultName = currentFont.getName();
            }
        }
        Font font = new Font(resultName, style >= 0 ? style : currentFont.getStyle(), size >= 0 ? size : currentFont.getSize());
        boolean isMac = System.getProperty("os.name", "").toLowerCase(Locale.ENGLISH).startsWith("mac");
        Font fontWithFallback = isMac ? new Font(font.getFamily(), font.getStyle(), font.getSize()) : new StyleContext().getFont(font.getFamily(), font.getStyle(), font.getSize());
        return fontWithFallback instanceof FontUIResource ? fontWithFallback : new FontUIResource(fontWithFallback);
    }

    /**
     * @noinspection ALL
     */
    public JComponent $$$getRootComponent$$$() {
        return mainPanel;
    }
}
