import java.awt.*; 
import javax.swing.*; 

public class PrintingShop extends JFrame { 

  JCheckBox chk1 = new JCheckBox ("Short Bond (2)"), 
            chk2 = new JCheckBox ("Long Bond (3)"),
            chk3 = new JCheckBox ("Photo Paper (25)"); 

  JTextField pages1 = new JTextField ("0", 4),
             pages2 = new JTextField ("0", 4),
             pages3 = new JTextField ("0", 4), 
             tot1 = new JTextField ("0", 8), 
             tot2 = new JTextField ("0", 8),
             tot3 = new JTextField ("0", 8); 
 
  JRadioButton bnw1 = new JRadioButton ("Black & White" , true),
             colored1 = new JRadioButton ("colored +5"),
             bnw2 = new JRadioButton ("Black & White" , true),
             colored2 = new JRadioButton ("colored +5"),
             bnw3 = new JRadioButton ("Black & White" , true), 
             colored3 = new JRadioButton ("colored +5");

    JTextField TotBill = new JTextField ("Total Bill: "); 
    JButton btnCompute = new JButton ("COMPUTE");
    JButton btnClear = new JButton ("CLEAR");  

public PrintingShop () { 
    setTitle("Printing Shop"); 
    setSize(500, 300); 
    setDefaultCloseOperation(EXIT_ON_CLOSE); 
    setLayout(new FlowLayout()); 

    ButtonGroup gr1 = new ButtonGroup(); gr1.add(bnw1); gr1.add(colored1); 
    ButtonGroup gr2 = new ButtonGroup(); gr2.add(bnw2); gr2.add(colored2);
    ButtonGroup gr3 = new ButtonGroup(); gr3.add(bnw3); gr3.add(colored3);

    add(chk1); add (new JLabel("Pages:")); add(pages1); add(bnw1); add(colored1); add (new JLabel("Total:")); add(tot1);
    add(chk2); add (new JLabel("Pages:")); add(pages2); add(bnw2); add(colored2); add (new JLabel("Total:")); add(tot2);
    add(chk3); add (new JLabel("Pages:")); add(pages3); add(bnw3); add(colored3); add (new JLabel("Total:")); add(tot3); 
    add(btnClear); add(btnCompute); add(new JLabel("TOTAL BILL:")); add(TotBill); 
    
    pages1.setEnabled(false); pages2.setEnabled(false); pages3.setEnabled(false);
    tot1.setEditable(false); tot2.setEditable(false); tot3.setEditable(false);
    TotBill.setEditable(false);

    chk1.addActionListener (e -> togglePages(chk1, pages1, tot1)); 
    chk2.addActionListener (e -> togglePages(chk2, pages2, tot2));
    chk3.addActionListener (e -> togglePages(chk3, pages3, tot3));

    btnCompute.addActionListener(e -> compute());
    btnClear.addActionListener(e -> clear());   
} 

    void togglePages (JCheckBox chk, JTextField pages, JTextField tot) { 
    if (chk.isSelected ()) { 
        pages.setEnabled(true);
    } 
    else { 
        pages.setEnabled(false);
        pages.setText("0");
        tot.setText("0"); 
    }

}
    
   void computeRow (JCheckBox chk, JTextField pagesField, JRadioButton coloredBtn, JTextField totField, int price) { 
    if (!chk.isSelected ()) { 
        totField.setText("0"); 
    } 
    else { 
        int pages = Integer.parseInt(pagesField.getText()); 
        int total = pages * price; 
        if (coloredBtn.isSelected()) { 
            total += 5; 
        } 
        totField.setText(String.valueOf(total)); 
    }
}
        void compute () { 
            if (chk1.isSelected()) { 
                computeRow(chk1, pages1, colored1, tot1, 2); 
            }
            if (chk2.isSelected()) { 
                computeRow(chk2, pages2, colored2, tot2, 3); 
            }
            if (chk3.isSelected()) { 
                computeRow(chk3, pages3, colored3, tot3, 25); 
            }
            int totalBill = Integer.parseInt(tot1.getText()) + Integer.parseInt(tot2.getText()) + Integer.parseInt(tot3.getText());
            TotBill.setText(String.valueOf(totalBill));
        }
        void clear () { 
            chk1.setSelected(false); pages1.setText("0"); pages1.setEnabled(false); tot1.setText("0"); bnw1.setSelected(true);
            chk2.setSelected(false); pages2.setText("0"); pages2.setEnabled(false); tot2.setText("0"); bnw2.setSelected(true);
            chk3.setSelected(false); pages3.setText("0"); pages3.setEnabled(false); tot3.setText("0"); bnw3.setSelected(true);
            TotBill.setText("0");
        }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PrintingShop().setVisible(true));
    }
}
