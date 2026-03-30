package portal;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

protected void doPost(HttpServletRequest req,HttpServletResponse res)
throws ServletException,IOException {

try{

Connection con=DBConnection.getConn();

String email=req.getParameter("email");
String pass=req.getParameter("password");

PreparedStatement ps=con.prepareStatement(
"select * from users where email=? and password=?");

ps.setString(1,email);
ps.setString(2,pass);

ResultSet rs=ps.executeQuery();

if(rs.next())
{
String role=rs.getString("role");
int sid=rs.getInt("sid");

HttpSession session=req.getSession();
session.setAttribute("sid",sid);

if(role.equals("user"))
res.sendRedirect("view");
else
res.sendRedirect("admin");

}
else
{
res.sendRedirect("error.html");
}

}catch(Exception e){
res.sendRedirect("error.html");
}
}
}