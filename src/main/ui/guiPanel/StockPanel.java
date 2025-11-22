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

    private void handleSale() {
        try {
            Shoe target = findTargetShoe();
            if (target == null) {
                return;
            }

            int removeQty = Integer.parseInt(removeQtyField.getText().trim());
            int newQty = target.getShoeQuantity() - removeQty;

            processNewQuantity(target, newQty);

        } catch (NumberFormatException e) {
            showError("Size and Quantity must be integers.");
        } catch (IllegalArgumentException e) {
            showError(e.getMessage());
        }
    }

    private Shoe findTargetShoe() {
        String name = nameField.getText().trim();
        String color = colorField.getText().trim();

        if (name.isEmpty() || color.isEmpty()) {
            throw new IllegalArgumentException("Name and Color cannot be empty.");
        }

        int size = Integer.parseInt(sizeField.getText().trim());
        List<Shoe> found = inventory.searchByName(name);

        if (found.isEmpty()) {
            showError("Shoe not found.");
            return null;
        }

        return findExactMatch(found, size, color);
    }

    private void processNewQuantity(Shoe target, int newQty) {
        if (newQty > 0) {
            target.setQuantity(newQty);
            showInfo("Sale applied. New quantity: " + newQty);
        } else if (newQty == 0) {
            askSoldOut(target);
        } else {
            showError("Quantity cannot go negative.");
        }
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showInfo(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Success", JOptionPane.INFORMATION_MESSAGE);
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

    private void handleForceSoldOut() {
        try {
            Shoe target = findTargetShoeForce();
            if (target == null) {
                return;
            }

            if (confirmForceSoldOut()) {
                removeShoe(target);
                showInfo("Shoe forcefully marked as Sold Out and removed.");
            }

        } catch (NumberFormatException e) {
            showError("Size must be an integer.");
        } catch (IllegalArgumentException e) {
            showError(e.getMessage());
        }
    }
    
    private Shoe findTargetShoeForce() {
        String name = nameField.getText().trim();
        String color = colorField.getText().trim();

        if (name.isEmpty() || color.isEmpty()) {
            throw new IllegalArgumentException("Name and Color cannot be empty.");
        }

        int size = Integer.parseInt(sizeField.getText().trim());
        List<Shoe> found = inventory.searchByName(name);

        if (found.isEmpty()) {
            showError("Shoe not found.");
            return null;
        }

        return findExactMatch(found, size, color);
    }

    private Shoe findExactMatch(List<Shoe> list, int size, String color) {
        for (Shoe s : list) {
            if (s.getShoeSize() == size && s.getShoeColor().equals(color)) {
                return s;
            }
        }
        showError("No shoe matches size and color.");
        return null;
    }

    private boolean confirmForceSoldOut() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Really mark as Sold Out and remove?",
                "Confirm",
                JOptionPane.YES_NO_OPTION
        );
        return confirm == JOptionPane.YES_OPTION;
    }

    private void removeShoe(Shoe target) {
        inventory.removeShoe(
                target.getShoeName(),
                target.getShoeSize(),
                target.getShoeColor(),
                target.getShoeLocation()
        );
    }
}
