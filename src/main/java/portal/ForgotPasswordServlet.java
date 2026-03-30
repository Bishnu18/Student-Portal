package portal;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/forgot")
public class ForgotPasswordServlet extends HttpServlet {

protected void doPost(HttpServletRequest req,HttpServletResponse res)
throws ServletException,IOException {

try{

String email=req.getParameter("email");
String newPass=req.getParameter("newPassword");
String confirm=req.getParameter("confirmPassword");

PrintWriter out=res.getWriter();

out.println("<html>");
out.println("<head>");
out.println("<script src='https://cdn.tailwindcss.com'></script>");
out.println("</head>");

if(!newPass.equals(confirm))
{
out.println("<body class='bg-red-100 min-h-screen flex items-center justify-center'>");
out.println("<div class='bg-white p-8 rounded-xl shadow-lg text-center'>");
out.println("<h2 class='text-2xl font-bold text-red-600 mb-4'>Password mismatch</h2>");
out.println("<a class='bg-red-500 text-white px-4 py-2 rounded hover:bg-red-600' href='forgotPassword.html'>Try Again</a>");
out.println("</div>");
out.println("</body></html>");
return;
}

Connection con=DBConnection.getConn();

PreparedStatement ps=con.prepareStatement(
"update users set password=? where email=?");

ps.setString(1,newPass);
ps.setString(2,email);

ps.executeUpdate();

out.println("<body class='bg-gradient-to-r from-green-500 to-emerald-600 min-h-screen flex items-center justify-center'>");

out.println("<div class='bg-white p-8 rounded-2xl shadow-2xl text-center'>");
out.println("<h3 class='text-2xl font-bold text-green-600 mb-4'>Password Updated</h3>");
out.println("<a href='login.html' class='bg-green-500 text-white px-6 py-2 rounded hover:bg-green-600'>Login</a>");
out.println("</div>");

out.println("</body></html>");

}catch(Exception e){
res.sendRedirect("error.html");
}
}
}