import javax.swing.*;
import java.awt.event.*;

public class ValueMeal extends JFrame {
    private final int[] prices = {30, 40, 50};
    private final String[] names = {"Value meal 1 ₱30", "Value meal 2 ₱40", "Value meal 3 ₱50"};
    private final JCheckBox[] checks = new JCheckBox[3];
    private final JTextField[] qtys = new JTextField[3];
    private final JTextField[] totals = new JTextField[3];
    private final JRadioButton[] upsizes = new JRadioButton[3];
    private final JTextField amountDueField = new JTextField("0");

    public ValueMeal() {
        setTitle("Value Meal Order");
        setSize(460, 340);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null); // No layout manager needed

        int y = 20;
        for (int i = 0; i < 3; i++) {
            final int idx = i;
            checks[i] = new JCheckBox(names[i]);
            checks[i].setBounds(20, y, 150, 25);

            add(new JLabel("Qty")).setBounds(180, y, 30, 25);
            qtys[i] = new JTextField("0");
            qtys[i].setBounds(210, y, 50, 25);
            qtys[i].setEnabled(false); // Disabled on startup

            add(new JLabel("Total")).setBounds(330, y - 18, 40, 20);
            totals[i] = new JTextField("0");
            totals[i].setBounds(330, y, 80, 25);
            totals[i].setEditable(false);

            JRadioButton reg = new JRadioButton("regular", true); // Default selected
            reg.setBounds(110, y + 28, 80, 22);
            upsizes[i] = new JRadioButton("upsize (+10)");
            upsizes[i].setBounds(195, y + 28, 110, 22);

            ButtonGroup bg = new ButtonGroup();
            bg.add(reg);
            bg.add(upsizes[i]);

            // Requirement 2: enable/disable & clear/zero qty when toggled
            checks[i].addActionListener(e -> {
                boolean selected = checks[idx].isSelected();
                qtys[idx].setEnabled(selected);
                if (!selected) {
                    qtys[idx].setText("0");
                    totals[idx].setText("0");
                }
            });

            add(checks[i]); add(qtys[i]); add(totals[i]); add(reg); add(upsizes[i]);
            y += 65;
        }

        JButton btnClear = new JButton("CLEAR");
        btnClear.setBounds(20, 235, 90, 30);
        btnClear.addActionListener(e -> clearAll());

        JButton btnCompute = new JButton("COMPUTE");
        btnCompute.setBounds(125, 235, 105, 30);
        btnCompute.addActionListener(e -> computeAll());

        add(new JLabel("AMOUNT DUE")).setBounds(290, 215, 100, 20);
        amountDueField.setBounds(290, 235, 120, 30);
        amountDueField.setEditable(false);

        add(btnClear); add(btnCompute); add(amountDueField);
    }

    private void computeAll() {
        boolean anyChecked = false;
        int amountDue = 0;

        for (int i = 0; i < 3; i++) {
            if (!checks[i].isSelected()) {
                totals[i].setText("0");
                continue;
            }
            anyChecked = true;
            int qty = parseQty(qtys[i].getText());
            int lineTotal = prices[i] * qty + (upsizes[i].isSelected() ? 10 : 0);
            totals[i].setText(String.valueOf(lineTotal));
            amountDue += lineTotal;
        }

        if (!anyChecked) {
            JOptionPane.showMessageDialog(this, "No input has been made.");
            amountDueField.setText("0");
            return;
        }
        amountDueField.setText(String.valueOf(amountDue));
    }

    private void clearAll() {
        for (int i = 0; i < 3; i++) {
            checks[i].setSelected(false);
            qtys[i].setText("0");
            qtys[i].setEnabled(false);
            totals[i].setText("0");
        }
        amountDueField.setText("0");
    }

    private int parseQty(String text) {
        try {
            return Math.max(0, Integer.parseInt(text.trim()));
        } catch (NumberFormatException ex) {
            return 0;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ValueMeal().setVisible(true));
    }
}