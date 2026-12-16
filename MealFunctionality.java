import java.awt.FlowLayout;
import javax.swing.*;

public class MealFunctionality extends JFrame {
    JCheckBox chk1 = new JCheckBox("Meal 1 (30)"), chk2 = new JCheckBox("Meal 2 (40)"), chk3 = new JCheckBox("Meal 3 (50)");
    JTextField qty1 = new JTextField("0", 4), qty2 = new JTextField("0", 4), qty3 = new JTextField("0", 4);
    JTextField tot1 = new JTextField("0", 6), tot2 = new JTextField("0", 6), tot3 = new JTextField("0", 6);
    JRadioButton reg1 = new JRadioButton("regular", true), up1 = new JRadioButton("upsize (+10)");
    JRadioButton reg2 = new JRadioButton("regular", true), up2 = new JRadioButton("upsize (+10)");
    JRadioButton reg3 = new JRadioButton("regular", true), up3 = new JRadioButton("upsize (+10)");
    JTextField amountDue = new JTextField("0", 8);
    JButton btnCompute = new JButton("COMPUTE"), btnClear = new JButton("CLEAR");

    public MealFunctionality() {
        setTitle("Meal Functionality");
        setSize(520, 320);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        ButtonGroup g1 = new ButtonGroup(); g1.add(reg1); g1.add(up1);
        ButtonGroup g2 = new ButtonGroup(); g2.add(reg2); g2.add(up2);
        ButtonGroup g3 = new ButtonGroup(); g3.add(reg3); g3.add(up3);

        // 1. Initial state
        qty1.setEnabled(false); qty2.setEnabled(false); qty3.setEnabled(false);
        tot1.setEditable(false); tot2.setEditable(false); tot3.setEditable(false);
        amountDue.setEditable(false);

        // Add components so they actually show up on screen
        add(chk1); add(new JLabel("Qty:")); add(qty1); add(reg1); add(up1); add(new JLabel("Total:")); add(tot1);
        add(chk2); add(new JLabel("Qty:")); add(qty2); add(reg2); add(up2); add(new JLabel("Total:")); add(tot2);
        add(chk3); add(new JLabel("Qty:")); add(qty3); add(reg3); add(up3); add(new JLabel("Total:")); add(tot3);
        add(btnClear); add(btnCompute); add(new JLabel("AMOUNT DUE:")); add(amountDue);

        // 2. Checkbox behavior
        chk1.addActionListener(e -> toggleQty(chk1, qty1, tot1));
        chk2.addActionListener(e -> toggleQty(chk2, qty2, tot2));
        chk3.addActionListener(e -> toggleQty(chk3, qty3, tot3));

        // 3. Compute button
        btnCompute.addActionListener(e -> compute());

        // 4. Clear button
        btnClear.addActionListener(e -> clear());
    }

    void toggleQty(JCheckBox chk, JTextField qty, JTextField tot) {
        if (chk.isSelected()) {
            qty.setEnabled(true);
        } else {
            qty.setEnabled(false);
            qty.setText("0");
            tot.setText("0");
        }
    }

    int computeRow(JCheckBox chk, JTextField qtyField, JRadioButton upBtn, JTextField totField, int price) {
        if (!chk.isSelected()) {
            totField.setText("0");
            return 0;
        }
        int q = Integer.parseInt(qtyField.getText().trim());
        int total = price * q;
        if (upBtn.isSelected()) {
            total += 10;
        }
        totField.setText(String.valueOf(total));
        return total;
    }

    void compute() {
        if (!chk1.isSelected() && !chk2.isSelected() && !chk3.isSelected()) {
            JOptionPane.showMessageDialog(this, "No input has been made.");
            amountDue.setText("0");
            return;
        }
        int t1 = computeRow(chk1, qty1, up1, tot1, 30);
        int t2 = computeRow(chk2, qty2, up2, tot2, 40);
        int t3 = computeRow(chk3, qty3, up3, tot3, 50);
        amountDue.setText(String.valueOf(t1 + t2 + t3));
    }

    void clear() {
        chk1.setSelected(false); qty1.setText("0"); qty1.setEnabled(false); tot1.setText("0"); reg1.setSelected(true);
        chk2.setSelected(false); qty2.setText("0"); qty2.setEnabled(false); tot2.setText("0"); reg2.setSelected(true);
        chk3.setSelected(false); qty3.setText("0"); qty3.setEnabled(false); tot3.setText("0"); reg3.setSelected(true);
        amountDue.setText("0");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MealFunctionality().setVisible(true));
    }
}