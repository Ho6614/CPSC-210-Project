package ui.guipanel;

import model.Inventory;
import model.Shoe;
import model.Category;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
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
            drawNoDataMessage(g);
            return;
        }

        Map<String, Integer> totals = calculateTotals(categories);
        int maxQty = findMaxValue(totals);

        drawBars(g, categories, totals, maxQty);
    }

    private void drawNoDataMessage(Graphics g) {
        g.drawString("No data to display.", 20, 20);
    }

    private Map<String, Integer> calculateTotals(List<String> categories) {
        Map<String, Integer> totals = new HashMap<>();

        for (String cat : categories) {
            totals.put(cat, calculateCategoryTotal(cat));
        }
        return totals;
    }

    private int calculateCategoryTotal(String categoryName) {
        int sum = 0;
        Category c = inventory.findCategory(categoryName);

        if (c == null) {
            return 0;
        }

        for (String shoeName : c.getShoes()) {
            for (Shoe s : inventory.searchByName(shoeName)) {
                sum += s.getShoeQuantity();
            }
        }
        return sum;
    }

    private int findMaxValue(Map<String, Integer> totals) {
        int max = 0;
        for (int qty : totals.values()) {
            if (qty > max) {
                max = qty;
            }
        }
        return max;
    }

    private void drawBars(Graphics g,
                      List<String> categories,
                      Map<String, Integer> totals,
                      int maxQty) {

        int width = getWidth();
        int height = getHeight() - 50;
        int barWidth = Math.max(20, width / (categories.size() * 2));

        int x = 30;
        int baseY = height;

        for (String cat : categories) {
            int qty = totals.get(cat);
            int barHeight = maxQty == 0 ? 0 :
                    (int) ((double) qty / maxQty * (height - 40));

            drawSingleBar(g, cat, qty, x, baseY, barWidth, barHeight);

            x += barWidth * 2;
        }
    }
    
    private void drawSingleBar(Graphics g,
                           String category,
                           int qty,
                           int x, int baseY,
                           int barWidth, int barHeight) {

        g.setColor(Color.BLUE);
        g.fillRect(x, baseY - barHeight, barWidth, barHeight);

        g.setColor(Color.BLACK);
        g.drawRect(x, baseY - barHeight, barWidth, barHeight);

        g.drawString(category, x, baseY + 15);
        g.drawString(String.valueOf(qty), x, baseY - barHeight - 5);
    }
}
