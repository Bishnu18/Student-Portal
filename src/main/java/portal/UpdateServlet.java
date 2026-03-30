package portal;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/update")
public class UpdateServlet extends HttpServlet {

protected void doPost(HttpServletRequest req,HttpServletResponse res)
throws ServletException,IOException {

try{

Connection con=DBConnection.getConn();

int sid=Integer.parseInt(req.getParameter("sid"));
String name=req.getParameter("sname");
int age=Integer.parseInt(req.getParameter("age"));
String phone=req.getParameter("phone");
float marks=Float.parseFloat(req.getParameter("marks"));
String email=req.getParameter("email");
String pass=req.getParameter("password");

PreparedStatement ps=con.prepareStatement(
"update users set sname=?,age=?,phone=?,marks=?,email=?,password=? where sid=?");

ps.setString(1,name);
ps.setInt(2,age);
ps.setString(3,phone);
ps.setFloat(4,marks);
ps.setString(5,email);
ps.setString(6,pass);
ps.setInt(7,sid);

ps.executeUpdate();

res.sendRedirect("admin");

}catch(Exception e){
res.sendRedirect("error.html");
}
}
}