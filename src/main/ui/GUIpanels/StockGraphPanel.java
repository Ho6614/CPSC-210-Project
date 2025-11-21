package ui.GUIpanels;

import model.Inventory;
import model.Shoe;
import model.Category;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;


public class StockGraphPanel extends JPanel {

    private Inventory inventory;

    // EFFECTS: creates a panel that visually shows total stock by category
    public StockGraphPanel(Inventory inventory) {
        this.inventory = inventory;
        setBorder(BorderFactory.createTitledBorder("Total Stock by Category"));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        List<String> categories = inventory.getAllCategoryNames();
        if (categories.isEmpty()) {
            g.drawString("No data to display.", 20, 20);
            return;
        }

        // Category → total quantity 계산
        Map<String, Integer> totals = new HashMap<>();
        int maxQty = 0;

        for (String cat : categories) {
            int sum = 0;
            Category c = inventory.findCategory(cat);

            if (c != null) {
                for (String shoeName : c.getShoes()) {
                    List<Shoe> shoes = inventory.searchByName(shoeName);
                    for (Shoe s : shoes) {
                        sum += s.getShoeQuantity();
                    }
                }
            }

            totals.put(cat, sum);
            maxQty = Math.max(maxQty, sum);
        }

        // 그래프 그리기
        int width = getWidth();
        int height = getHeight() - 50;

        int barWidth = Math.max(20, width / (categories.size() * 2));
        int x = 30;
        int baseY = height;

        for (String cat : categories) {
            int qty = totals.get(cat);
            int barHeight = (int) ((double) qty / maxQty * (height - 40));

            // Bar
            g.setColor(Color.BLUE);
            g.fillRect(x, baseY - barHeight, barWidth, barHeight);

            // Border
            g.setColor(Color.BLACK);
            g.drawRect(x, baseY - barHeight, barWidth, barHeight);

            // Category label
            g.drawString(cat, x, baseY + 15);

            // Quantity label
            g.drawString(String.valueOf(qty), x, baseY - barHeight - 5);

            x += barWidth * 2;
        }
    }
}
