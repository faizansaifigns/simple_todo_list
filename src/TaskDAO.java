import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class TaskDAO {
    public void addTask(Task task) {
        String sql = "INSERT INTO tasks (title, description) VALUES (?, ?)";
        try (Connection con = DBConection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, task.getTitle());
            ps.setString(2, task.getDescription());
            ps.executeUpdate();
            System.out.println("Task added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    //Views Tasks
    public void viewTasks() {
        String sql = "Select * from tasks";
        try (Connection con = DBConection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(rs.getInt("id") + "|" +
                        rs.getString("title" + "|"
                                + rs.getString("status")));

            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Delete Task
    public void deleteTask(int id) {
        String sql = "Delete From tasks Where id=?";
        try (Connection con = DBConection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Task deleted successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //marks as completed
    public void markAsCompleted(int id) {
        String sql = "Update tasks Set ststus ='COMPLETED' Where id =?";
        try (Connection con = DBConection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Task marked as completed!");
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}


