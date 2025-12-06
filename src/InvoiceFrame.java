import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class InvoiceFrame {
    private final Invoice invoice = new Invoice();

    private JFrame invoiceFrame;
    private JTextField productNameTF;
    private JTextField unitPriceTF;
    private JTextField quantityTF;
    private JTextArea displayTA;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InvoiceFrame().showUI());
    }

    public void showUI(){
        invoiceFrame = new JFrame("Invoice");
        invoiceFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(8, 8));
        main.setBorder(new EmptyBorder(10, 10, 10, 10));
        main.add(buildInputPnl(), BorderLayout.NORTH);
        main.add(buildDisplayTA(), BorderLayout.CENTER);
        main.add(buildControlPnl(), BorderLayout.SOUTH);

        invoiceFrame.setContentPane(main);
        invoiceFrame.setSize(500, 500);
        invoiceFrame.setLocationRelativeTo(null);
        invoiceFrame.setVisible(true);
    }

    private JPanel buildInputPnl(){
        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4,4,4,4);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel nameLbl = new JLabel("Product name:");
        JLabel priceLbl = new JLabel("Unit price:");
        JLabel quantityLbl = new JLabel("Quantity:");

        productNameTF = new JTextField(20);
        unitPriceTF = new JTextField(10);
        quantityTF = new JTextField(5);
        quantityTF.setText("1");
        JButton addBtn = new JButton("Add Line Item:");
        addBtn.addActionListener(this::onAddLineItem);

        gbc.gridx = 0;
        gbc.gridy = 0;
        p.add(nameLbl, gbc);
        gbc.gridx = 1;
        p.add(productNameTF, gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        p.add(priceLbl, gbc);
        gbc.gridx = 1;
        p.add(unitPriceTF, gbc);
        gbc.gridx = 0;
        gbc.gridy = 2;
        p.add(quantityLbl, gbc);
        gbc.gridx = 1;
        p.add(quantityTF, gbc);
        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.gridheight = 3;
        gbc.fill = GridBagConstraints.VERTICAL;
        p.add(addBtn, gbc);

        return p;
    }

    private JScrollPane buildDisplayTA(){
        displayTA = new JTextArea();
        displayTA.setEditable(false);
        displayTA.setMargin(new Insets(8,8,8,8));
        refreshDisplay();
        return new JScrollPane(displayTA);
    }

    private JPanel buildControlPnl(){
        JPanel p = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton clearBtn = new JButton("Clear");
        clearBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                invoice.clear();
                refreshDisplay();
            }
        });
        JButton printBtn = new JButton("Print Invoice");
        printBtn.addActionListener(e -> System.out.println(invoice.toString()));
        p.add(printBtn);
        p.add(clearBtn);
        return p;
    }

    private void onAddLineItem(ActionEvent e){
        String name = productNameTF.getText().trim();
        String priceTxt = unitPriceTF.getText().trim();
        String quantityTxt = quantityTF.getText().trim();

        BigDecimal price = new BigDecimal(priceTxt).setScale(2, BigDecimal.ROUND_HALF_UP);
        int quantity = Integer.parseInt(quantityTxt);

        Product p = new Product(name, price);
        LineItem li = new LineItem(p, quantity);
        invoice.addLineItem(li);

        productNameTF.setText("");
        unitPriceTF.setText("");
        quantityTF.setText("");
        refreshDisplay();
    }

    private void refreshDisplay(){
        StringBuilder sb = new StringBuilder();
        sb.append("Invoice\n");
        sb.append("--------------------------------------------------------------------------\n");
        sb.append(String.format("%-20s %-12s %-12s %-12s\n", "Product", "Unit Price", "Quantity", "Line Total"));
        sb.append("--------------------------------------------------------------------------\n");
        for (LineItem li : invoice.getLineItems()) {
            sb.append(String.format("%-20s %-12s %-12d %-12s\n", li.getProduct().getName(), "$" + li.getProduct().getUnitPrice().toPlainString(), li.getQuantity(), "$" + li.getTotal().toPlainString()));
        }
        sb.append("--------------------------------------------------------------------------\n");
        sb.append(String.format("%-20s %-12s %-12s %-12s\n", "", "", "Total: $", invoice.getTotal().toPlainString()));
        displayTA.setText(sb.toString());
    }
}
