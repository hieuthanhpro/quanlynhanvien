package view;

import dao.EmployeeDAO;
import model.Employee;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.ArrayList;

public class EmployeeFrame extends JFrame {

    private JTextField txtId, txtName, txtBranch, txtSalary;
    private JTable table;

    private EmployeeDAO dao = new EmployeeDAO();

    public EmployeeFrame() {

        setTitle("Quản lý Nhân Viên");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Thông tin nhân viên"));
        form.setBackground(new Color(245, 245, 245));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(14, 14, 14, 14);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtId = styledTextField();
        txtName = styledTextField();
        txtBranch = styledTextField();
        txtSalary = styledTextField();

        addFormItem(form, gbc, 0, "Mã NV:", txtId);
        addFormItem(form, gbc, 1, "Tên nhân viên:", txtName);
        addFormItem(form, gbc, 2, "Chi nhánh:", txtBranch);
        addFormItem(form, gbc, 3, "Lương cơ bản:", txtSalary);

        table = new JTable();
        styleTable();
        loadTable();

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(41, 128, 185), 2));

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, form, scrollPane);
        splitPane.setDividerLocation(350);
        splitPane.setResizeWeight(0);
        add(splitPane, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout());
        buttons.setBackground(new Color(240, 240, 240));

        JButton btnShow = createButton("Hiển thị", new Color(52, 152, 219));
        JButton btnAdd = createButton("Thêm", new Color(46, 204, 113));
        JButton btnUpdate = createButton("Cập nhật", new Color(241, 196, 15));
        JButton btnDelete = createButton("Xoá", new Color(231, 76, 60));
        JButton btnReset = createButton("Reset", new Color(52, 152, 219));

        buttons.add(btnShow);
        buttons.add(btnAdd);
        buttons.add(btnUpdate);
        buttons.add(btnDelete);
        buttons.add(btnReset);

        add(buttons, BorderLayout.SOUTH);

        btnShow.addActionListener(e -> loadTable());
        btnReset.addActionListener(e -> clearInput());
        btnAdd.addActionListener(e -> addEmployee());
        btnUpdate.addActionListener(e -> updateEmployee());
        btnDelete.addActionListener(e -> deleteEmployee());

        table.getSelectionModel().addListSelectionListener(e -> fillForm());
    }


    private JTextField styledTextField() {
        JTextField txt = new JTextField() {
            @Override
            public Insets getInsets() {
                return new Insets(10, 14, 10, 14);
            }
        };

        txt.setOpaque(true);
        txt.setBackground(Color.WHITE);
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txt.setPreferredSize(new Dimension(260, 40));
        return txt;
    }

    private JButton createButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(150, 45));
        return btn;
    }

    private void addFormItem(JPanel form, GridBagConstraints gbc, int y, String label, JTextField field) {
        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.weightx = 0;
        form.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        form.add(field, gbc);
    }

    private void styleTable() {
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 16));
        header.setBackground(new Color(41, 128, 185));
        header.setForeground(Color.WHITE);

        table.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        table.setRowHeight(32);
        table.setSelectionBackground(new Color(174, 214, 241));
    }

    private void addEmployee() {
        Employee e = readEmployee();
        if (e == null) return;

        if (dao.exists(e.getId())) {
            JOptionPane.showMessageDialog(this, "Mã nhân viên đã tồn tại!");
            return;
        }

        dao.insert(e);
        loadTable();
        clearInput();
        JOptionPane.showMessageDialog(this, "Thêm thành công!");
    }

    private void updateEmployee() {
        Employee e = readEmployee();
        if (e == null) return;

        dao.update(e);
        loadTable();
        JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
    }

    private void deleteEmployee() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Hãy chọn nhân viên muốn xoá!");
            return;
        }

        String id = table.getValueAt(row, 0).toString();
        dao.delete(id);
        loadTable();
        clearInput();
        JOptionPane.showMessageDialog(this, "Xoá thành công!");
    }

    private Employee readEmployee() {
        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String branch = txtBranch.getText().trim();
        String salaryText = txtSalary.getText().trim();

        if (id.isEmpty() || name.isEmpty() || branch.isEmpty() || salaryText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!");
            return null;
        }

        double salary;
        try {
            salary = Double.parseDouble(salaryText);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lương phải là số!");
            return null;
        }

        return new Employee(id, name, branch, salary);
    }

    private void fillForm() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            txtId.setText(table.getValueAt(row, 0).toString());
            txtName.setText(table.getValueAt(row, 1).toString());
            txtBranch.setText(table.getValueAt(row, 2).toString());
            txtSalary.setText(table.getValueAt(row, 3).toString());
        }
    }

    private void clearInput() {
        txtId.setText("");
        txtName.setText("");
        txtBranch.setText("");
        txtSalary.setText("");
    }

    private void loadTable() {
        ArrayList<Employee> list = dao.getAll();

        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"Mã NV", "Tên NV", "Chi nhánh", "Lương cơ bản"}, 0
        );

        for (Employee e : list) {
            model.addRow(new Object[]{
                    e.getId(),
                    e.getName(),
                    e.getBranch(),
                    String.format("%,.0f VNĐ", e.getBaseSalary())
            });

        }
        table.setModel(model);
    }
}
