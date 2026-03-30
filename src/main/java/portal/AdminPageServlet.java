package portal;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/admin")
public class AdminPageServlet extends HttpServlet {

protected void doGet(HttpServletRequest req,HttpServletResponse res)
throws ServletException,IOException {

try{

Connection con=DBConnection.getConn();

PreparedStatement ps=con.prepareStatement("select * from users");
ResultSet rs=ps.executeQuery();

PrintWriter out=res.getWriter();

out.println("<html>");
out.println("<head>");
out.println("<script src='https://cdn.tailwindcss.com'></script>");
out.println("<title>Admin Dashboard</title>");
out.println("</head>");

out.println("<body class='bg-gray-100 p-8'>");

out.println("<h2 class='text-3xl font-bold text-center mb-6 text-gray-800'>Admin Dashboard</h2>");

out.println("<div class='overflow-x-auto'>");
out.println("<table class='min-w-full bg-white shadow-lg rounded-lg overflow-hidden'>");

out.println("<thead class='bg-blue-500 text-white'>");
out.println("<tr>");
out.println("<th class='py-3 px-4'>SID</th>");
out.println("<th class='py-3 px-4'>Name</th>");
out.println("<th class='py-3 px-4'>Age</th>");
out.println("<th class='py-3 px-4'>Phone</th>");
out.println("<th class='py-3 px-4'>Marks</th>");
out.println("<th class='py-3 px-4'>Email</th>");
out.println("<th class='py-3 px-4'>Update</th>");
out.println("<th class='py-3 px-4'>Delete</th>");
out.println("</tr>");
out.println("</thead>");

out.println("<tbody class='text-center'>");

while(rs.next())
{
int sid=rs.getInt("sid");

out.println("<tr class='border-b hover:bg-gray-100'>");
out.println("<td class='py-2 px-4'>"+sid+"</td>");
out.println("<td class='py-2 px-4'>"+rs.getString("sname")+"</td>");
out.println("<td class='py-2 px-4'>"+rs.getInt("age")+"</td>");
out.println("<td class='py-2 px-4'>"+rs.getString("phone")+"</td>");
out.println("<td class='py-2 px-4'>"+rs.getFloat("marks")+"</td>");
out.println("<td class='py-2 px-4'>"+rs.getString("email")+"</td>");

out.println("<td class='py-2 px-4'>");
out.println("<a class='bg-green-500 text-white px-3 py-1 rounded hover:bg-green-600' href='adminUpdate?sid="+sid+"'>Update</a>");
out.println("</td>");

out.println("<td class='py-2 px-4'>");
out.println("<a class='bg-red-500 text-white px-3 py-1 rounded hover:bg-red-600' href='delete?sid="+sid+"'>Delete</a>");
out.println("</td>");

out.println("</tr>");
}

out.println("</tbody>");
out.println("</table>");
out.println("</div>");

out.println("<div class='text-center mt-6'>");
out.println("<a href='index.html' class='bg-blue-500 text-white px-6 py-2 rounded-lg hover:bg-blue-600'>Back</a>");
out.println("</div>");

out.println("</body></html>");

}catch(Exception e){
res.sendRedirect("error.html");
}
}
}