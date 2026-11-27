

import gui.ItemEntryForm;
import gui.StockSearchFilterForm;
import service.StockReport;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.awt.BorderLayout;

public class MainApp extends JFrame {
    private static final long serialVersionUID = 1L;

    private final ItemEntryForm itemEntryForm;
    private final StockSearchFilterForm searchFilterForm;

    public MainApp() {
        setTitle("Inventory Control System");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        itemEntryForm = new ItemEntryForm();
        searchFilterForm = new StockSearchFilterForm();

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Manage Inventory", itemEntryForm);
        tabs.addTab("Search and Filter", searchFilterForm);
        tabs.addChangeListener(e -> searchFilterForm.refreshData());
        add(tabs, BorderLayout.CENTER);

        JMenuBar menuBar = new JMenuBar();
        JMenu reportsMenu = new JMenu("Reports");
        JMenuItem summaryItem = new JMenuItem("View Stock Summary Report");
        summaryItem.addActionListener(e -> {
            StockReport report = new StockReport();
            JOptionPane.showMessageDialog(this,
                    report.generateSummaryReport(),
                    "Inventory Summary",
                    JOptionPane.INFORMATION_MESSAGE);
        });
        reportsMenu.add(summaryItem);
        menuBar.add(reportsMenu);
        setJMenuBar(menuBar);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                System.err.println("Could not apply system look and feel.");
            }
            new MainApp().setVisible(true);
        });
    }
}
