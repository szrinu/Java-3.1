import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class EmployeeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String id = request.getParameter("id");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/company", "root", "password");

            Statement st = con.createStatement();
            ResultSet rs;
            if (id != null) {
                rs = st.executeQuery("SELECT * FROM employees WHERE id=" + id);
            } else {
                rs = st.executeQuery("SELECT * FROM employees");
            }

            out.println("<h2>Employee Records</h2>");
            while (rs.next()) {
                out.println(rs.getInt("id") + " - " +
                            rs.getString("name") + " - " +
                            rs.getDouble("salary") + "<br>");
            }
            con.close();
        } catch (Exception e) {
            out.println(e);
        }
    }
}
