package ui.guipanel;

import model.Inventory;

import javax.swing.*;
import java.awt.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class AddShoePanel extends JPanel {

    private Inventory inventory;
    private JTextField nameField;
    private JTextField sizeField;
    private JTextField colorField;
    private JTextField quantityField;
    private JTextField locationField;
    private JTextField categoryField;

    public AddShoePanel(Inventory inventory) {
        this.inventory = inventory;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(createFormPanel(), BorderLayout.NORTH);
        add(createButtonPanel(), BorderLayout.CENTER);
    }

    private JPanel createFormPanel() {
        JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));

        nameField = new JTextField();
        sizeField = new JTextField();
        colorField = new JTextField();
        quantityField = new JTextField();
        locationField = new JTextField();
        categoryField = new JTextField();

        form.setBorder(BorderFactory.createTitledBorder("Enter Shoe Information"));

        form.add(new JLabel("Name:"));
        form.add(nameField);

        form.add(new JLabel("Size (int):"));
        form.add(sizeField);

        form.add(new JLabel("Color:"));
        form.add(colorField);

        form.add(new JLabel("Quantity (int):"));
        form.add(quantityField);

        form.add(new JLabel("Location:"));
        form.add(locationField);

        form.add(new JLabel("Category (Y):"));
        form.add(categoryField);

        return form;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        JButton addButton = new JButton("Add Shoe");
        addButton.addActionListener(e -> handleAdd());

        panel.add(addButton);
        return panel;
    }

    private void handleAdd() {
        try {
            validateTextFields();
            int size = parseInt(sizeField, "Size");
            int quantity = parseInt(quantityField, "Quantity");

            inventory.addShoe(
                    nameField.getText().trim(),
                    size,
                    colorField.getText().trim(),
                    quantity,
                    locationField.getText().trim(),
                    categoryField.getText().trim()
            );

            showSuccess();
            clearFields();

        } catch (NumberFormatException ex) {
            showError("Size and Quantity must be integers.");
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void validateTextFields() {
        if (nameField.getText().trim().isEmpty()
                || colorField.getText().trim().isEmpty()
                || locationField.getText().trim().isEmpty()
                || categoryField.getText().trim().isEmpty()) {
            throw new IllegalArgumentException("All fields must be non-empty.");
        }
    }

    private int parseInt(JTextField field, String label) {
        return Integer.parseInt(field.getText().trim());
    }

    private void showSuccess() {
        JOptionPane.showMessageDialog(this,
                "Shoe added or updated successfully.",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg,
                "Input Error", JOptionPane.ERROR_MESSAGE);
    }


    private void clearFields() {
        nameField.setText("");
        sizeField.setText("");
        colorField.setText("");
        quantityField.setText("");
        locationField.setText("");
        categoryField.setText("");
    }
}
