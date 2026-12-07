package DATA;

import java.sql.*;
import java.util.LinkedList;
import LOGIC.Singleton.DatabaseConnection;

public class CustomerDAO {

    private Connection conn() {
        return DatabaseConnection.getInstance().getConnection();
    }

    public LinkedList<Customer> getAllCustomers() {
        LinkedList<Customer> list = new LinkedList<>();
        String sql = "SELECT * FROM customers ORDER BY id";

        try (PreparedStatement ps = conn().prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Customer c = mapCustomer(rs);
                c.setMembership(getMembershipByCustomerId(rs.getInt("id")));
                list.add(c);
            }
        } catch (SQLException e) {
            System.err.println("[DAO] getAllCustomers: " + e.getMessage());
        }
        return list;
    }

    public Customer getCustomerByDNI(String dni) {
        String sql = "SELECT * FROM customers WHERE dni = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Customer c = mapCustomer(rs);
                    c.setMembership(getMembershipByCustomerId(rs.getInt("id")));
                    return c;
                }
            }
        } catch (SQLException e) {
            System.err.println("[DAO] getCustomerByDNI: " + e.getMessage());
        }
        return null;
    }

    public int insertCustomer(Customer c) {
        String sql = "INSERT INTO customers (name, last_name, dni, phone_number) VALUES (?,?,?,?)";
        try (PreparedStatement ps = conn().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, c.getName());
            ps.setString(2, c.getLastName());
            ps.setString(3, c.getDNI());
            ps.setString(4, c.getPhoneNumber());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("[DAO] insertCustomer: " + e.getMessage());
        }
        return -1;
    }

    public boolean updateCustomer(String originalDNI, Customer c) {
        String sql = "UPDATE customers SET name=?, last_name=?, dni=?, phone_number=? WHERE dni=?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, c.getName());
            ps.setString(2, c.getLastName());
            ps.setString(3, c.getDNI());
            ps.setString(4, c.getPhoneNumber());
            ps.setString(5, originalDNI);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[DAO] updateCustomer: " + e.getMessage());
        }
        return false;
    }

    public boolean deleteCustomerByDNI(String dni) {
        String sql = "DELETE FROM customers WHERE dni = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, dni);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[DAO] deleteCustomerByDNI: " + e.getMessage());
        }
        return false;
    }

    public boolean dniExists(String dni) {
        String sql = "SELECT 1 FROM customers WHERE dni = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.err.println("[DAO] dniExists: " + e.getMessage());
        }
        return false;
    }

    public boolean phoneExists(String phone) {
        String sql = "SELECT 1 FROM customers WHERE phone_number = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, phone);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.err.println("[DAO] phoneExists: " + e.getMessage());
        }
        return false;
    }

    public Membership getMembershipByCustomerId(int customerId) {
        String sql = "SELECT * FROM memberships WHERE customer_id = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Membership m = mapMembership(rs);
                    m.setPaymentData(getPaymentByMembershipId(rs.getInt("id")));
                    return m;
                }
            }
        } catch (SQLException e) {
            System.err.println("[DAO] getMembershipByCustomerId: " + e.getMessage());
        }
        return null;
    }

    public boolean saveMembership(String customerDNI, Membership m) {
        int customerId = getCustomerIdByDNI(customerDNI);
        if (customerId == -1) {
            return false;
        }

        deleteMembershipByCustomerId(customerId);

        String sql = "INSERT INTO memberships (customer_id, type, start_date, duration_days, cost, extras) "
                + "VALUES (?,?,?,?,?,?)";
        try (PreparedStatement ps = conn().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, customerId);
            ps.setString(2, m.getType());
            ps.setObject(3, m.getStartDate());
            ps.setInt(4, m.getDurationDays());
            ps.setDouble(5, m.getCost());
            ps.setString(6, m.getExtras() != null ? m.getExtras() : "Ninguno");
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int membershipId = keys.getInt(1);
                    if (m.getPaymentData() != null) {
                        return savePayment(membershipId, m.getPaymentData());
                    }
                    return true;
                }
            }
        } catch (SQLException e) {
            System.err.println("[DAO] saveMembership: " + e.getMessage());
        }
        return false;
    }

    private boolean deleteMembershipByCustomerId(int customerId) {
        String sql = "DELETE FROM memberships WHERE customer_id = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, customerId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("[DAO] deleteMembershipByCustomerId: " + e.getMessage());
        }
        return false;
    }

    public Payment getPaymentByMembershipId(int membershipId) {
        String sql = "SELECT * FROM payments WHERE membership_id = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, membershipId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapPayment(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("[DAO] getPaymentByMembershipId: " + e.getMessage());
        }
        return null;
    }

    private boolean savePayment(int membershipId, Payment p) {
        String sql = "INSERT INTO payments (membership_id, amount, payment_method, status) VALUES (?,?,?,?)";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, membershipId);
            ps.setDouble(2, p.getAmount());
            ps.setString(3, p.getPaymentMethod());
            ps.setString(4, p.getStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[DAO] savePayment: " + e.getMessage());
        }
        return false;
    }

    public double calculateTotalGenerated() {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM payments WHERE status = 'Paid'";
        try (PreparedStatement ps = conn().prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            System.err.println("[DAO] calculateTotalGenerated: " + e.getMessage());
        }
        return 0;
    }

    private Customer mapCustomer(ResultSet rs) throws SQLException {
        Customer c = new Customer();
        c.setName(rs.getString("name"));
        c.setLastName(rs.getString("last_name"));
        c.setDNI(rs.getString("dni"));
        c.setPhoneNumber(rs.getString("phone_number"));
        return c;
    }

    private Membership mapMembership(ResultSet rs) throws SQLException {
        Membership m = new Membership();
        m.setType(rs.getString("type"));
        m.setStartDate(rs.getDate("start_date").toLocalDate());
        m.setDurationDays(rs.getInt("duration_days"));
        m.setCost(rs.getDouble("cost"));
        String extras = rs.getString("extras");
        m.setExtras(extras == null ? "Ninguno" : extras);
        return m;
    }

    private Payment mapPayment(ResultSet rs) throws SQLException {
        Payment p = new Payment();
        p.setAmount(rs.getDouble("amount"));
        p.setPaymentMethod(rs.getString("payment_method"));
        p.setStatus(rs.getString("status"));
        return p;
    }

    private int getCustomerIdByDNI(String dni) {
        String sql = "SELECT id FROM customers WHERE dni = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        } catch (SQLException e) {
            System.err.println("[DAO] getCustomerIdByDNI: " + e.getMessage());
        }
        return -1;
    }
}