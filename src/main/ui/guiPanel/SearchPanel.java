package ui.guipanel;

import model.Inventory;
import model.Shoe;
import model.Category;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class SearchPanel extends JPanel {

    private Inventory inventory;

    private JTextField nameField;
    private DefaultListModel<String> resultModel;
    private JList<String> resultList;
    private JTextArea detailArea;

    public SearchPanel(Inventory inventory) {
        this.inventory = inventory;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        initTopInputArea();
        initResultListArea();
        initDetailArea();
    }

    private void initTopInputArea() {
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JLabel label = new JLabel("Search by Name: ");
        nameField = new JTextField(15);

        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(e -> performSearch());

        topPanel.add(label);
        topPanel.add(nameField);
        topPanel.add(searchButton);

        add(topPanel, BorderLayout.NORTH);
    }

    private void initResultListArea() {
        resultModel = new DefaultListModel<>();
        resultList = new JList<>(resultModel);
        resultList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        resultList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showDetail();
            }
        });

        JScrollPane scroll = new JScrollPane(resultList);
        scroll.setBorder(BorderFactory.createTitledBorder("Search Results"));
        scroll.setPreferredSize(new Dimension(280, 300));

        add(scroll, BorderLayout.WEST);
    }

    private void initDetailArea() {
        detailArea = new JTextArea();
        detailArea.setEditable(false);
        detailArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scroll = new JScrollPane(detailArea);
        scroll.setBorder(BorderFactory.createTitledBorder("Details"));

        add(scroll, BorderLayout.CENTER);
    }

    private void performSearch() {
        String name = nameField.getText().trim();

        resultModel.clear();
        detailArea.setText("");

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name cannot be empty.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        List<Shoe> result = inventory.searchByName(name);

        if (result.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No shoes found.",
                    "Search Result", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        for (Shoe s : result) {
            resultModel.addElement(formatShort(s));
        }
    }

    private void showDetail() {
        String selected = resultList.getSelectedValue();
        if (selected == null) {
            return;
        }

        String shoeName = selected.split("\\|")[0].trim();

        List<Shoe> result = inventory.searchByName(shoeName);
        if (result.isEmpty()) {
            return;
        }

        Shoe s = result.get(0);

        String categoryName = findCategoryName(s);

        detailArea.setText(
                "Name      : " + s.getShoeName() + "\n" 
                + "Size      : " + s.getShoeSize() + "\n"
                + "Color     : " + s.getShoeColor() + "\n"
                + "Quantity  : " + s.getShoeQuantity() + "\n"
                + "Location  : " + s.getShoeLocation() + "\n"
                + "Category  : " + (categoryName == null ? "-" : categoryName) + "\n"
                + "Sold Out  : " + (s.isSoldOut() ? "YES" : "NO")
        );
    }

    private String formatShort(Shoe s) {
        return s.getShoeName() + " | size " + s.getShoeSize() 
               + " | " + s.getShoeColor();
    }

    private String findCategoryName(Shoe shoe) {
        for (String name : inventory.getAllCategoryNames()) {
            Category c = inventory.findCategory(name);
            if (c != null && c.contains(shoe.getShoeName())) {
                return name;
            }
        }
        return null;
    }
}
