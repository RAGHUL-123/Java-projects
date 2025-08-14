import java.sql.*;

public class Properties {

    public static void addProperty(String title, String location, double price, String description, int userId) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO properties (title, location, price, description, added_by_user) VALUES (?, ?, ?, ?, ?)"
            );
            ps.setString(1, title);
            ps.setString(2, location);
            ps.setDouble(3, price);
            ps.setString(4, description);
            ps.setInt(5, userId);
            ps.executeUpdate();
            System.out.println("Property added successfully.");
        } catch (SQLException e) {
            System.out.println("Add Error: " + e.getMessage());
        }
    }

    public static void viewProperties() {
        try (Connection con = DBConnection.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM properties");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Title: " + rs.getString("title"));
                System.out.println("Location: " + rs.getString("location"));
                System.out.println("Price: ₹" + rs.getDouble("price"));
                System.out.println("Description: " + rs.getString("description"));
                System.out.println("-------------------------");
            }
        } catch (SQLException e) {
            System.out.println("View Error: " + e.getMessage());
        }
    }

    public static void deleteProperty(int propertyId, int userId) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM properties WHERE id = ? AND added_by_user = ?"
            );
            ps.setInt(1, propertyId);
            ps.setInt(2, userId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Property deleted successfully.");
            } else {
                System.out.println("You can only delete your own properties.");
            }
        } catch (SQLException e) {
            System.out.println("Delete Error: " + e.getMessage());
        }
    }
}
