package ui.guipanel;

import model.Inventory;
import model.Shoe;
import model.Category;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class StockPanel extends JPanel {

    private Inventory inventory;

    private JTextField nameField;
    private JTextField sizeField;
    private JTextField colorField;
    private JTextField removeQtyField;

    public StockPanel(Inventory inventory) {
        this.inventory = inventory;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(createFormPanel(), BorderLayout.NORTH);
        add(createButtonPanel(), BorderLayout.CENTER);
    }

    private JPanel createFormPanel() {
        JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));
        form.setBorder(BorderFactory.createTitledBorder("Stock Management"));

        nameField = new JTextField();
        sizeField = new JTextField();
        colorField = new JTextField();
        removeQtyField = new JTextField();

        form.add(new JLabel("Name:"));
        form.add(nameField);

        form.add(new JLabel("Size (int):"));
        form.add(sizeField);

        form.add(new JLabel("Color:"));
        form.add(colorField);

        form.add(new JLabel("Quantity to Remove (Sale):"));
        form.add(removeQtyField);

        return form;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));

        JButton saleBtn = new JButton("Apply Sale");
        saleBtn.addActionListener(e -> handleSale());

        JButton forceSoldOutBtn = new JButton("Force Sold Out");
        forceSoldOutBtn.addActionListener(e -> handleForceSoldOut());

        panel.add(saleBtn);
        panel.add(forceSoldOutBtn);

        return panel;
    }

    //@SuppressWarnings("methodlength")
    private void handleSale() {
        try {
            String name = nameField.getText().trim();
            String color = colorField.getText().trim();

            if (name.isEmpty() || color.isEmpty()) {
                throw new IllegalArgumentException("Name and Color cannot be empty.");
            }

            int size = Integer.parseInt(sizeField.getText().trim());
            int removeQty = Integer.parseInt(removeQtyField.getText().trim());

            List<Shoe> found = inventory.searchByName(name);

            if (found.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Shoe not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Shoe target = null;
            for (Shoe s : found) {
                if (s.getShoeSize() == size && s.getShoeColor().equals(color)) {
                    target = s;
                    break;
                }
            }

            if (target == null) {
                JOptionPane.showMessageDialog(this,
                        "No shoe matches size and color.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int newQty = target.getShoeQuantity() - removeQty;

            if (newQty > 0) {
                target.setQuantity(newQty);
                JOptionPane.showMessageDialog(this,
                        "Sale applied. New quantity: " + newQty,
                        "Success", JOptionPane.INFORMATION_MESSAGE);
            } else if (newQty == 0) {
                askSoldOut(target);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Quantity cannot go negative.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Size and Quantity must be integers.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage(),
                    "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void askSoldOut(Shoe shoe) {

        int result = JOptionPane.showConfirmDialog(
                this,
                "Quantity is now 0.\nMark as Sold Out and remove from inventory?",
                "Sold Out?",
                JOptionPane.YES_NO_OPTION
        );

        if (result == JOptionPane.YES_OPTION) {
            inventory.removeShoe(shoe.getShoeName(),
                    shoe.getShoeSize(),
                    shoe.getShoeColor(),
                    shoe.getShoeLocation());

            JOptionPane.showMessageDialog(this,
                    "Shoe marked as Sold Out and removed.",
                    "Sold Out", JOptionPane.INFORMATION_MESSAGE);

        } else {
            shoe.setQuantity(0);
            shoe.setSoldOut(true);

            JOptionPane.showMessageDialog(this,
                    "Shoe quantity set to 0 (not removed).",
                    "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    //@SuppressWarnings("methodlength")
    private void handleForceSoldOut() {
        try {
            String name = nameField.getText().trim();
            String color = colorField.getText().trim();

            if (name.isEmpty() || color.isEmpty()) {
                throw new IllegalArgumentException("Name and Color cannot be empty.");
            }

            int size = Integer.parseInt(sizeField.getText().trim());

            List<Shoe> found = inventory.searchByName(name);

            if (found.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Shoe not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Shoe target = null;
            for (Shoe s : found) {
                if (s.getShoeSize() == size && s.getShoeColor().equals(color)) {
                    target = s;
                    break;
                }
            }

            if (target == null) {
                JOptionPane.showMessageDialog(this,
                        "No shoe matches size and color.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Really mark as Sold Out and remove?",
                    "Confirm",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                inventory.removeShoe(target.getShoeName(),
                        target.getShoeSize(),
                        target.getShoeColor(),
                        target.getShoeLocation());

                JOptionPane.showMessageDialog(this,
                        "Shoe forcefully marked as Sold Out and removed.",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Size must be an integer.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage(),
                    "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
