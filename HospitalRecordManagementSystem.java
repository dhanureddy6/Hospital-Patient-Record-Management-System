import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListCellRenderer;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class HospitalRecordManagementSystem {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(LoginFrame::new);
    }

    static class Patient {
        String id, name, age, gender, phone, address, bloodGroup, condition;

        Patient(String id, String name, String age, String gender, String phone,
                String address, String bloodGroup, String condition) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.gender = gender;
            this.phone = phone;
            this.address = address;
            this.bloodGroup = bloodGroup;
            this.condition = condition;
        }
    }

    static class Doctor {
        String id, name, specialty, phone, email;

        Doctor(String id, String name, String specialty, String phone, String email) {
            this.id = id;
            this.name = name;
            this.specialty = specialty;
            this.phone = phone;
            this.email = email;
        }
    }

    static class Appointment {
        String id, patientId, patientName, doctorId, doctorName, date, time, status;

        Appointment(String id, String patientId, String patientName, String doctorId,
                    String doctorName, String date, String time, String status) {
            this.id = id;
            this.patientId = patientId;
            this.patientName = patientName;
            this.doctorId = doctorId;
            this.doctorName = doctorName;
            this.date = date;
            this.time = time;
            this.status = status;
        }
    }

    static class LoginFrame extends JFrame {
        private final JTextField usernameField = new JTextField();
        private final JPasswordField passwordField = new JPasswordField();

        LoginFrame() {
            setTitle("Hospital Record Management - Login");
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setSize(940, 600);
            setMinimumSize(new Dimension(800, 520));
            setLocationRelativeTo(null);
            setResizable(true);

            JPanel root = new JPanel(new GridLayout(1, 2));
            root.setBackground(Color.WHITE);

            JPanel left = new JPanel();
            left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
            left.setBackground(new Color(70, 86, 180));
            left.setBorder(new EmptyBorder(70, 55, 50, 55));

            JLabel heart = new JLabel("+");
            heart.setForeground(Color.WHITE);
            heart.setFont(new Font("Segoe UI", Font.BOLD, 58));
            heart.setAlignmentX(Component.LEFT_ALIGNMENT);
            JLabel title = new JLabel("<html><b>Hospital<br>Records</b></html>");
            title.setForeground(Color.WHITE);
            title.setFont(new Font("Segoe UI", Font.BOLD, 34));
            title.setAlignmentX(Component.LEFT_ALIGNMENT);
            JLabel subtitle = new JLabel("<html>Secure patient and appointment<br>management made simple.</html>");
            subtitle.setForeground(new Color(225, 228, 255));
            subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 17));
            subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

            left.add(heart);
            left.add(Box.createVerticalStrut(18));
            left.add(title);
            left.add(Box.createVerticalStrut(18));
            left.add(subtitle);
            left.add(Box.createVerticalGlue());

            JPanel right = new JPanel(new GridBagLayout());
            right.setBackground(new Color(248, 250, 255));
            JPanel card = new JPanel(new GridBagLayout());
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(225, 230, 245)),
                    new EmptyBorder(35, 40, 35, 40)));

            GridBagConstraints c = new GridBagConstraints();
            c.gridx = 0;
            c.gridy = 0;
            c.gridwidth = 2;
            c.fill = GridBagConstraints.HORIZONTAL;
            c.weightx = 1;

            JLabel welcome = new JLabel("Welcome Back");
            welcome.setFont(new Font("Segoe UI", Font.BOLD, 28));
            welcome.setForeground(new Color(42, 49, 82));
            card.add(welcome, c);
            c.gridy++;
            JLabel prompt = new JLabel("Sign in to manage hospital records");
            prompt.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            prompt.setForeground(new Color(120, 128, 150));
            card.add(prompt, c);

            c.gridy++;
            c.insets = new Insets(28, 0, 6, 0);
            JLabel userLabel = new JLabel("USERNAME");
            userLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            userLabel.setForeground(new Color(95, 104, 130));
            card.add(userLabel, c);

            c.gridy++;
            c.insets = new Insets(0, 0, 12, 0);
            styleTextField(usernameField);
            usernameField.setText("admin");
            card.add(usernameField, c);

            c.gridy++;
            c.insets = new Insets(8, 0, 6, 0);
            JLabel passLabel = new JLabel("PASSWORD");
            passLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            passLabel.setForeground(new Color(95, 104, 130));
            card.add(passLabel, c);

            c.gridy++;
            c.insets = new Insets(0, 0, 16, 0);
            styleTextField(passwordField);
            passwordField.setText("admin123");
            card.add(passwordField, c);

            c.gridy++;
            c.insets = new Insets(8, 0, 0, 0);
            JButton login = primaryButton("Sign In");
            login.setPreferredSize(new Dimension(280, 48));
            card.add(login, c);

            c.gridy++;
            c.insets = new Insets(14, 0, 0, 0);
            JLabel hint = new JLabel("Demo: admin / admin123");
            hint.setHorizontalAlignment(SwingConstants.CENTER);
            hint.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            hint.setForeground(new Color(145, 151, 170));
            card.add(hint, c);

            right.add(card);
            root.add(left);
            root.add(right);
            setContentPane(root);

            login.addActionListener(e -> login());
            getRootPane().setDefaultButton(login);
            passwordField.addActionListener(e -> login());
            setVisible(true);
        }

        private void login() {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());
            if ("admin".equals(username) && "admin123".equals(password)) {
                dispose();
                new MainFrame();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Invalid username or password.",
                        "Login Failed", JOptionPane.ERROR_MESSAGE);
                passwordField.selectAll();
            }
        }
    }

    static class MainFrame extends JFrame {
        private final ArrayList<Patient> patients = new ArrayList<>();
        private final ArrayList<Doctor> doctors = new ArrayList<>();
        private final ArrayList<Appointment> appointments = new ArrayList<>();

        private final JPanel content = new JPanel(new CardLayout());
        private final CardLayout cardLayout = (CardLayout) content.getLayout();

        private final JLabel patientStat = new JLabel();
        private final JLabel doctorStat = new JLabel();
        private final JLabel appointmentStat = new JLabel();

        private final DefaultTableModel patientModel =
                new DefaultTableModel(new Object[]{"Patient ID", "Name", "Age", "Gender", "Phone",
                        "Address", "Blood Group", "Condition"}, 0) {
                    @Override public boolean isCellEditable(int row, int column) { return false; }
                };
        private final JTable patientTable = new JTable(patientModel);

        private final DefaultTableModel doctorModel =
                new DefaultTableModel(new Object[]{"Doctor ID", "Name", "Specialty", "Phone", "Email"}, 0) {
                    @Override public boolean isCellEditable(int row, int column) { return false; }
                };
        private final JTable doctorTable = new JTable(doctorModel);

        private final DefaultTableModel appointmentModel =
                new DefaultTableModel(new Object[]{"Appointment ID", "Patient ID", "Patient Name",
                        "Doctor ID", "Doctor Name", "Date", "Time", "Status"}, 0) {
                    @Override public boolean isCellEditable(int row, int column) { return false; }
                };
        private final JTable appointmentTable = new JTable(appointmentModel);

        MainFrame() {
            seedData();
            setTitle("Hospital Record Management System");
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setSize(1280, 760);
            setMinimumSize(new Dimension(1050, 650));
            setLocationRelativeTo(null);
            setResizable(true);
            setLayout(new BorderLayout());

            add(createSidebar(), BorderLayout.WEST);
            content.setBackground(new Color(244, 247, 252));
            content.add(createDashboard(), "DASHBOARD");
            content.add(createPatientsPanel(), "PATIENTS");
            content.add(createDoctorsPanel(), "DOCTORS");
            content.add(createAppointmentsPanel(), "APPOINTMENTS");
            content.add(createAboutPanel(), "ABOUT");
            add(content, BorderLayout.CENTER);

            refreshPatientTable();
            refreshDoctorTable();
            refreshAppointmentTable();
            updateStats();
            setVisible(true);
        }

        private void seedData() {
            patients.add(new Patient("P001", "Aarav Sharma", "32", "Male", "9876543210",
                    "Hyderabad", "O+", "Fever"));
            patients.add(new Patient("P002", "Meera Reddy", "28", "Female", "9123456780",
                    "Bangalore", "A+", "Migraine"));
            doctors.add(new Doctor("D001", "Dr. Kavya Rao", "Cardiology", "9988776655",
                    "kavya.rao@hospital.com"));
            doctors.add(new Doctor("D002", "Dr. Nikhil Kumar", "Neurology", "9870012345",
                    "nikhil.kumar@hospital.com"));
            appointments.add(new Appointment("A001", "P001", "Aarav Sharma", "D001",
                    "Dr. Kavya Rao", "2026-01-10", "10:30 AM", "Scheduled"));
        }

        private JPanel createSidebar() {
            JPanel sidebar = new JPanel();
            sidebar.setPreferredSize(new Dimension(220, 0));
            sidebar.setBackground(new Color(48, 55, 116));
            sidebar.setLayout(new BorderLayout());

            JPanel brand = new JPanel();
            brand.setOpaque(false);
            brand.setBorder(new EmptyBorder(24, 22, 24, 12));
            brand.setLayout(new BoxLayout(brand, BoxLayout.Y_AXIS));
            JLabel plus = new JLabel("+");
            plus.setForeground(Color.WHITE);
            plus.setFont(new Font("Segoe UI", Font.BOLD, 34));
            JLabel name = new JLabel("<html><b>MEDI</b>CARE<br><font size='3'>Hospital System</font></html>");
            name.setForeground(Color.WHITE);
            name.setFont(new Font("Segoe UI", Font.PLAIN, 17));
            brand.add(plus);
            brand.add(Box.createVerticalStrut(8));
            brand.add(name);
            sidebar.add(brand, BorderLayout.NORTH);

            JPanel nav = new JPanel();
            nav.setOpaque(false);
            nav.setLayout(new BoxLayout(nav, BoxLayout.Y_AXIS));
            nav.setBorder(new EmptyBorder(20, 12, 20, 12));
            nav.add(navButton("Dashboard", "DASHBOARD", true));
            nav.add(Box.createVerticalStrut(8));
            nav.add(navButton("Patients", "PATIENTS", false));
            nav.add(Box.createVerticalStrut(8));
            nav.add(navButton("Doctors", "DOCTORS", false));
            nav.add(Box.createVerticalStrut(8));
            nav.add(navButton("Appointments", "APPOINTMENTS", false));
            nav.add(Box.createVerticalStrut(8));
            nav.add(navButton("About", "ABOUT", false));
            sidebar.add(nav, BorderLayout.CENTER);

            JButton logout = new JButton("Logout");
            styleSecondaryButton(logout);
            logout.setForeground(Color.WHITE);
            logout.setBackground(new Color(66, 74, 145));
            logout.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
            logout.setAlignmentX(Component.LEFT_ALIGNMENT);
            logout.addActionListener(e -> {
                dispose();
                new LoginFrame();
            });
            JPanel bottom = new JPanel();
            bottom.setOpaque(false);
            bottom.setBorder(new EmptyBorder(12, 12, 20, 12));
            bottom.setLayout(new BoxLayout(bottom, BoxLayout.Y_AXIS));
            bottom.add(logout);
            sidebar.add(bottom, BorderLayout.SOUTH);
            return sidebar;
        }

        private JButton navButton(String text, String card, boolean active) {
            JButton button = new JButton(text);
            button.setHorizontalAlignment(SwingConstants.LEFT);
            button.setFont(new Font("Segoe UI", Font.BOLD, 14));
            button.setBorder(new EmptyBorder(10, 14, 10, 14));
            button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
            button.setFocusPainted(false);
            button.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
            button.setForeground(active ? new Color(48, 55, 116) : Color.WHITE);
            button.setBackground(active ? new Color(223, 226, 255) : new Color(48, 55, 116));
            button.setOpaque(true);
            button.setBorderPainted(false);
            button.addActionListener(e -> cardLayout.show(content, card));
            return button;
        }

        private JPanel createDashboard() {
            JPanel panel = pagePanel("Dashboard");
            JLabel welcome = new JLabel("Welcome, Administrator");
            welcome.setFont(new Font("Segoe UI", Font.PLAIN, 15));
            welcome.setForeground(new Color(120, 128, 150));

            JPanel header = new JPanel(new BorderLayout());
            header.setOpaque(false);
            header.add(pageTitle("Dashboard"), BorderLayout.WEST);
            header.add(welcome, BorderLayout.EAST);

            panel.add(header);
            panel.add(Box.createVerticalStrut(24));

            JPanel stats = new JPanel(new GridLayout(1, 3, 18, 0));
            stats.setOpaque(false);
            stats.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));
            stats.add(createStatCard("TOTAL PATIENTS", patientStat, new Color(91, 102, 210)));
            stats.add(createStatCard("TOTAL DOCTORS", doctorStat, new Color(108, 91, 180)));
            stats.add(createStatCard("APPOINTMENTS", appointmentStat, new Color(49, 166, 178)));
            panel.add(stats);
            panel.add(Box.createVerticalStrut(24));

            JPanel overview = new JPanel(new BorderLayout());
            overview.setOpaque(true);
            overview.setBackground(Color.WHITE);
            overview.setBorder(new EmptyBorder(20, 24, 20, 24));
            JLabel title = new JLabel("Hospital Overview");
            title.setFont(new Font("Segoe UI", Font.BOLD, 18));
            title.setForeground(new Color(52, 59, 92));
            overview.add(title, BorderLayout.NORTH);
            JTextArea summary = new JTextArea(
                    "Use the Patients section to register, search, update or remove patient records.\n"
                    + "Use Doctors to maintain your medical team and Appointments to schedule visits.");
            summary.setEditable(false);
            summary.setOpaque(false);
            summary.setFont(new Font("Segoe UI", Font.PLAIN, 15));
            summary.setForeground(new Color(105, 114, 140));
            summary.setBorder(new EmptyBorder(16, 0, 8, 0));
            overview.add(summary, BorderLayout.CENTER);
            panel.add(overview);
            return panel;
        }

        private JPanel createStatCard(String labelText, JLabel valueLabel, Color color) {
            JPanel card = new JPanel(new BorderLayout());
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 5, 0, 0, color),
                    new EmptyBorder(20, 22, 18, 20)));
            JLabel label = new JLabel(labelText);
            label.setFont(new Font("Segoe UI", Font.BOLD, 12));
            label.setForeground(new Color(125, 132, 154));
            valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 38));
            valueLabel.setForeground(color);
            card.add(label, BorderLayout.NORTH);
            card.add(valueLabel, BorderLayout.CENTER);
            return card;
        }

        private JPanel createPatientsPanel() {
            JPanel panel = pagePanel("Patient Records");

            JPanel top = new JPanel(new BorderLayout());
            top.setOpaque(false);
            top.add(pageTitle("Patient Records"), BorderLayout.WEST);
            JTextField search = new JTextField();
            styleTextField(search);
            search.setPreferredSize(new Dimension(260, 40));
            JButton searchButton = primaryButton("Search");
            JButton clearButton = secondaryButton("Clear");
            JPanel searchRow = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));
            searchRow.setOpaque(false);
            searchRow.add(search);
            searchRow.add(searchButton);
            searchRow.add(clearButton);
            top.add(searchRow, BorderLayout.EAST);
            panel.add(top);
            panel.add(Box.createVerticalStrut(14));

            JTextField id = new JTextField();
            JTextField name = new JTextField();
            JTextField age = new JTextField();
            JComboBox<String> gender = new JComboBox<>(new String[]{"Male", "Female", "Other"});
            JTextField phone = new JTextField();
            JTextField address = new JTextField();
            JComboBox<String> blood = new JComboBox<>(new String[]{"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"});
            JTextField condition = new JTextField();

            JPanel form = new JPanel(new GridLayout(2, 4, 12, 12));
            form.setOpaque(false);
            form.setMaximumSize(new Dimension(Integer.MAX_VALUE, 140));
            form.add(labeledField("Patient ID", id));
            form.add(labeledField("Patient Name", name));
            form.add(labeledField("Age", age));
            form.add(labeledCombo("Gender", gender));
            form.add(labeledField("Phone Number", phone));
            form.add(labeledField("Address", address));
            form.add(labeledCombo("Blood Group", blood));
            form.add(labeledField("Disease / Condition", condition));
            panel.add(form);
            panel.add(Box.createVerticalStrut(10));

            JPanel actions = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));
            actions.setOpaque(false);
            JButton register = primaryButton("Register");
            JButton update = secondaryButton("Update");
            JButton delete = dangerButton("Delete");
            JButton clear = secondaryButton("Clear Form");
            actions.add(register);
            actions.add(update);
            actions.add(delete);
            actions.add(clear);
            panel.add(actions);
            panel.add(Box.createVerticalStrut(10));

            styleTable(patientTable);
            JScrollPane scroll = new JScrollPane(patientTable);
            scroll.setBorder(BorderFactory.createLineBorder(new Color(225, 230, 242)));
            scroll.getViewport().setBackground(Color.WHITE);
            panel.add(scroll);

            register.addActionListener(e -> {
                String pid = id.getText().trim();
                if (pid.isEmpty() || name.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Patient ID and Name are required.",
                            "Validation", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                if (findPatient(pid) != null) {
                    JOptionPane.showMessageDialog(this, "Patient ID already exists.",
                            "Duplicate ID", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                patients.add(new Patient(pid, name.getText().trim(), age.getText().trim(),
                        gender.getSelectedItem().toString(), phone.getText().trim(),
                        address.getText().trim(), blood.getSelectedItem().toString(),
                        condition.getText().trim()));
                refreshPatientTable();
                clearPatientFields(id, name, age, phone, address, condition);
                updateStats();
            });

            update.addActionListener(e -> {
                int row = patientTable.getSelectedRow();
                if (row < 0) {
                    JOptionPane.showMessageDialog(this, "Select a patient row to update.",
                            "No Selection", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                String pid = patientModel.getValueAt(row, 0).toString();
                Patient patient = findPatient(pid);
                if (patient == null) return;
                patient.name = name.getText().trim();
                patient.age = age.getText().trim();
                patient.gender = gender.getSelectedItem().toString();
                patient.phone = phone.getText().trim();
                patient.address = address.getText().trim();
                patient.bloodGroup = blood.getSelectedItem().toString();
                patient.condition = condition.getText().trim();
                refreshPatientTable();
                updateStats();
            });

            delete.addActionListener(e -> {
                int row = patientTable.getSelectedRow();
                if (row < 0) {
                    JOptionPane.showMessageDialog(this, "Select a patient row to delete.",
                            "No Selection", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int confirm = JOptionPane.showConfirmDialog(this,
                        "Delete selected patient record?", "Confirm Delete",
                        JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    patients.removeIf(p -> p.id.equals(patientModel.getValueAt(row, 0).toString()));
                    refreshPatientTable();
                    clearPatientFields(id, name, age, phone, address, condition);
                    updateStats();
                }
            });

            clear.addActionListener(e ->
                    clearPatientFields(id, name, age, phone, address, condition));

            searchButton.addActionListener(e -> {
                String text = search.getText().trim().toLowerCase();
                refreshPatientTable(text);
            });
            clearButton.addActionListener(e -> {
                search.setText("");
                refreshPatientTable();
            });
            search.addActionListener(e -> searchButton.doClick());

            patientTable.addMouseListener(new MouseAdapter() {
                @Override public void mouseClicked(MouseEvent e) {
                    int row = patientTable.getSelectedRow();
                    if (row < 0) return;
                    Patient patient = findPatient(patientModel.getValueAt(row, 0).toString());
                    if (patient == null) return;
                    id.setText(patient.id);
                    name.setText(patient.name);
                    age.setText(patient.age);
                    gender.setSelectedItem(patient.gender);
                    phone.setText(patient.phone);
                    address.setText(patient.address);
                    blood.setSelectedItem(patient.bloodGroup);
                    condition.setText(patient.condition);
                }
            });
            return panel;
        }

        private JPanel createDoctorsPanel() {
            JPanel panel = pagePanel("Doctor Details");
            JPanel top = new JPanel(new BorderLayout());
            top.setOpaque(false);
            top.add(pageTitle("Doctor Details"), BorderLayout.WEST);
            panel.add(top);
            panel.add(Box.createVerticalStrut(14));

            JTextField id = new JTextField();
            JTextField name = new JTextField();
            JTextField specialty = new JTextField();
            JTextField phone = new JTextField();
            JTextField email = new JTextField();
            JPanel form = new JPanel(new GridLayout(1, 5, 12, 12));
            form.setOpaque(false);
            form.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));
            form.add(labeledField("Doctor ID", id));
            form.add(labeledField("Name", name));
            form.add(labeledField("Specialty", specialty));
            form.add(labeledField("Phone", phone));
            form.add(labeledField("Email", email));
            panel.add(form);
            panel.add(Box.createVerticalStrut(10));

            JPanel actions = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));
            actions.setOpaque(false);
            JButton add = primaryButton("Add Doctor");
            JButton update = secondaryButton("Update");
            JButton delete = dangerButton("Delete");
            JButton clear = secondaryButton("Clear");
            actions.add(add);
            actions.add(update);
            actions.add(delete);
            actions.add(clear);
            panel.add(actions);
            panel.add(Box.createVerticalStrut(10));

            styleTable(doctorTable);
            JScrollPane scroll = new JScrollPane(doctorTable);
            scroll.setBorder(BorderFactory.createLineBorder(new Color(225, 230, 242)));
            panel.add(scroll);

            add.addActionListener(e -> {
                if (id.getText().trim().isEmpty() || name.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Doctor ID and Name are required.");
                    return;
                }
                if (findDoctor(id.getText().trim()) != null) {
                    JOptionPane.showMessageDialog(this, "Doctor ID already exists.");
                    return;
                }
                doctors.add(new Doctor(id.getText().trim(), name.getText().trim(),
                        specialty.getText().trim(), phone.getText().trim(), email.getText().trim()));
                refreshDoctorTable();
                clearDoctorFields(id, name, specialty, phone, email);
                updateStats();
            });
            update.addActionListener(e -> {
                int row = doctorTable.getSelectedRow();
                if (row < 0) {
                    JOptionPane.showMessageDialog(this, "Select a doctor row to update.");
                    return;
                }
                Doctor doctor = findDoctor(doctorModel.getValueAt(row, 0).toString());
                if (doctor == null) return;
                doctor.name = name.getText().trim();
                doctor.specialty = specialty.getText().trim();
                doctor.phone = phone.getText().trim();
                doctor.email = email.getText().trim();
                refreshDoctorTable();
                updateStats();
            });
            delete.addActionListener(e -> {
                int row = doctorTable.getSelectedRow();
                if (row < 0) {
                    JOptionPane.showMessageDialog(this, "Select a doctor row to delete.");
                    return;
                }
                if (JOptionPane.showConfirmDialog(this, "Delete selected doctor?",
                        "Confirm Delete", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                    doctors.removeIf(d -> d.id.equals(doctorModel.getValueAt(row, 0).toString()));
                    refreshDoctorTable();
                    clearDoctorFields(id, name, specialty, phone, email);
                    updateStats();
                }
            });
            clear.addActionListener(e -> clearDoctorFields(id, name, specialty, phone, email));
            doctorTable.addMouseListener(new MouseAdapter() {
                @Override public void mouseClicked(MouseEvent e) {
                    int row = doctorTable.getSelectedRow();
                    if (row < 0) return;
                    Doctor doctor = findDoctor(doctorModel.getValueAt(row, 0).toString());
                    if (doctor == null) return;
                    id.setText(doctor.id);
                    name.setText(doctor.name);
                    specialty.setText(doctor.specialty);
                    phone.setText(doctor.phone);
                    email.setText(doctor.email);
                }
            });
            return panel;
        }

        private JPanel createAppointmentsPanel() {
            JPanel panel = pagePanel("Appointments");
            JPanel top = new JPanel(new BorderLayout());
            top.setOpaque(false);
            top.add(pageTitle("Appointment Management"), BorderLayout.WEST);
            panel.add(top);
            panel.add(Box.createVerticalStrut(14));

            JTextField id = new JTextField();
            JComboBox<String> patient = new JComboBox<>();
            JComboBox<String> doctor = new JComboBox<>();
            JTextField date = new JTextField();
            JTextField time = new JTextField();
            JComboBox<String> status = new JComboBox<>(new String[]{
                    "Scheduled", "Completed", "Cancelled"});

            Runnable refreshSelectors = () -> {
                patient.removeAllItems();
                doctor.removeAllItems();
                for (Patient p : patients) patient.addItem(p.id + " - " + p.name);
                for (Doctor d : doctors) doctor.addItem(d.id + " - " + d.name);
            };
            refreshSelectors.run();

            JPanel form = new JPanel(new GridLayout(1, 6, 10, 10));
            form.setOpaque(false);
            form.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));
            form.add(labeledField("Appointment ID", id));
            form.add(labeledCombo("Patient", patient));
            form.add(labeledCombo("Doctor", doctor));
            form.add(labeledField("Date (YYYY-MM-DD)", date));
            form.add(labeledField("Time", time));
            form.add(labeledCombo("Status", status));
            panel.add(form);
            panel.add(Box.createVerticalStrut(10));

            JPanel actions = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));
            actions.setOpaque(false);
            JButton schedule = primaryButton("Schedule");
            JButton update = secondaryButton("Update");
            JButton delete = dangerButton("Delete");
            JButton clear = secondaryButton("Clear");
            actions.add(schedule);
            actions.add(update);
            actions.add(delete);
            actions.add(clear);
            panel.add(actions);
            panel.add(Box.createVerticalStrut(10));

            styleTable(appointmentTable);
            JScrollPane scroll = new JScrollPane(appointmentTable);
            scroll.setBorder(BorderFactory.createLineBorder(new Color(225, 230, 242)));
            panel.add(scroll);

            schedule.addActionListener(e -> {
                if (id.getText().trim().isEmpty() || patient.getSelectedItem() == null
                        || doctor.getSelectedItem() == null || date.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Complete the appointment details.");
                    return;
                }
                if (findAppointment(id.getText().trim()) != null) {
                    JOptionPane.showMessageDialog(this, "Appointment ID already exists.");
                    return;
                }
                String[] patientParts = patient.getSelectedItem().toString().split(" - ", 2);
                String[] doctorParts = doctor.getSelectedItem().toString().split(" - ", 2);
                appointments.add(new Appointment(id.getText().trim(),
                        patientParts[0], patientParts.length > 1 ? patientParts[1] : "",
                        doctorParts[0], doctorParts.length > 1 ? doctorParts[1] : "",
                        date.getText().trim(), time.getText().trim(),
                        status.getSelectedItem().toString()));
                refreshAppointmentTable();
                clearAppointmentFields(id, date, time);
                refreshSelectors.run();
                updateStats();
            });
            update.addActionListener(e -> {
                int row = appointmentTable.getSelectedRow();
                if (row < 0) {
                    JOptionPane.showMessageDialog(this, "Select an appointment row to update.");
                    return;
                }
                Appointment appointment =
                        findAppointment(appointmentModel.getValueAt(row, 0).toString());
                if (appointment == null) return;
                if (patient.getSelectedItem() != null) {
                    String[] pp = patient.getSelectedItem().toString().split(" - ", 2);
                    appointment.patientId = pp[0];
                    appointment.patientName = pp.length > 1 ? pp[1] : "";
                }
                if (doctor.getSelectedItem() != null) {
                    String[] dp = doctor.getSelectedItem().toString().split(" - ", 2);
                    appointment.doctorId = dp[0];
                    appointment.doctorName = dp.length > 1 ? dp[1] : "";
                }
                appointment.date = date.getText().trim();
                appointment.time = time.getText().trim();
                appointment.status = status.getSelectedItem().toString();
                refreshAppointmentTable();
                updateStats();
            });
            delete.addActionListener(e -> {
                int row = appointmentTable.getSelectedRow();
                if (row < 0) {
                    JOptionPane.showMessageDialog(this, "Select an appointment row to delete.");
                    return;
                }
                if (JOptionPane.showConfirmDialog(this, "Delete selected appointment?",
                        "Confirm Delete", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                    appointments.removeIf(a ->
                            a.id.equals(appointmentModel.getValueAt(row, 0).toString()));
                    refreshAppointmentTable();
                    clearAppointmentFields(id, date, time);
                    updateStats();
                }
            });
            clear.addActionListener(e -> clearAppointmentFields(id, date, time));
            appointmentTable.addMouseListener(new MouseAdapter() {
                @Override public void mouseClicked(MouseEvent e) {
                    int row = appointmentTable.getSelectedRow();
                    if (row < 0) return;
                    Appointment appointment =
                            findAppointment(appointmentModel.getValueAt(row, 0).toString());
                    if (appointment == null) return;
                    id.setText(appointment.id);
                    selectComboItem(patient, appointment.patientId);
                    selectComboItem(doctor, appointment.doctorId);
                    date.setText(appointment.date);
                    time.setText(appointment.time);
                    status.setSelectedItem(appointment.status);
                }
            });
            return panel;
        }

        private JPanel createAboutPanel() {
            JPanel panel = pagePanel("About");
            panel.add(pageTitle("About This System"));
            panel.add(Box.createVerticalStrut(20));

            JPanel card = new JPanel();
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
            card.setBackground(Color.WHITE);
            card.setBorder(new EmptyBorder(28, 30, 28, 30));
            JLabel title = new JLabel("Hospital Record Management System");
            title.setFont(new Font("Segoe UI", Font.BOLD, 22));
            title.setForeground(new Color(48, 55, 116));
            JLabel version = new JLabel("Version 1.0");
            version.setFont(new Font("Segoe UI", Font.BOLD, 13));
            version.setForeground(new Color(108, 91, 180));
            JTextArea details = new JTextArea(
                    "A modern desktop application for organizing patient, doctor and "
                    + "appointment information.\n\n"
                    + "Built with Java Swing and standard Java libraries.\n"
                    + "Login credentials: admin / admin123");
            details.setEditable(false);
            details.setOpaque(false);
            details.setFont(new Font("Segoe UI", Font.PLAIN, 15));
            details.setForeground(new Color(105, 114, 140));
            card.add(title);
            card.add(Box.createVerticalStrut(8));
            card.add(version);
            card.add(Box.createVerticalStrut(18));
            card.add(details);
            panel.add(card);
            return panel;
        }

        private JPanel pagePanel(String title) {
            JPanel panel = new JPanel();
            panel.setName(title);
            panel.setBorder(new EmptyBorder(28, 30, 28, 30));
            panel.setBackground(new Color(244, 247, 252));
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            return panel;
        }

        private JLabel pageTitle(String text) {
            JLabel label = new JLabel(text);
            label.setFont(new Font("Segoe UI", Font.BOLD, 26));
            label.setForeground(new Color(42, 49, 82));
            return label;
        }

        private JPanel labeledField(String labelText, JTextField field) {
            styleTextField(field);
            JPanel panel = new JPanel();
            panel.setOpaque(false);
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            JLabel label = new JLabel(labelText);
            label.setFont(new Font("Segoe UI", Font.BOLD, 11));
            label.setForeground(new Color(105, 114, 140));
            panel.add(label);
            panel.add(Box.createVerticalStrut(5));
            panel.add(field);
            return panel;
        }

        private JPanel labeledCombo(String labelText, JComboBox<?> combo) {
            styleCombo(combo);
            JPanel panel = new JPanel();
            panel.setOpaque(false);
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            JLabel label = new JLabel(labelText);
            label.setFont(new Font("Segoe UI", Font.BOLD, 11));
            label.setForeground(new Color(105, 114, 140));
            panel.add(label);
            panel.add(Box.createVerticalStrut(5));
            panel.add(combo);
            return panel;
        }

        private void refreshPatientTable() {
            refreshPatientTable(null);
        }

        private void refreshPatientTable(String filter) {
            patientModel.setRowCount(0);
            for (Patient patient : patients) {
                if (filter != null && !patient.id.toLowerCase().contains(filter)
                        && !patient.name.toLowerCase().contains(filter)) continue;
                patientModel.addRow(new Object[]{patient.id, patient.name, patient.age,
                        patient.gender, patient.phone, patient.address,
                        patient.bloodGroup, patient.condition});
            }
        }

        private void refreshDoctorTable() {
            doctorModel.setRowCount(0);
            for (Doctor doctor : doctors) {
                doctorModel.addRow(new Object[]{doctor.id, doctor.name, doctor.specialty,
                        doctor.phone, doctor.email});
            }
        }

        private void refreshAppointmentTable() {
            appointmentModel.setRowCount(0);
            for (Appointment appointment : appointments) {
                appointmentModel.addRow(new Object[]{appointment.id, appointment.patientId,
                        appointment.patientName, appointment.doctorId, appointment.doctorName,
                        appointment.date, appointment.time, appointment.status});
            }
        }

        private Patient findPatient(String id) {
            for (Patient patient : patients) {
                if (patient.id.equalsIgnoreCase(id)) return patient;
            }
            return null;
        }

        private Doctor findDoctor(String id) {
            for (Doctor doctor : doctors) {
                if (doctor.id.equalsIgnoreCase(id)) return doctor;
            }
            return null;
        }

        private Appointment findAppointment(String id) {
            for (Appointment appointment : appointments) {
                if (appointment.id.equalsIgnoreCase(id)) return appointment;
            }
            return null;
        }

        private void updateStats() {
            patientStat.setText(String.valueOf(patients.size()));
            doctorStat.setText(String.valueOf(doctors.size()));
            appointmentStat.setText(String.valueOf(appointments.size()));
        }

        private void clearPatientFields(JTextField id, JTextField name, JTextField age,
                                        JTextField phone, JTextField address,
                                        JTextField condition) {
            id.setText("");
            name.setText("");
            age.setText("");
            phone.setText("");
            address.setText("");
            condition.setText("");
        }

        private void clearDoctorFields(JTextField id, JTextField name, JTextField specialty,
                                       JTextField phone, JTextField email) {
            id.setText("");
            name.setText("");
            specialty.setText("");
            phone.setText("");
            email.setText("");
        }

        private void clearAppointmentFields(JTextField id, JTextField date, JTextField time) {
            id.setText("");
            date.setText("");
            time.setText("");
        }

        private void selectComboItem(JComboBox<String> combo, String id) {
            for (int i = 0; i < combo.getItemCount(); i++) {
                if (combo.getItemAt(i).startsWith(id + " - ")) {
                    combo.setSelectedIndex(i);
                    return;
                }
            }
        }
    }

    static void styleTextField(JTextField field) {
        field.setPreferredSize(new Dimension(160, 38));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 216, 232)),
                new EmptyBorder(6, 10, 6, 10)));
        field.setBackground(Color.WHITE);
    }

    static void styleCombo(JComboBox<?> combo) {
        combo.setPreferredSize(new Dimension(160, 38));
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        combo.setBackground(Color.WHITE);
        combo.setBorder(BorderFactory.createLineBorder(new Color(210, 216, 232)));
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(javax.swing.JList<?> list,
                    Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setBorder(new EmptyBorder(6, 8, 6, 8));
                return this;
            }
        });
    }

    static JButton primaryButton(String text) {
        JButton button = new JButton(text);
        styleButton(button, new Color(91, 102, 210), Color.WHITE);
        return button;
    }

    static JButton secondaryButton(String text) {
        JButton button = new JButton(text);
        styleButton(button, new Color(235, 238, 250), new Color(70, 78, 130));
        return button;
    }

    static JButton dangerButton(String text) {
        JButton button = new JButton(text);
        styleButton(button, new Color(230, 100, 112), Color.WHITE);
        return button;
    }

    static void styleSecondaryButton(JButton button) {
        styleButton(button, new Color(66, 74, 145), Color.WHITE);
    }

    static void styleButton(JButton button, Color background, Color foreground) {
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setPreferredSize(new Dimension(120, 38));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
    }

    static void styleTable(JTable table) {
        table.setRowHeight(36);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setGridColor(new Color(230, 234, 244));
        table.setSelectionBackground(new Color(225, 228, 255));
        table.setSelectionForeground(new Color(42, 49, 82));
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(0, 1));

        JTableHeader header = table.getTableHeader();
        header.setReorderingAllowed(false);
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setForeground(new Color(82, 91, 120));
        header.setBackground(new Color(239, 242, 250));
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 40));

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(center);
        }
    }
}
