import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class AttendanceServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        String sid = request.getParameter("sid");
        String status = request.getParameter("status");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school", "root", "password");
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO attendance(student_id, status) VALUES (?, ?)");
            ps.setString(1, sid);
            ps.setString(2, status);
            ps.executeUpdate();

            response.getWriter().println("<h3>Attendance Submitted!</h3>");
            con.close();
        } catch (Exception e) {
            response.getWriter().println(e);
        }
    }
}
