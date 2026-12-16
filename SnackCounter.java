import java.awt.*;
import javax.swing.*;

public class SnackCounter extends JFrame {
    JCheckBox chk1 = new JCheckBox("Burger (35)"),
              chk2 = new JCheckBox("Fries (20)"); // fixed: semicolon instead of comma

    JTextField qty1 = new JTextField("0", 4),
               qty2 = new JTextField("0", 4),
               tot1 = new JTextField("0", 6),
               tot2 = new JTextField("0", 6);

    JRadioButton reg1 = new JRadioButton("regular", true),
                 up1 = new JRadioButton("add cheese (+10)"),
                 reg2 = new JRadioButton("regular", true),
                 up2 = new JRadioButton("add cheese (+10)");

    JTextField amountDue = new JTextField("0", 8);
    JButton btnCompute = new JButton("COMPUTE"),
            btnClear = new JButton("CLEAR");

    public SnackCounter() {
        setTitle("Snack Counter Ordering System");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        ButtonGroup g1 = new ButtonGroup(); g1.add(reg1); g1.add(up1);
        ButtonGroup g2 = new ButtonGroup(); g2.add(reg2); g2.add(up2);

        add(chk1); add(new JLabel("Qty:")); add(qty1);
        add(reg1); add(up1); add(new JLabel("Total:")); add(tot1);
        add(chk2); add(new JLabel("Qty:")); add(qty2);
        add(reg2); add(up2); add(new JLabel("Total:")); add(tot2);
        add(btnClear); add(btnCompute); add(new JLabel("AMOUNT DUE:"));
        add(amountDue);

        qty1.setEnabled(false); qty2.setEnabled(false);
        tot1.setEditable(false); tot2.setEditable(false);
        amountDue.setEditable(false);

        chk1.addActionListener(e -> toggleQty(chk1, qty1, tot1));
        chk2.addActionListener(e -> toggleQty(chk2, qty2, tot2));

        btnCompute.addActionListener(e -> compute());
        btnClear.addActionListener(e -> clear());
    } // <-- closed constructor here

    void toggleQty(JCheckBox chk, JTextField qty, JTextField tot) {
        if (chk.isSelected()) {
            qty.setEnabled(true);
        } else {
            qty.setEnabled(false);
            qty.setText("0");
            tot.setText("0");
        }
    }

    void compute() {
        if (!chk1.isSelected() && !chk2.isSelected()) {
            JOptionPane.showMessageDialog(this, "No item selected.");
            amountDue.setText("0");
            return;
        }

        int total = 0;
        total += computeRow(chk1, qty1, up1, tot1, 35);
        total += computeRow(chk2, qty2, up2, tot2, 20);
        amountDue.setText(String.valueOf(total));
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

    void clear() {
        chk1.setSelected(false); chk2.setSelected(false);
        qty1.setText("0"); qty2.setText("0");
        qty1.setEnabled(false); qty2.setEnabled(false);
        tot1.setText("0"); tot2.setText("0");
        reg1.setSelected(true); reg2.setSelected(true);
        amountDue.setText("0");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SnackCounter().setVisible(true));
    }
}