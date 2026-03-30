package portal;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/adminUpdate")
public class AdminUpdateFormServlet extends HttpServlet {

protected void doGet(HttpServletRequest req,HttpServletResponse res)
throws ServletException,IOException {

try{

int sid=Integer.parseInt(req.getParameter("sid"));

Connection con=DBConnection.getConn();

PreparedStatement ps=con.prepareStatement(
"select * from users where sid=?");

ps.setInt(1,sid);

ResultSet rs=ps.executeQuery();

PrintWriter out=res.getWriter();

out.println("<html>");
out.println("<head>");
out.println("<script src='https://cdn.tailwindcss.com'></script>");
out.println("<title>Update Student</title>");
out.println("</head>");

out.println("<body class='bg-gradient-to-r from-blue-500 to-indigo-600 min-h-screen flex items-center justify-center'>");

out.println("<div class='bg-white p-8 rounded-2xl shadow-2xl w-[420px]'>");
out.println("<h2 class='text-2xl font-bold text-center mb-6'>Update Student</h2>");

if(rs.next())
{
out.println("<form action='update' method='post' class='space-y-3'>");

out.println("<div>");
out.println("<label class='block'>SID</label>");
out.println("<input class='w-full border px-3 py-2 rounded bg-gray-100' name='sid' value='"+rs.getInt("sid")+"' readonly>");
out.println("</div>");

out.println("<div>");
out.println("<label class='block'>Name</label>");
out.println("<input class='w-full border px-3 py-2 rounded' name='sname' value='"+rs.getString("sname")+"'>");
out.println("</div>");

out.println("<div>");
out.println("<label class='block'>Age</label>");
out.println("<input class='w-full border px-3 py-2 rounded' name='age' value='"+rs.getInt("age")+"'>");
out.println("</div>");

out.println("<div>");
out.println("<label class='block'>Phone</label>");
out.println("<input class='w-full border px-3 py-2 rounded' name='phone' value='"+rs.getString("phone")+"'>");
out.println("</div>");

out.println("<div>");
out.println("<label class='block'>Marks</label>");
out.println("<input class='w-full border px-3 py-2 rounded' name='marks' value='"+rs.getFloat("marks")+"'>");
out.println("</div>");

out.println("<div>");
out.println("<label class='block'>Email</label>");
out.println("<input class='w-full border px-3 py-2 rounded' name='email' value='"+rs.getString("email")+"'>");
out.println("</div>");

out.println("<div>");
out.println("<label class='block'>Password</label>");
out.println("<input class='w-full border px-3 py-2 rounded' name='password' value='"+rs.getString("password")+"'>");
out.println("</div>");

out.println("<button class='w-full bg-blue-500 text-white py-2 rounded hover:bg-blue-600'>Update</button>");

out.println("</form>");
}

out.println("</div>");
out.println("</body></html>");

}catch(Exception e){
res.sendRedirect("error.html");
}
}
}