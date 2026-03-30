package portal;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/delete")
public class AdminDeleteServlet extends HttpServlet {

protected void doGet(HttpServletRequest req,HttpServletResponse res)
throws ServletException,IOException {

try{

int sid=Integer.parseInt(req.getParameter("sid"));

Connection con=DBConnection.getConn();

PreparedStatement ps=con.prepareStatement(
"delete from users where sid=?");

ps.setInt(1,sid);

ps.executeUpdate();

res.sendRedirect("admin");

}catch(Exception e){
res.sendRedirect("error.html");
}
}
}