package ui;

import model.Inventory;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import ui.GUIpanels.SearchPanel;
import persistence.JsonReader;
import persistence.JsonWriter;
import ui.GUIpanels.SearchPanel;
import ui.GUIpanels.AddShoePanel;
import ui.GUIpanels.StockPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;

@ExcludeFromJacocoGeneratedReport
public class ShoeGUI extends JFrame {

    private static final String JSON_STORE = "./data/inventory.json";

    private Inventory inventory;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    private JPanel mainContentPanel;

    // EFFECTS: initializes GUI window, inventory, JSON tools, layout, load option popup
    public ShoeGUI() {
        super("Shoe Inventory Manager (GUI)");
        inventory = new Inventory();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        initWindowListener();
        initLayout();
        askLoadOnStart();
        setVisible(true);
    }
 
    // EFFECTS: adds a closing listener that asks user to save before exit
    private void initWindowListener() {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                handleExit();
            }
        });
    }

    // EFFECTS: sets up the layout, right side buttons, title panel, and initializes main content panel
    private void initLayout() {
        setLayout(new BorderLayout());
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel emojiLabel = new JLabel("👟", SwingConstants.LEFT);
        emojiLabel.setFont(new Font("Dialog", Font.PLAIN, 40));
        JLabel titleLabel = new JLabel(" Shoe Inventory Manager");
        titleLabel.setFont(new Font("Dialog", Font.BOLD, 24));
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.add(emojiLabel);
        titlePanel.add(titleLabel);
        topPanel.add(titlePanel, BorderLayout.WEST);
        add(topPanel, BorderLayout.NORTH);
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBorder(BorderFactory.createTitledBorder("Options"));
        JButton searchButton = new JButton("Search Shoes");
        searchButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        searchButton.addActionListener(l -> showSearchPanel());
        JButton addButton = new JButton("Add Shoe");
        addButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        addButton.addActionListener(l -> showAddShoePanel());
        JButton manageStockButton = new JButton("Manage Stock / Sold Out");
        manageStockButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        manageStockButton.addActionListener(l -> showStockManagePanel());
        JButton filterCategoryButton = new JButton("Filter by Category");
        filterCategoryButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        filterCategoryButton.addActionListener(l -> showCategoryFilterPanel());
        JButton viewAllButton = new JButton("View All Shoes (by Aisle)");
        viewAllButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewAllButton.addActionListener(l -> showViewAllPanel());
        rightPanel.add(Box.createVerticalStrut(70));
        rightPanel.add(searchButton);
        rightPanel.add(Box.createVerticalStrut(10));
        rightPanel.add(Box.createHorizontalStrut(10));   
        rightPanel.add(addButton);
        rightPanel.add(Box.createVerticalStrut(10));
        rightPanel.add(Box.createHorizontalStrut(10));
        rightPanel.add(manageStockButton);
        rightPanel.add(Box.createVerticalStrut(10));
        rightPanel.add(Box.createHorizontalStrut(10));
        rightPanel.add(filterCategoryButton);
        rightPanel.add(Box.createVerticalStrut(10));
        rightPanel.add(Box.createHorizontalStrut(10));
        rightPanel.add(viewAllButton);
        rightPanel.add(Box.createVerticalGlue());
        add(rightPanel, BorderLayout.EAST);
        mainContentPanel = new JPanel(new BorderLayout());
        mainContentPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        showWelcomePanel();
        add(mainContentPanel, BorderLayout.CENTER);
    }

    // EFFECTS: when user selects the options, replaces main content panel with given one.
    private void setMainContentPanel(JPanel panel) {
        mainContentPanel.removeAll();
        mainContentPanel.add(panel, BorderLayout.CENTER);
        mainContentPanel.revalidate();
        mainContentPanel.repaint();
    }

    // EFFECTS: initial panel with text.
    private void showWelcomePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel(
                "<html><h2>Welcome to Shoe Inventory Manager</h2>" +
                        "<p>Select an action from the right to get started.</p></html>",
                SwingConstants.CENTER
        );
        panel.add(label, BorderLayout.CENTER);
        setMainContentPanel(panel);
    }

    // EFFECTS: replace Main content panel for search
    private void showSearchPanel() {
        JPanel panel = new SearchPanel(inventory);
        setMainContentPanel(panel);
    }

    // EFFECTS: replace Main content panel for addShoe
    private void showAddShoePanel() {
        JPanel panel = new AddShoePanel(inventory);
        setMainContentPanel(panel);
    }

    // EFFECTS: replace Main content panel for addStock
    private void showStockManagePanel() {
        JPanel panel = new StockPanel(inventory);
        setMainContentPanel(panel);
    }

    // EFFECTS: replace Main content panel for Category Filter
    private void showCategoryFilterPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel("Filter by Category panel.", SwingConstants.CENTER),
                BorderLayout.CENTER);
        setMainContentPanel(panel);
    }

    // EFFECTS: replace Main content panel for View all.
    private void showViewAllPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel("View All Shoes (by Aisle) panel.", SwingConstants.CENTER),
                BorderLayout.CENTER);
        setMainContentPanel(panel);
    }

    // EFFECTS: message when user wants to open with save file
    private void askLoadOnStart() {
        int result = JOptionPane.showConfirmDialog(
                this,
                "Do you want to load existing data from saved file?",
                "Load Data",
                JOptionPane.YES_NO_OPTION
        );

        if (result == JOptionPane.YES_OPTION) {
            loadInventory();
        }
    }

    // EFFECTS: message when user wants to close saving file
    private void handleExit() {
        int result = JOptionPane.showConfirmDialog(
                this,
                "Save data before exiting?",
                "Save Data",
                JOptionPane.YES_NO_CANCEL_OPTION
        );

        if (result == JOptionPane.CANCEL_OPTION) {
            return;
        }

        if (result == JOptionPane.YES_OPTION) {
            saveInventory();
        }

        dispose();
        System.exit(0);
    }

    // EFFECTS: loading the inventory
    private void loadInventory() {
        try {
            inventory = jsonReader.read();
            JOptionPane.showMessageDialog(this,
                    "Loaded inventory from " + JSON_STORE,
                    "Load",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Failed to load from " + JSON_STORE,
                    "Load Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // EFFECTS: save the Inventory
    private void saveInventory() {
        try {
            jsonWriter.open();
            jsonWriter.write(inventory);
            jsonWriter.close();
            JOptionPane.showMessageDialog(this,
                    "Saved inventory to " + JSON_STORE,
                    "Save",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Failed to save to " + JSON_STORE,
                    "Save Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public Inventory getInventory() {
        return inventory;
    }
}
