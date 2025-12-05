package dao;

import model.Employee;
import util.JDBCUtil;

import java.sql.*;
import java.util.ArrayList;

public class EmployeeDAO {

    public void insert(Employee e) {
        try (Connection conn = JDBCUtil.getConnection()) {
            String sql = "INSERT INTO employee (id, name, branch, base_salary) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, e.getId());
            ps.setString(2, e.getName());
            ps.setString(3, e.getBranch());
            ps.setDouble(4, e.getBaseSalary());

            ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void update(Employee e) {
        try (Connection conn = JDBCUtil.getConnection()) {
            String sql = "UPDATE employee SET name=?, branch=?, base_salary=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, e.getName());
            ps.setString(2, e.getBranch());
            ps.setDouble(3, e.getBaseSalary());
            ps.setString(4, e.getId());

            ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void delete(String id) {
        try (Connection conn = JDBCUtil.getConnection()) {
            String sql = "DELETE FROM employee WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, id);
            ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public ArrayList<Employee> getAll() {
        ArrayList<Employee> list = new ArrayList<>();

        try (Connection conn = JDBCUtil.getConnection()) {
            String sql = "SELECT * FROM employee";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                list.add(new Employee(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getString("branch"),
                        rs.getDouble("base_salary")
                ));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return list;
    }

    public boolean exists(String id) {
        try (Connection conn = JDBCUtil.getConnection()) {
            String sql = "SELECT 1 FROM employee WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }

}
