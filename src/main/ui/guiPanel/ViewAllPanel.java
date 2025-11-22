package ui.guipanel;

import model.Inventory;
import model.Shoe;
import model.Category;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class ViewAllPanel extends JPanel {

    private Inventory inventory;

    private DefaultListModel<String> aisleModel;
    private JList<String> aisleList;

    private DefaultListModel<String> shoeModel;
    private JList<String> shoeList;

    private JTextArea detailArea;
    private StockGraphPanel graphPanel;
    private Map<String, List<Shoe>> aisleMap;

    public ViewAllPanel(Inventory inventory) {
        this.inventory = inventory;
        this.aisleMap = new HashMap<>();

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        buildAisleMap();
        initAisleList();
        initShoeList();
        initDetailArea();
        initDetailAndGraphPanel();
    }

    private void buildAisleMap() {
        aisleMap.clear();

        List<Shoe> allShoes = inventory.getAllShoes();
        for (Shoe s : allShoes) {
            String aisle = s.getShoeLocation();

            aisleMap.putIfAbsent(aisle, new ArrayList<>());
            aisleMap.get(aisle).add(s);
        }
    }

    private void initAisleList() {
        aisleModel = new DefaultListModel<>();
        aisleList = new JList<>(aisleModel);
        aisleList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        for (String aisle : aisleMap.keySet()) {
            aisleModel.addElement(aisle);
        }

        aisleList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showShoesInAisle();
            }
        });

        JScrollPane scroll = new JScrollPane(aisleList);
        scroll.setPreferredSize(new Dimension(200, 400));
        scroll.setBorder(BorderFactory.createTitledBorder("Aisles"));

        add(scroll, BorderLayout.WEST);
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

    private void showShoesInAisle() {
        shoeModel.clear();
        detailArea.setText("");

        String selectedAisle = aisleList.getSelectedValue();
        if (selectedAisle == null) {
            return;
        }

        List<Shoe> shoes = aisleMap.get(selectedAisle);
        if (shoes == null) {
            return;
        }

        for (Shoe s : shoes) {
            shoeModel.addElement(formatShort(s));
        }
    }

    private void initDetailAndGraphPanel() {

        detailArea = new JTextArea();
        detailArea.setEditable(false);
        detailArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane detailScroll = new JScrollPane(detailArea);
        detailScroll.setBorder(BorderFactory.createTitledBorder("Details"));
        detailScroll.setPreferredSize(new Dimension(300, 200));

        graphPanel = new StockGraphPanel(inventory);
        graphPanel.setPreferredSize(new Dimension(300, 300));

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.add(detailScroll, BorderLayout.NORTH);
        rightPanel.add(graphPanel, BorderLayout.CENTER);

        add(rightPanel, BorderLayout.EAST);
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

    //@SuppressWarnings("methodlength")
    private void showDetail() {
        String selected = shoeList.getSelectedValue();
        if (selected == null) {
            return;
        }

        String shoeName = selected.split("\\|")[0].trim();

        List<Shoe> candidates = inventory.searchByName(shoeName);
        if (candidates.isEmpty()) {
            return;
        }

        Shoe target = null;
        for (Shoe s : candidates) {
            if (selected.contains("size " + s.getShoeSize()) 
                    && selected.contains(s.getShoeColor())) {
                target = s;
                break;
            }
        }

        if (target == null) {
            return;
        }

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
        graphPanel.repaint();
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
