package BDIS_Server.Service;

import BDIS_Server.Configuration.DatabaseConnection;
import BDIS_Server.Model.Donor;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class DonorServiceImpl implements DonorService {

    @Override
    public Donor create(Donor donor) {
        Donor result = null;
        Connection connection = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "INSERT INTO donor(name, mobile, email, blood_group, city, last_donated_date, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            stmt.setString(1, donor.getName());
            stmt.setString(2, donor.getMobile());
            stmt.setString(3, donor.getEmail());
            stmt.setString(4, donor.getBloodGroup());
            stmt.setString(5, donor.getCity());
            stmt.setDate(6, donor.getLastDonatedDate() != null ? new java.sql.Date(donor.getLastDonatedDate().getTime()) : null);
            stmt.setBoolean(7, donor.getStatus() != null ? donor.getStatus() : true);

            int res = stmt.executeUpdate();
            if (res > 0) {
                ResultSet generatedKeys = stmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    donor.setId(generatedKeys.getInt(1));
                }
                result = donor;
                System.out.println("✅ Donor created successfully with ID: " + donor.getId());
            }

        } catch (Exception e) {
            System.err.println("❌ Failed to create donor: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return result;
    }

    @Override
    public Donor update(Donor donor) {
        Donor result = null;
        Connection connection = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "UPDATE donor SET name = ?, mobile = ?, email = ?, blood_group = ?, city = ?, last_donated_date = ?, status = ? WHERE id = ?";
            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, donor.getName());
            stmt.setString(2, donor.getMobile());
            stmt.setString(3, donor.getEmail());
            stmt.setString(4, donor.getBloodGroup());
            stmt.setString(5, donor.getCity());
            stmt.setDate(6, donor.getLastDonatedDate() != null ? new java.sql.Date(donor.getLastDonatedDate().getTime()) : null);
            stmt.setBoolean(7, donor.getStatus());
            stmt.setInt(8, donor.getId());

            int res = stmt.executeUpdate();
            if (res > 0) {
                result = donor;
                System.out.println("✅ Donor updated successfully with ID: " + donor.getId());
            } else {
                System.out.println("⚠️ No donor found with ID: " + donor.getId());
            }

        } catch (Exception e) {
            System.err.println("❌ Failed to update donor: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return result;
    }

    @Override
    public Donor delete(Integer id) {
        Donor result = null;
        Connection connection = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "DELETE FROM donor WHERE id = ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);

            int res = stmt.executeUpdate();
            if (res > 0) {
                result = new Donor();
                System.out.println("🗑️ Donor deleted successfully with ID: " + id);
            } else {
                System.out.println("⚠️ No donor found to delete with ID: " + id);
            }

        } catch (Exception e) {
            System.err.println("❌ Failed to delete donor: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return result;
    }

    @Override
    public Donor getById(Integer id) {
        Donor donor = null;
        Connection connection = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM donor WHERE id = ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);

            ResultSet res = stmt.executeQuery();
            if (res.next()) {
                donor = extractDonorFromResultSet(res);
                System.out.println("📥 Donor retrieved successfully with ID: " + id);
            } else {
                System.out.println("⚠️ Donor not found with ID: " + id);
            }

        } catch (Exception e) {
            System.err.println("❌ Failed to fetch donor: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return donor;
    }

    @Override
    public List<Donor> getAll() {
        List<Donor> donors = new ArrayList<>();
        Connection connection = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM donor";
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet res = stmt.executeQuery();

            while (res.next()) {
                Donor donor = extractDonorFromResultSet(res);
                donors.add(donor);
            }

            System.out.println("📋 All donors retrieved successfully. Total: " + donors.size());

        } catch (Exception e) {
            System.err.println("❌ Failed to fetch all donors: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return donors;
    }

    private Donor extractDonorFromResultSet(ResultSet res) throws SQLException {
        Donor donor = new Donor();
        donor.setId(res.getInt("id"));
        donor.setName(res.getString("name"));
        donor.setMobile(res.getString("mobile"));
        donor.setEmail(res.getString("email"));
        donor.setBloodGroup(res.getString("blood_group"));
        donor.setCity(res.getString("city"));
        Date date = res.getDate("last_donated_date");
        donor.setLastDonatedDate(date);
        donor.setStatus(res.getBoolean("status"));
        return donor;
    }
}
