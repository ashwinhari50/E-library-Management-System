package code;
import java.sql.*;
import java.util.ArrayList;
public class BookDAO {

	public static int addBookWithID(int id, String title, String author, String filePath) {
	    int status = 0;
	    try (Connection con = DBConnection.getConnection()) {
	        String sql = "INSERT INTO books(id, title, author, available, file_path) VALUES(?, ?, ?, true, ?)";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, id);
	        ps.setString(2, title);
	        ps.setString(3, author);
	        ps.setString(4, filePath);
	        status = ps.executeUpdate();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return status;
	}
	public static int deleteBookByName(String title) {
	    int status = 0;
	    try (Connection con = DBConnection.getConnection()) { // use your correct DB connection
	        String sql = "DELETE FROM books WHERE title=?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, title);
	        status = ps.executeUpdate();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return status;
	}
	public static int getBookCount() {
        int count = 0;
        try (Connection con = DBConnection.getConnection()) {
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM books");
            if (rs.next()) count = rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }
	public static void reorderBookIDs() {
	    try (Connection con = DBConnection.getConnection()) {
	        Statement stmt = con.createStatement();

	        // Reset IDs to consecutive numbers
	        stmt.executeUpdate("SET @count = 0");
	        stmt.executeUpdate("UPDATE books SET id = @count:= @count + 1 ORDER BY id");

	        // Reset auto-increment to next available ID
	        stmt.executeUpdate("ALTER TABLE books AUTO_INCREMENT = 1");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	public static int deleteBookByFileName(String fileName) {
	    int status = 0;
	    try (Connection con = DBConnection.getConnection()) {
	        String sql = "DELETE FROM books WHERE file_path LIKE ?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        // Use %filename% to match the file name at the end of the path
	        ps.setString(1, "%" + fileName);
	        status = ps.executeUpdate();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return status;
	}


	public static void resetBookID() {
        try (Connection con = DBConnection.getConnection()) {
            Statement stmt = con.createStatement();
            stmt.executeUpdate("ALTER TABLE books AUTO_INCREMENT = 1");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}