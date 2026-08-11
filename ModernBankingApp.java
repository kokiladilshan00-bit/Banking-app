import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class ModernBankingApp extends JFrame {

    // Color Palette
    private static final Color PRIMARY_COLOR = new Color(24, 28, 36);
    private static final Color CARD_BG = new Color(33, 39, 50);
    private static final Color ACCENT_BLUE = new Color(56, 189, 248);
    private static final Color ACCENT_GREEN = new Color(52, 211, 153);
    private static final Color ACCENT_RED = new Color(248, 113, 113);
    private static final Color TEXT_PRIMARY = new Color(243, 244, 246);
    private static final Color TEXT_SECONDARY = new Color(156, 163, 175);
    private static final Color INPUT_BG = new Color(45, 53, 67);

    // Business Logic State
    private double balance = 2500.00;
    private final String accountNumber = "ACC-8842-1092";
    private String accountHolder = "Alex Morgan";

    // CardLayout Navigation
    private CardLayout cardLayout;
    private JPanel mainContainer;

    // UI Components
    private JLabel balanceLabel;
    private JLabel welcomeLabel;
    private DefaultTableModel tableModel;
    private JTextField amountField;

    // Login Form Fields
    private JTextField userField;
    private JPasswordField passField;

    public ModernBankingApp() {
        setTitle("Apex Digital Banking");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Screen Navigation Setup using CardLayout
        cardLayout = new CardLayout();
        mainContainer = new JPanel(cardLayout);
        mainContainer.setBackground(PRIMARY_COLOR);

        // Add Screens
        mainContainer.add(createLoginPanel(), "LOGIN_SCREEN");
        mainContainer.add(createDashboardPanel(), "DASHBOARD_SCREEN");

        add(mainContainer);

        // Show Login Screen First
        cardLayout.show(mainContainer, "LOGIN_SCREEN");
    }

    // ==========================================
    // 1. LOGIN SCREEN PANEL
    // ==========================================
    private JPanel createLoginPanel() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(PRIMARY_COLOR);

        RoundedPanel loginCard = new RoundedPanel(25, CARD_BG);
        loginCard.setLayout(new GridBagLayout());
        loginCard.setBorder(new EmptyBorder(35, 40, 35, 40));
        loginCard.setPreferredSize(new Dimension(380, 420));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 10, 0);

        // App Logo/Title
        JLabel title = new JLabel("APEX BANK", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 26));
        title.setForeground(ACCENT_BLUE);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        loginCard.add(title, gbc);

        JLabel subtitle = new JLabel("Sign in to your account", SwingConstants.CENTER);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(TEXT_SECONDARY);
        gbc.gridy = 1;
        loginCard.add(subtitle, gbc);

        // Username Field
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        userLabel.setForeground(TEXT_SECONDARY);
        gbc.gridy = 2; gbc.insets = new Insets(15, 0, 2, 0);
        loginCard.add(userLabel, gbc);

        userField = createStyledTextField();
        gbc.gridy = 3; gbc.insets = new Insets(0, 0, 10, 0);
        loginCard.add(userField, gbc);

        // Password Field
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        passLabel.setForeground(TEXT_SECONDARY);
        gbc.gridy = 4; gbc.insets = new Insets(5, 0, 2, 0);
        loginCard.add(passLabel, gbc);

        passField = new JPasswordField();
        styleInputField(passField);
        gbc.gridy = 5; gbc.insets = new Insets(0, 0, 15, 0);
        loginCard.add(passField, gbc);

        // Login Button
        JButton loginBtn = createStyledButton("LOGIN", ACCENT_BLUE, PRIMARY_COLOR);
        loginBtn.addActionListener(e -> performLogin());
        gbc.gridy = 6; gbc.insets = new Insets(10, 0, 0, 0);
        loginCard.add(loginBtn, gbc);

        wrapper.add(loginCard);
        return wrapper;
    }

    private void performLogin() {
        String username = userField.getText().trim();
        String password = new String(passField.getPassword()).trim();

        // Sample Authentication Check
        if (username.equals("admin") && password.equals("1234")) {
            accountHolder = "Alex Morgan";
            welcomeLabel.setText("Welcome back, " + accountHolder);
            
            // Clear fields and Switch to Dashboard
            userField.setText("");
            passField.setText("");
            cardLayout.show(mainContainer, "DASHBOARD_SCREEN");
        } else {
            showToast("Invalid Username or Password!\n(Default: admin / 1234)", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ==========================================
    // 2. DASHBOARD PANEL
    // ==========================================
    private JPanel createDashboardPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(PRIMARY_COLOR);
        mainPanel.setBorder(new EmptyBorder(25, 25, 25, 25));

        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        mainPanel.add(createCenterPanel(), BorderLayout.CENTER);

        return mainPanel;
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel title = new JLabel("APEX BANK");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setForeground(ACCENT_BLUE);

        welcomeLabel = new JLabel("Welcome back, " + accountHolder);
        welcomeLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        welcomeLabel.setForeground(TEXT_SECONDARY);

        JButton logoutBtn = createStyledButton("Logout", ACCENT_RED, PRIMARY_COLOR);
        logoutBtn.setPreferredSize(new Dimension(85, 30));
        logoutBtn.addActionListener(e -> cardLayout.show(mainContainer, "LOGIN_SCREEN"));

        JPanel rightHeader = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        rightHeader.setOpaque(false);
        rightHeader.add(welcomeLabel);
        rightHeader.add(logoutBtn);

        header.add(title, BorderLayout.WEST);
        header.add(rightHeader, BorderLayout.EAST);
        return header;
    }

    private JPanel createCenterPanel() {
        JPanel center = new JPanel(new GridLayout(1, 2, 25, 0));
        center.setOpaque(false);

        JPanel leftColumn = new JPanel();
        leftColumn.setLayout(new BoxLayout(leftColumn, BoxLayout.Y_AXIS));
        leftColumn.setOpaque(false);

        leftColumn.add(createBalanceCard());
        leftColumn.add(Box.createVerticalStrut(20));
        leftColumn.add(createActionFormCard());

        center.add(leftColumn);
        center.add(createHistoryCard());

        return center;
    }

    private JPanel createBalanceCard() {
        RoundedPanel card = new RoundedPanel(20, CARD_BG);
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(20, 25, 20, 25));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 160));

        JPanel topDetails = new JPanel(new BorderLayout());
        topDetails.setOpaque(false);

        JLabel type = new JLabel("PREMIUM SAVINGS");
        type.setFont(new Font("SansSerif", Font.BOLD, 12));
        type.setForeground(ACCENT_BLUE);

        JLabel accNum = new JLabel(accountNumber);
        accNum.setFont(new Font("Monospaced", Font.PLAIN, 13));
        accNum.setForeground(TEXT_SECONDARY);

        topDetails.add(type, BorderLayout.WEST);
        topDetails.add(accNum, BorderLayout.EAST);

        balanceLabel = new JLabel(formatCurrency(balance));
        balanceLabel.setFont(new Font("SansSerif", Font.BOLD, 34));
        balanceLabel.setForeground(TEXT_PRIMARY);

        JLabel label = new JLabel("Available Balance");
        label.setFont(new Font("SansSerif", Font.PLAIN, 12));
        label.setForeground(TEXT_SECONDARY);

        JPanel bottomDetails = new JPanel(new BorderLayout());
        bottomDetails.setOpaque(false);
        bottomDetails.add(label, BorderLayout.NORTH);
        bottomDetails.add(balanceLabel, BorderLayout.SOUTH);

        card.add(topDetails, BorderLayout.NORTH);
        card.add(bottomDetails, BorderLayout.SOUTH);

        return card;
    }

    private JPanel createActionFormCard() {
        RoundedPanel card = new RoundedPanel(20, CARD_BG);
        card.setLayout(new GridBagLayout());
        card.setBorder(new EmptyBorder(20, 25, 20, 25));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 0, 8, 0);

        JLabel title = new JLabel("Quick Transaction");
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        title.setForeground(TEXT_PRIMARY);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        card.add(title, gbc);

        JLabel amountLabel = new JLabel("Enter Amount ($):");
        amountLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        amountLabel.setForeground(TEXT_SECONDARY);
        gbc.gridy = 1;
        card.add(amountLabel, gbc);

        amountField = createStyledTextField();
        gbc.gridy = 2;
        card.add(amountField, gbc);

        gbc.gridy = 3; gbc.gridwidth = 1; gbc.weightx = 0.5; gbc.insets = new Insets(15, 0, 0, 5);
        JButton depositBtn = createStyledButton("Deposit", ACCENT_GREEN, PRIMARY_COLOR);
        depositBtn.addActionListener(e -> handleTransaction(true));
        card.add(depositBtn, gbc);

        gbc.gridx = 1; gbc.insets = new Insets(15, 5, 0, 0);
        JButton withdrawBtn = createStyledButton("Withdraw", ACCENT_RED, PRIMARY_COLOR);
        withdrawBtn.addActionListener(e -> handleTransaction(false));
        card.add(withdrawBtn, gbc);

        return card;
    }

    private JPanel createHistoryCard() {
        RoundedPanel card = new RoundedPanel(20, CARD_BG);
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Recent Activity");
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        title.setForeground(TEXT_PRIMARY);
        title.setBorder(new EmptyBorder(0, 5, 15, 0));
        card.add(title, BorderLayout.NORTH);

        String[] columns = {"Type", "Amount", "Time"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(tableModel);
        table.setBackground(CARD_BG);
        table.setForeground(TEXT_PRIMARY);
        table.setGridColor(INPUT_BG);
        table.setRowHeight(35);
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));
        table.getTableHeader().setBackground(PRIMARY_COLOR);
        table.getTableHeader().setForeground(TEXT_SECONDARY);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(CARD_BG);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        card.add(scrollPane, BorderLayout.CENTER);
        addTransactionToTable("Initial Deposit", 2500.00);

        return card;
    }

    // ==========================================
    // HELPER LOGIC & CUSTOM STYLES
    // ==========================================
    private void handleTransaction(boolean isDeposit) {
        String input = amountField.getText().trim();
        try {
            double amount = Double.parseDouble(input);
            if (amount <= 0) {
                showToast("Please enter an amount greater than 0.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (!isDeposit && amount > balance) {
                showToast("Insufficient account balance!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            balance = isDeposit ? (balance + amount) : (balance - amount);
            balanceLabel.setText(formatCurrency(balance));
            addTransactionToTable(isDeposit ? "Deposit" : "Withdrawal", amount);

            amountField.setText("");
            showToast("Transaction completed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            showToast("Invalid input! Please enter a valid numerical amount.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addTransactionToTable(String type, double amount) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        tableModel.insertRow(0, new Object[]{type, formatCurrency(amount), timestamp});
    }

    private String formatCurrency(double val) {
        return NumberFormat.getCurrencyInstance(Locale.US).format(val);
    }

    private void showToast(String msg, String title, int type) {
        JOptionPane.showMessageDialog(this, msg, title, type);
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField();
        styleInputField(field);
        return field;
    }

    private void styleInputField(JTextField field) {
        field.setFont(new Font("SansSerif", Font.BOLD, 14));
        field.setBackground(INPUT_BG);
        field.setForeground(TEXT_PRIMARY);
        field.setCaretColor(TEXT_PRIMARY);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(INPUT_BG, 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
    }

    private JButton createStyledButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(8, 0, 8, 0));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(bg.brighter());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(bg);
            }
        });

        return btn;
    }

    static class RoundedPanel extends JPanel {
        private final int cornerRadius;
        private final Color backgroundColor;

        public RoundedPanel(int radius, Color bgColor) {
            this.cornerRadius = radius;
            this.backgroundColor = bgColor;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(backgroundColor);
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ModernBankingApp().setVisible(true);
        });
    }
}