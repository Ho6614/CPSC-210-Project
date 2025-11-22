package ui.guipanel;

import model.Inventory;
import model.Shoe;
import model.Category;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class CategoryPanel extends JPanel {

    private Inventory inventory;

    private DefaultListModel<String> categoryModel;
    private JList<String> categoryList;

    private DefaultListModel<String> shoeModel;
    private JList<String> shoeList;

    private JTextArea detailArea;

    public CategoryPanel(Inventory inventory) {
        this.inventory = inventory;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        initCategoryList();
        initShoeList();
        initDetailArea();
    }

    private void initCategoryList() {
        categoryModel = new DefaultListModel<>();
        categoryList = new JList<>(categoryModel);
        categoryList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        refreshCategoryList();

        categoryList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showShoesOfCategory();
            }
        });

        JScrollPane scroll = new JScrollPane(categoryList);
        scroll.setPreferredSize(new Dimension(200, 400));
        scroll.setBorder(BorderFactory.createTitledBorder("Categories"));

        add(scroll, BorderLayout.WEST);
    }

    private void refreshCategoryList() {
        categoryModel.clear();
        List<String> catNames = inventory.getAllCategoryNames();
        for (String name : catNames) {
            categoryModel.addElement(name);
        }
    }

    private void initShoeList() {
        shoeModel = new DefaultListModel<>();
        shoeList = new JList<>(shoeModel);
        shoeList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        shoeList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showDetail();
            }
        });

        JScrollPane scroll = new JScrollPane(shoeList);
        scroll.setBorder(BorderFactory.createTitledBorder("Shoes"));

        add(scroll, BorderLayout.CENTER);
    }

    private void showShoesOfCategory() {
        shoeModel.clear();
        detailArea.setText("");

        String selectedCategory = categoryList.getSelectedValue();
        if (selectedCategory == null) {
            return;
        }

        Category cat = inventory.findCategory(selectedCategory);
        if (cat == null) {
            return;
        }

        for (String shoeName : cat.getShoes()) {
            List<Shoe> shoes = inventory.searchByName(shoeName);
            for (Shoe s : shoes) {
                shoeModel.addElement(formatShort(s));
            }
        }
    }

    private void initDetailArea() {
        detailArea = new JTextArea();
        detailArea.setEditable(false);
        detailArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scroll = new JScrollPane(detailArea);
        scroll.setPreferredSize(new Dimension(300, 400));
        scroll.setBorder(BorderFactory.createTitledBorder("Details"));

        add(scroll, BorderLayout.EAST);
    }

    private String formatShort(Shoe s) {
        return s.getShoeName()
                + " | size " + s.getShoeSize()
                + " | " + s.getShoeColor();
    }

    private void showDetail() {
        String selected = shoeList.getSelectedValue();
        if (selected == null) {
            return;
        }

        Shoe target = findSelectedShoe(selected);
        if (target == null) {
            return;
        }

        updateDetailArea(target);
    }

    private Shoe findSelectedShoe(String selected) {
        String shoeName = selected.split("\\|")[0].trim();

        List<Shoe> candidates = inventory.searchByName(shoeName);
        if (candidates.isEmpty()) {
            return null;
        }

        for (Shoe s : candidates) {
            if (selected.contains("size " + s.getShoeSize())
                    && selected.contains(s.getShoeColor())) {
                return s;
            }
        }
        return null;
    }

    private void updateDetailArea(Shoe target) {
        String categoryName = findCategoryName(target);

        detailArea.setText(
                "Name      : " + target.getShoeName() + "\n"
                + "Size      : " + target.getShoeSize() + "\n"
                + "Color     : " + target.getShoeColor() + "\n"
                + "Quantity  : " + target.getShoeQuantity() + "\n"
                + "Location  : " + target.getShoeLocation() + "\n"
                + "Category  : " + categoryName + "\n"
                + "Sold Out  : " + (target.isSoldOut() ? "YES" : "NO")
        );
    }


    private String findCategoryName(Shoe shoe) {
        for (String catName : inventory.getAllCategoryNames()) {
            Category c = inventory.findCategory(catName);
            if (c != null && c.contains(shoe.getShoeName())) {
                return catName;
            }
        }
        return "-";
    }
}
