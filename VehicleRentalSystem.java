import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.text.SimpleDateFormat;

class Vehicle {
    String vehicleId;
    String vehicleName;
    String vehicleType;
    double rentPerDay;
    String status;

    Vehicle(String vehicleId, String vehicleName, String vehicleType, double rentPerDay) {
        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.vehicleType = vehicleType;
        this.rentPerDay = rentPerDay;
        this.status = "Available";
    }
}

class Customer {
    String customerId;
    String customerName;
    String phone;

    Customer(String customerId, String customerName, String phone) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.phone = phone;
    }
}

class Rental {
    String rentalId;
    String customerId;
    String vehicleId;
    String rentDate;
    String returnDate;
    double totalAmount;
    String status;

    Rental(String rentalId, String customerId, String vehicleId, String rentDate, String returnDate, double totalAmount) {
        this.rentalId = rentalId;
        this.customerId = customerId;
        this.vehicleId = vehicleId;
        this.rentDate = rentDate;
        this.returnDate = returnDate;
        this.totalAmount = totalAmount;
        this.status = "Active";
    }
}

class DataStore {
    ArrayList<Vehicle> vehicles = new ArrayList<>();
    ArrayList<Customer> customers = new ArrayList<>();
    ArrayList<Rental> rentals = new ArrayList<>();
    int vehicleCounter = 1;
    int customerCounter = 1;
    int rentalCounter = 1;

    DataStore() {
        vehicles.add(new Vehicle("V001", "Toyota Corolla", "Sedan", 5000));
        vehicles.add(new Vehicle("V002", "Honda Civic", "Sedan", 5500));
        vehicles.add(new Vehicle("V003", "Suzuki Cultus", "Hatchback", 3500));
        vehicles.add(new Vehicle("V004", "Toyota Hilux", "Pickup", 8000));
        vehicles.add(new Vehicle("V005", "Honda BRV", "SUV", 7000));
        vehicleCounter = 6;

        customers.add(new Customer("C001", "Ali Hassan", "0300-1234567"));
        customers.add(new Customer("C002", "Sara Ahmed", "0311-9876543"));
        customerCounter = 3;
    }

    Vehicle findVehicle(String id) {
        for (Vehicle v : vehicles) if (v.vehicleId.equalsIgnoreCase(id)) return v;
        return null;
    }

    Customer findCustomer(String id) {
        for (Customer c : customers) if (c.customerId.equalsIgnoreCase(id)) return c;
        return null;
    }

    Rental findActiveRental(String vehicleId) {
        for (Rental r : rentals)
            if (r.vehicleId.equalsIgnoreCase(vehicleId) && r.status.equals("Active")) return r;
        return null;
    }
}

public class VehicleRentalSystem extends JFrame {

    DataStore store = new DataStore();
    Color BG = new Color(13, 17, 30);
    Color PANEL = new Color(22, 28, 48);
    Color CARD = new Color(30, 38, 65);
    Color ACCENT = new Color(255, 165, 0);
    Color ACCENT2 = new Color(255, 200, 80);
    Color TEXT = new Color(230, 230, 240);
    Color SUBTEXT = new Color(140, 150, 180);
    Color SUCCESS = new Color(50, 200, 120);
    Color DANGER = new Color(220, 70, 70);
    Color AVAILABLE = new Color(50, 200, 120);
    Color RENTED = new Color(220, 70, 70);

    JPanel contentArea;
    CardLayout cardLayout;
    JLabel headerTitle;

    public VehicleRentalSystem() {
        setTitle("Vehicle Rental Management System");
        setSize(1150, 720);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);

        add(buildSidebar(), BorderLayout.WEST);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BG);
        main.add(buildHeader(), BorderLayout.NORTH);

        cardLayout = new CardLayout();
        contentArea = new JPanel(cardLayout);
        contentArea.setBackground(BG);
        contentArea.add(buildDashboard(), "dashboard");
        contentArea.add(buildVehiclePanel(), "vehicles");
        contentArea.add(buildCustomerPanel(), "customers");
        contentArea.add(buildRentalPanel(), "rentals");
        contentArea.add(buildReturnPanel(), "returns");
        contentArea.add(buildReportsPanel(), "reports");

        main.add(contentArea, BorderLayout.CENTER);
        add(main, BorderLayout.CENTER);

        setVisible(true);
    }

    JPanel buildHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(PANEL);
        panel.setBorder(BorderFactory.createEmptyBorder(14, 24, 14, 24));

        headerTitle = new JLabel("Dashboard");
        headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headerTitle.setForeground(TEXT);

        JLabel sub = new JLabel("Vehicle Rental Management System  |  Rehan Ali  |  L1F23BSSE0230");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        sub.setForeground(SUBTEXT);

        panel.add(headerTitle, BorderLayout.WEST);
        panel.add(sub, BorderLayout.EAST);
        return panel;
    }

    JPanel buildSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(PANEL);
        sidebar.setPreferredSize(new Dimension(200, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JLabel logo = new JLabel("  AUTO RENT", SwingConstants.LEFT);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        logo.setForeground(ACCENT);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        logo.setBorder(BorderFactory.createEmptyBorder(0, 18, 24, 0));
        sidebar.add(logo);

        String[][] navItems = {
                {"Dashboard", "dashboard"},
                {"Vehicles", "vehicles"},
                {"Customers", "customers"},
                {"Rent Vehicle", "rentals"},
                {"Return Vehicle", "returns"},
                {"Reports", "reports"}
        };

        for (String[] item : navItems) {
            sidebar.add(navButton(item[0], item[1]));
        }

        return sidebar;
    }

    JButton navButton(String label, String card) {
        JButton btn = new JButton("  " + label);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setForeground(SUBTEXT);
        btn.setBackground(PANEL);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMaximumSize(new Dimension(200, 44));
        btn.setPreferredSize(new Dimension(200, 44));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setForeground(ACCENT);
                btn.setBackground(new Color(35, 45, 75));
            }
            public void mouseExited(MouseEvent e) {
                btn.setForeground(SUBTEXT);
                btn.setBackground(PANEL);
            }
        });
        btn.addActionListener(e -> {
            cardLayout.show(contentArea, card);
            headerTitle.setText(label);
            if (card.equals("dashboard")) refreshDashboard();
            if (card.equals("vehicles")) refreshVehicleTable();
            if (card.equals("customers")) refreshCustomerTable();
            if (card.equals("reports")) refreshReports();
        });
        return btn;
    }

    JPanel dashboardPanel;
    JLabel statTotalVehicles, statAvailable, statRented, statCustomers, statRevenue, statActiveRentals;

    JPanel buildDashboard() {
        dashboardPanel = new JPanel(new BorderLayout(0, 20));
        dashboardPanel.setBackground(BG);
        dashboardPanel.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JPanel statsRow = new JPanel(new GridLayout(1, 3, 16, 0));
        statsRow.setBackground(BG);

        statTotalVehicles = new JLabel("0");
        statAvailable = new JLabel("0");
        statRented = new JLabel("0");
        statCustomers = new JLabel("0");
        statRevenue = new JLabel("Rs. 0");
        statActiveRentals = new JLabel("0");

        statsRow.add(statCard("Total Vehicles", statTotalVehicles, new Color(70, 100, 200)));
        statsRow.add(statCard("Available", statAvailable, SUCCESS));
        statsRow.add(statCard("Rented Out", statRented, DANGER));

        JPanel statsRow2 = new JPanel(new GridLayout(1, 3, 16, 0));
        statsRow2.setBackground(BG);
        statsRow2.add(statCard("Total Customers", statCustomers, new Color(150, 80, 200)));
        statsRow2.add(statCard("Active Rentals", statActiveRentals, ACCENT));
        statsRow2.add(statCard("Total Revenue", statRevenue, new Color(50, 170, 180)));

        JPanel allStats = new JPanel(new GridLayout(2, 1, 0, 16));
        allStats.setBackground(BG);
        allStats.add(statsRow);
        allStats.add(statsRow2);

        JLabel recentTitle = new JLabel("Recent Rentals");
        recentTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        recentTitle.setForeground(TEXT);
        recentTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        dashboardPanel.add(allStats, BorderLayout.NORTH);
        dashboardPanel.add(recentTitle, BorderLayout.CENTER);

        refreshDashboard();
        return dashboardPanel;
    }

    JPanel statCard(String label, JLabel valueLabel, Color accent) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(accent, 2),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lbl.setForeground(SUBTEXT);

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        valueLabel.setForeground(accent);

        card.add(lbl, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    void refreshDashboard() {
        int total = store.vehicles.size();
        long available = store.vehicles.stream().filter(v -> v.status.equals("Available")).count();
        long rented = store.vehicles.stream().filter(v -> v.status.equals("Rented")).count();
        long activeRentals = store.rentals.stream().filter(r -> r.status.equals("Active")).count();
        double revenue = store.rentals.stream().filter(r -> r.status.equals("Returned")).mapToDouble(r -> r.totalAmount).sum();

        statTotalVehicles.setText(String.valueOf(total));
        statAvailable.setText(String.valueOf(available));
        statRented.setText(String.valueOf(rented));
        statCustomers.setText(String.valueOf(store.customers.size()));
        statActiveRentals.setText(String.valueOf(activeRentals));
        statRevenue.setText("Rs. " + (int) revenue);
    }

    DefaultTableModel vehicleTableModel;

    JPanel buildVehiclePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 16));
        panel.setBackground(BG);
        panel.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JPanel form = new JPanel(new GridLayout(2, 4, 12, 12));
        form.setBackground(CARD);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(50, 60, 100)),
                BorderFactory.createEmptyBorder(16, 16, 16, 16)));

        JTextField nameF = field();
        JComboBox<String> typeBox = combo(new String[]{"Sedan", "Hatchback", "SUV", "Pickup", "Van"});
        JTextField rentF = field();
        JButton addBtn = accentBtn("Add Vehicle");
        JButton deleteBtn = dangerBtn("Delete Selected");
        JButton updateBtn = secondaryBtn("Update Status");

        form.add(labeledField("Vehicle Name", nameF));
        form.add(labeledField("Vehicle Type", typeBox));
        form.add(labeledField("Rent Per Day (Rs.)", rentF));
        form.add(flowPanel(addBtn));
        form.add(new JLabel());
        form.add(new JLabel());
        form.add(new JLabel());
        form.add(flowPanel(deleteBtn, updateBtn));

        String[] cols = {"Vehicle ID", "Name", "Type", "Rent/Day", "Status"};
        vehicleTableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = styledTable(vehicleTableModel);
        refreshVehicleTable();

        addBtn.addActionListener(e -> {
            String name = nameF.getText().trim();
            String rent = rentF.getText().trim();
            if (name.isEmpty() || rent.isEmpty()) { msg("Fill all fields."); return; }
            try {
                double r = Double.parseDouble(rent);
                String id = "V" + String.format("%03d", store.vehicleCounter++);
                store.vehicles.add(new Vehicle(id, name, typeBox.getSelectedItem().toString(), r));
                nameF.setText(""); rentF.setText("");
                refreshVehicleTable();
                msg("Vehicle added: " + id);
            } catch (NumberFormatException ex) { msg("Invalid rent amount."); }
        });

        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { msg("Select a vehicle first."); return; }
            String vid = vehicleTableModel.getValueAt(row, 0).toString();
            Vehicle v = store.findVehicle(vid);
            if (v != null && v.status.equals("Rented")) { msg("Cannot delete a rented vehicle."); return; }
            store.vehicles.removeIf(veh -> veh.vehicleId.equals(vid));
            refreshVehicleTable();
            msg("Vehicle deleted: " + vid);
        });

        updateBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { msg("Select a vehicle first."); return; }
            String vid = vehicleTableModel.getValueAt(row, 0).toString();
            Vehicle v = store.findVehicle(vid);
            if (v != null) {
                v.status = v.status.equals("Available") ? "Maintenance" : "Available";
                refreshVehicleTable();
                msg("Status updated for: " + vid);
            }
        });

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    void refreshVehicleTable() {
        if (vehicleTableModel == null) return;
        vehicleTableModel.setRowCount(0);
        for (Vehicle v : store.vehicles) {
            vehicleTableModel.addRow(new Object[]{v.vehicleId, v.vehicleName, v.vehicleType, "Rs. " + (int) v.rentPerDay, v.status});
        }
    }

    DefaultTableModel customerTableModel;

    JPanel buildCustomerPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 16));
        panel.setBackground(BG);
        panel.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JPanel form = new JPanel(new GridLayout(1, 4, 12, 0));
        form.setBackground(CARD);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(50, 60, 100)),
                BorderFactory.createEmptyBorder(16, 16, 16, 16)));

        JTextField nameF = field();
        JTextField phoneF = field();
        JButton addBtn = accentBtn("Register Customer");
        JButton deleteBtn = dangerBtn("Delete Selected");

        form.add(labeledField("Customer Name", nameF));
        form.add(labeledField("Phone Number", phoneF));
        form.add(flowPanel(addBtn));
        form.add(flowPanel(deleteBtn));

        String[] cols = {"Customer ID", "Name", "Phone"};
        customerTableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = styledTable(customerTableModel);
        refreshCustomerTable();

        addBtn.addActionListener(e -> {
            String name = nameF.getText().trim();
            String phone = phoneF.getText().trim();
            if (name.isEmpty() || phone.isEmpty()) { msg("Fill all fields."); return; }
            String id = "C" + String.format("%03d", store.customerCounter++);
            store.customers.add(new Customer(id, name, phone));
            nameF.setText(""); phoneF.setText("");
            refreshCustomerTable();
            msg("Customer registered: " + id);
        });

        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { msg("Select a customer first."); return; }
            String cid = customerTableModel.getValueAt(row, 0).toString();
            store.customers.removeIf(c -> c.customerId.equals(cid));
            refreshCustomerTable();
            msg("Customer deleted: " + cid);
        });

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    void refreshCustomerTable() {
        if (customerTableModel == null) return;
        customerTableModel.setRowCount(0);
        for (Customer c : store.customers) {
            customerTableModel.addRow(new Object[]{c.customerId, c.customerName, c.phone});
        }
    }

    DefaultTableModel rentalTableModel;

    JPanel buildRentalPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 16));
        panel.setBackground(BG);
        panel.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JPanel form = new JPanel(new GridLayout(2, 3, 12, 12));
        form.setBackground(CARD);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(50, 60, 100)),
                BorderFactory.createEmptyBorder(16, 16, 16, 16)));

        JTextField custIdF = field();
        JTextField vehIdF = field();
        JTextField rentDateF = field();
        rentDateF.setText(new SimpleDateFormat("dd-MM-yyyy").format(new Date()));
        JTextField returnDateF = field();
        JLabel amountLbl = new JLabel("Rs. 0");
        amountLbl.setForeground(ACCENT);
        amountLbl.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JButton calcBtn = secondaryBtn("Calculate");
        JButton rentBtn = accentBtn("Confirm Rent");

        calcBtn.addActionListener(e -> {
            try {
                Vehicle v = store.findVehicle(vehIdF.getText().trim());
                if (v == null) { msg("Vehicle not found."); return; }
                if (!v.status.equals("Available")) { msg("Vehicle not available."); return; }
                SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
                Date d1 = sdf.parse(rentDateF.getText().trim());
                Date d2 = sdf.parse(returnDateF.getText().trim());
                long days = (d2.getTime() - d1.getTime()) / (1000 * 60 * 60 * 24);
                if (days <= 0) { msg("Return date must be after rent date."); return; }
                double total = days * v.rentPerDay;
                amountLbl.setText("Rs. " + (int) total + " (" + days + " days)");
            } catch (Exception ex) { msg("Check dates format: dd-MM-yyyy"); }
        });

        rentBtn.addActionListener(e -> {
            try {
                Customer c = store.findCustomer(custIdF.getText().trim());
                Vehicle v = store.findVehicle(vehIdF.getText().trim());
                if (c == null) { msg("Customer not found."); return; }
                if (v == null) { msg("Vehicle not found."); return; }
                if (!v.status.equals("Available")) { msg("Vehicle not available."); return; }
                SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
                Date d1 = sdf.parse(rentDateF.getText().trim());
                Date d2 = sdf.parse(returnDateF.getText().trim());
                long days = (d2.getTime() - d1.getTime()) / (1000 * 60 * 60 * 24);
                if (days <= 0) { msg("Return date must be after rent date."); return; }
                double total = days * v.rentPerDay;
                String rid = "R" + String.format("%03d", store.rentalCounter++);
                store.rentals.add(new Rental(rid, c.customerId, v.vehicleId, rentDateF.getText().trim(), returnDateF.getText().trim(), total));
                v.status = "Rented";
                custIdF.setText(""); vehIdF.setText(""); returnDateF.setText("");
                amountLbl.setText("Rs. 0");
                refreshRentalTable();
                msg("Rental confirmed: " + rid + " | Amount: Rs. " + (int) total);
            } catch (Exception ex) { msg("Check all fields and date format."); }
        });

        form.add(labeledField("Customer ID", custIdF));
        form.add(labeledField("Vehicle ID", vehIdF));
        form.add(flowPanel(calcBtn));
        form.add(labeledField("Rent Date (dd-MM-yyyy)", rentDateF));
        form.add(labeledField("Return Date (dd-MM-yyyy)", returnDateF));

        JPanel amtPanel = new JPanel(new BorderLayout());
        amtPanel.setBackground(CARD);
        JLabel amtLbl2 = new JLabel("Total Amount");
        amtLbl2.setForeground(SUBTEXT);
        amtLbl2.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        amtPanel.add(amtLbl2, BorderLayout.NORTH);
        amtPanel.add(amountLbl, BorderLayout.CENTER);
        amtPanel.add(rentBtn, BorderLayout.SOUTH);
        form.add(amtPanel);

        String[] cols = {"Rental ID", "Customer ID", "Vehicle ID", "Rent Date", "Return Date", "Amount", "Status"};
        rentalTableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = styledTable(rentalTableModel);
        refreshRentalTable();

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    void refreshRentalTable() {
        if (rentalTableModel == null) return;
        rentalTableModel.setRowCount(0);
        for (Rental r : store.rentals) {
            rentalTableModel.addRow(new Object[]{r.rentalId, r.customerId, r.vehicleId, r.rentDate, r.returnDate, "Rs. " + (int) r.totalAmount, r.status});
        }
    }

    JPanel buildReturnPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 16));
        panel.setBackground(BG);
        panel.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JPanel form = new JPanel(new GridLayout(1, 3, 12, 0));
        form.setBackground(CARD);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(50, 60, 100)),
                BorderFactory.createEmptyBorder(16, 16, 16, 16)));

        JTextField vehIdF = field();
        JLabel infoLbl = new JLabel("Enter Vehicle ID to return");
        infoLbl.setForeground(SUBTEXT);
        infoLbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JButton returnBtn = accentBtn("Process Return");

        returnBtn.addActionListener(e -> {
            String vid = vehIdF.getText().trim();
            Vehicle v = store.findVehicle(vid);
            if (v == null) { msg("Vehicle not found."); return; }
            Rental r = store.findActiveRental(vid);
            if (r == null) { msg("No active rental for this vehicle."); return; }
            r.status = "Returned";
            v.status = "Available";
            vehIdF.setText("");
            infoLbl.setText("Returned: " + vid + " | Amount Collected: Rs. " + (int) r.totalAmount);
            infoLbl.setForeground(SUCCESS);
            refreshRentalTable();
            refreshVehicleTable();
            msg("Vehicle returned: " + vid + " | Rental: " + r.rentalId);
        });

        form.add(labeledField("Vehicle ID", vehIdF));
        form.add(flowPanel(infoLbl));
        form.add(flowPanel(returnBtn));

        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBackground(BG);

        JLabel title = new JLabel("Active Rentals");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(TEXT);
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        DefaultTableModel activeModel = new DefaultTableModel(
                new String[]{"Rental ID", "Customer ID", "Vehicle ID", "Rent Date", "Return Date", "Amount"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable activeTable = styledTable(activeModel);

        returnBtn.addActionListener(ev -> {
            activeModel.setRowCount(0);
            for (Rental r : store.rentals) {
                if (r.status.equals("Active"))
                    activeModel.addRow(new Object[]{r.rentalId, r.customerId, r.vehicleId, r.rentDate, r.returnDate, "Rs. " + (int) r.totalAmount});
            }
        });

        for (Rental r : store.rentals) {
            if (r.status.equals("Active"))
                activeModel.addRow(new Object[]{r.rentalId, r.customerId, r.vehicleId, r.rentDate, r.returnDate, "Rs. " + (int) r.totalAmount});
        }

        infoPanel.add(title, BorderLayout.NORTH);
        infoPanel.add(new JScrollPane(activeTable), BorderLayout.CENTER);

        panel.add(form, BorderLayout.NORTH);
        panel.add(infoPanel, BorderLayout.CENTER);
        return panel;
    }

    JTextArea reportArea;

    JPanel buildReportsPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 16));
        panel.setBackground(BG);
        panel.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        btnRow.setBackground(BG);
        JButton allVeh = accentBtn("Vehicle Report");
        JButton allCust = secondaryBtn("Customer Report");
        JButton allRent = secondaryBtn("Rental History");
        JButton revenue = dangerBtn("Revenue Report");

        btnRow.add(allVeh);
        btnRow.add(allCust);
        btnRow.add(allRent);
        btnRow.add(revenue);

        reportArea = new JTextArea();
        reportArea.setBackground(new Color(15, 18, 30));
        reportArea.setForeground(new Color(150, 255, 150));
        reportArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        reportArea.setEditable(false);
        reportArea.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        allVeh.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("===== VEHICLE REPORT =====\n\n");
            for (Vehicle v : store.vehicles)
                sb.append("ID: ").append(v.vehicleId).append(" | ").append(v.vehicleName).append(" | ").append(v.vehicleType).append(" | Rs. ").append((int) v.rentPerDay).append("/day | ").append(v.status).append("\n");
            reportArea.setText(sb.toString());
        });

        allCust.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("===== CUSTOMER REPORT =====\n\n");
            for (Customer c : store.customers)
                sb.append("ID: ").append(c.customerId).append(" | ").append(c.customerName).append(" | ").append(c.phone).append("\n");
            reportArea.setText(sb.toString());
        });

        allRent.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("===== RENTAL HISTORY =====\n\n");
            for (Rental r : store.rentals)
                sb.append("Rental: ").append(r.rentalId).append(" | Customer: ").append(r.customerId).append(" | Vehicle: ").append(r.vehicleId).append(" | ").append(r.rentDate).append(" to ").append(r.returnDate).append(" | Rs. ").append((int) r.totalAmount).append(" | ").append(r.status).append("\n");
            reportArea.setText(sb.toString());
        });

        revenue.addActionListener(e -> {
            double total = store.rentals.stream().filter(r -> r.status.equals("Returned")).mapToDouble(r -> r.totalAmount).sum();
            long completed = store.rentals.stream().filter(r -> r.status.equals("Returned")).count();
            long active = store.rentals.stream().filter(r -> r.status.equals("Active")).count();
            StringBuilder sb = new StringBuilder("===== REVENUE REPORT =====\n\n");
            sb.append("Total Completed Rentals : ").append(completed).append("\n");
            sb.append("Active Rentals           : ").append(active).append("\n");
            sb.append("Total Revenue Collected  : Rs. ").append((int) total).append("\n");
            reportArea.setText(sb.toString());
        });

        panel.add(btnRow, BorderLayout.NORTH);
        panel.add(new JScrollPane(reportArea), BorderLayout.CENTER);
        refreshReports();
        return panel;
    }

    void refreshReports() {
        if (reportArea != null) reportArea.setText("Click a report button above to generate report.");
    }

    JTable styledTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setBackground(CARD);
        table.setForeground(TEXT);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(28);
        table.setGridColor(new Color(45, 55, 90));
        table.setSelectionBackground(new Color(60, 80, 150));
        table.setSelectionForeground(Color.WHITE);
        table.getTableHeader().setBackground(new Color(30, 38, 65));
        table.getTableHeader().setForeground(ACCENT);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.setShowGrid(true);
        return table;
    }

    JTextField field() {
        JTextField f = new JTextField();
        f.setBackground(new Color(40, 50, 80));
        f.setForeground(TEXT);
        f.setCaretColor(TEXT);
        f.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 85, 140)),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        return f;
    }

    JComboBox<String> combo(String[] items) {
        JComboBox<String> box = new JComboBox<>(items);
        box.setBackground(new Color(40, 50, 80));
        box.setForeground(TEXT);
        box.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return box;
    }

    JPanel labeledField(String label, JComponent field) {
        JPanel p = new JPanel(new BorderLayout(0, 4));
        p.setBackground(CARD);
        JLabel lbl = new JLabel(label);
        lbl.setForeground(SUBTEXT);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        p.add(lbl, BorderLayout.NORTH);
        p.add(field, BorderLayout.CENTER);
        return p;
    }

    JPanel flowPanel(JComponent... comps) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        p.setBackground(CARD);
        for (JComponent c : comps) p.add(c);
        return p;
    }

    JButton accentBtn(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(ACCENT);
        btn.setForeground(new Color(20, 20, 20));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        return btn;
    }

    JButton secondaryBtn(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(new Color(50, 65, 110));
        btn.setForeground(TEXT);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        return btn;
    }

    JButton dangerBtn(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(DANGER);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        return btn;
    }

    void msg(String text) {
        JOptionPane.showMessageDialog(this, text, "System", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new VehicleRentalSystem();
            }
        });
    }
}