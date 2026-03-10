import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;

public class PizzaGUIFrame extends JFrame {
    private JRadioButton thinBtn, regularBtn, deepBtn;
    private ButtonGroup crustGroup;
    private JComboBox<String> sizeBox;
    private JCheckBox[] toppingBoxes;
    private JTextArea receiptArea;
    private JButton orderBtn, clearBtn, quitBtn;

    private final double TAX_RATE = 0.07;
    private final double[] SIZE_PRICES = {8.00, 12.00, 16.00, 20.00};
    private final String[] SIZES = {"Small", "Medium", "Large", "Super"};
    private final String[] TOPPINGS = {"Pepperoni", "Mushrooms", "Onions", "Sausage", "Bacon", "Extra Cheese"};

    public PizzaGUIFrame() {
        setLayout(new BorderLayout());

        // Top Panel for Inputs
        JPanel inputPanel = new JPanel(new GridLayout(1, 3));

        // Crust Panel
        JPanel crustPanel = new JPanel(new GridLayout(3, 1));
        crustPanel.setBorder(new TitledBorder("Crust Type"));
        thinBtn = new JRadioButton("Thin");
        regularBtn = new JRadioButton("Regular");
        deepBtn = new JRadioButton("Deep-dish");
        crustGroup = new ButtonGroup();
        crustGroup.add(thinBtn);
        crustGroup.add(regularBtn);
        crustGroup.add(deepBtn);
        crustPanel.add(thinBtn);
        crustPanel.add(regularBtn);
        crustPanel.add(deepBtn);
        inputPanel.add(crustPanel);

        // Size Panel
        JPanel sizePanel = new JPanel();
        sizePanel.setBorder(new TitledBorder("Size"));
        sizeBox = new JComboBox<>(SIZES);
        sizePanel.add(sizeBox);
        inputPanel.add(sizePanel);

        // Toppings Panel
        JPanel toppingPanel = new JPanel(new GridLayout(3, 2));
        toppingPanel.setBorder(new TitledBorder("Toppings"));
        toppingBoxes = new JCheckBox[6];
        for (int i = 0; i < 6; i++) {
            toppingBoxes[i] = new JCheckBox(TOPPINGS[i]);
            toppingPanel.add(toppingBoxes[i]);
        }
        inputPanel.add(toppingPanel);

        add(inputPanel, BorderLayout.NORTH);

        // Receipt Panel
        JPanel receiptPanel = new JPanel(new BorderLayout());
        receiptPanel.setBorder(new TitledBorder("Order Receipt"));
        receiptArea = new JTextArea(15, 40);
        receiptArea.setEditable(false);
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(receiptArea);
        receiptPanel.add(scrollPane, BorderLayout.CENTER);
        add(receiptPanel, BorderLayout.CENTER);

        // Button Panel
        JPanel buttonPanel = new JPanel();
        orderBtn = new JButton("Order");
        clearBtn = new JButton("Clear");
        quitBtn = new JButton("Quit");
        buttonPanel.add(orderBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(quitBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        // Listeners
        orderBtn.addActionListener(this::generateReceipt);
        clearBtn.addActionListener(e -> clearForm());
        quitBtn.addActionListener(e -> quitApp());
    }

    private void generateReceipt(ActionEvent e) {
        if (crustGroup.getSelection() == null) {
            JOptionPane.showMessageDialog(this, "Please select a crust type.");
            return;
        }

        int toppingCount = 0;
        for (JCheckBox cb : toppingBoxes) {
            if (cb.isSelected()) toppingCount++;
        }

        if (toppingCount == 0) {
            JOptionPane.showMessageDialog(this, "Please select at least one topping.");
            return;
        }

        String crust = thinBtn.isSelected() ? "Thin" : regularBtn.isSelected() ? "Regular" : "Deep-dish";
        int sizeIndex = sizeBox.getSelectedIndex();
        String size = SIZES[sizeIndex];
        double sizePrice = SIZE_PRICES[sizeIndex];
        double toppingsPrice = toppingCount * 1.00;

        double subTotal = sizePrice + toppingsPrice;
        double tax = subTotal * TAX_RATE;
        double total = subTotal + tax;

        StringBuilder receipt = new StringBuilder();
        receipt.append("=========================================\n");
        receipt.append(String.format("%-30s $%.2f\n", crust + " & " + size, sizePrice));

        for (JCheckBox cb : toppingBoxes) {
            if (cb.isSelected()) {
                receipt.append(String.format("%-30s $1.00\n", cb.getText()));
            }
        }

        receipt.append(String.format("\n%-30s $%.2f\n", "Sub-total:", subTotal));
        receipt.append(String.format("%-30s $%.2f\n", "Tax:", tax));
        receipt.append("---------------------------------------------------------------------\n");
        receipt.append(String.format("%-30s $%.2f\n", "Total:", total));
        receipt.append("=========================================\n");

        receiptArea.setText(receipt.toString());
    }

    private void clearForm() {
        crustGroup.clearSelection();
        sizeBox.setSelectedIndex(0);
        for (JCheckBox cb : toppingBoxes) cb.setSelected(false);
        receiptArea.setText("");
    }

    private void quitApp() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to quit?", "Confirm Exit", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}