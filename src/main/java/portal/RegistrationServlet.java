package portal;
import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {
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
"insert into users values(?,?,?,?,?,?,?,?)");
ps.setInt(1,sid);
ps.setString(2,name);
ps.setInt(3,age);
ps.setString(4,phone);
ps.setFloat(5,marks);
ps.setString(6,email);
ps.setString(7,pass);
ps.setString(8,"user");
ps.executeUpdate();
PrintWriter out=res.getWriter();
out.println("<!DOCTYPE html>");
out.println("<html lang='en'>");
out.println("<head>");
out.println("<meta charset='UTF-8'>");
out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
out.println("<title>Registration Successful</title>");
out.println("<script src='https://cdn.tailwindcss.com'></script>");
out.println("<link href='https://fonts.googleapis.com/css2?family=Syne:wght@600;700;800&family=DM+Sans:wght@300;400;500&display=swap' rel='stylesheet'>");
out.println("<style>");
out.println("*{box-sizing:border-box;margin:0;padding:0;}");
out.println("body{font-family:'DM Sans',sans-serif;background:#0b0f1a;min-height:100vh;display:flex;align-items:center;justify-content:center;overflow:hidden;}");
out.println("body::before{content:'';position:fixed;inset:0;background-image:linear-gradient(rgba(16,185,129,0.04) 1px,transparent 1px),linear-gradient(90deg,rgba(16,185,129,0.04) 1px,transparent 1px);background-size:48px 48px;pointer-events:none;z-index:0;}");
out.println(".orb{position:fixed;border-radius:50%;filter:blur(90px);pointer-events:none;z-index:0;}");
out.println(".orb-1{width:460px;height:460px;background:radial-gradient(circle,rgba(16,185,129,0.16),transparent 70%);top:-150px;right:-120px;animation:drift1 16s ease-in-out infinite;}");
out.println(".orb-2{width:380px;height:380px;background:radial-gradient(circle,rgba(20,184,166,0.12),transparent 70%);bottom:-110px;left:-90px;animation:drift2 20s ease-in-out infinite;}");
out.println(".orb-3{width:220px;height:220px;background:radial-gradient(circle,rgba(232,255,71,0.055),transparent 70%);top:45%;left:10%;animation:drift3 26s ease-in-out infinite;}");
out.println("@keyframes drift1{0%,100%{transform:translate(0,0)}50%{transform:translate(-40px,55px)}}");
out.println("@keyframes drift2{0%,100%{transform:translate(0,0)}50%{transform:translate(50px,-40px)}}");
out.println("@keyframes drift3{0%,100%{transform:translate(0,0)}50%{transform:translate(30px,35px)}}");
out.println("@keyframes cardIn{0%{opacity:0;transform:translateY(40px) scale(0.95)}100%{opacity:1;transform:translateY(0) scale(1)}}");
out.println(".card-in{animation:cardIn 0.9s cubic-bezier(0.22,1,0.36,1) both;}");
out.println("@keyframes itemIn{0%{opacity:0;transform:translateY(14px)}100%{opacity:1;transform:translateY(0)}}");
out.println(".item-in{animation:itemIn 0.55s cubic-bezier(0.22,1,0.36,1) both;}");
out.println(".d1{animation-delay:0.15s}.d2{animation-delay:0.3s}.d3{animation-delay:0.45s}.d4{animation-delay:0.6s}.d5{animation-delay:0.75s}");
out.println("@keyframes iconSuccess{0%{transform:scale(0) rotate(-15deg);opacity:0}60%{transform:scale(1.25) rotate(4deg);opacity:1}80%{transform:scale(0.92) rotate(-2deg)}100%{transform:scale(1) rotate(0);opacity:1}}");
out.println(".icon-success{animation:iconSuccess 0.7s cubic-bezier(0.34,1.56,0.64,1) 0.15s both;}");
out.println("@keyframes floatY{0%,100%{transform:translateY(0)}50%{transform:translateY(-8px)}}");
out.println(".float-y{animation:floatY 3.6s ease-in-out infinite;}");
out.println("@keyframes lineGrow{0%{width:0}100%{width:100%}}");
out.println(".line-grow::after{content:'';display:block;height:2px;background:linear-gradient(90deg,#10b981,#14b8a6);animation:lineGrow 0.75s cubic-bezier(0.22,1,0.36,1) 0.5s both;}");
out.println("@keyframes checkDraw{0%{stroke-dashoffset:60}100%{stroke-dashoffset:0}}");
out.println(".check-draw{stroke-dasharray:60;stroke-dashoffset:60;animation:checkDraw 0.6s cubic-bezier(0.22,1,0.36,1) 0.5s both;}");
out.println("@keyframes ringPulse{0%{transform:scale(0.8);opacity:0}60%{transform:scale(1.15);opacity:0.5}100%{transform:scale(1);opacity:0}}");
out.println(".ring-pulse{animation:ringPulse 1.2s ease-out 0.4s forwards;}");
out.println("@keyframes confettiDrop{0%{transform:translateY(-20px) rotate(0deg);opacity:1}100%{transform:translateY(60px) rotate(360deg);opacity:0}}");
out.println(".confetti-dot{position:absolute;width:6px;height:6px;border-radius:50%;animation:confettiDrop var(--dur,1.5s) ease-in var(--del,0s) forwards;}");
out.println(".btn-sweep{position:relative;overflow:hidden;transition:transform 0.2s ease,box-shadow 0.2s ease;display:inline-flex;align-items:center;justify-content:space-between;}");
out.println(".btn-sweep::before{content:'';position:absolute;inset:0;background:linear-gradient(90deg,transparent,rgba(255,255,255,0.1),transparent);transform:translateX(-100%);transition:transform 0.45s ease;}");
out.println(".btn-sweep:hover::before{transform:translateX(100%);}");
out.println(".btn-sweep:hover{transform:translateY(-2px);box-shadow:0 14px 30px rgba(16,185,129,0.38);}");
out.println(".btn-sweep:active{transform:translateY(0);}");
out.println("@keyframes blip{0%,100%{opacity:1;transform:scale(1)}50%{opacity:0.3;transform:scale(0.6)}}");
out.println(".blip{animation:blip 1.8s ease-in-out infinite;}");
out.println("@keyframes ticker{0%{transform:translateX(0)}100%{transform:translateX(-50%)}}");
out.println(".ticker-track{display:flex;width:max-content;animation:ticker 20s linear infinite;}");
out.println(".ticker-track:hover{animation-play-state:paused;}");
out.println("@keyframes rowIn{0%{opacity:0;transform:translateX(-10px)}100%{opacity:1;transform:translateX(0)}}");
out.println(".row-in{animation:rowIn 0.4s cubic-bezier(0.22,1,0.36,1) both;}");
out.println("</style>");
out.println("</head>");
out.println("<body>");
out.println("<div class='orb orb-1'></div>");
out.println("<div class='orb orb-2'></div>");
out.println("<div class='orb orb-3'></div>");
out.println("<div class='relative z-10 w-full max-w-sm mx-4'>");

// Badge
out.println("<div class='item-in d1 flex justify-center mb-3'>");
out.println("<span class='inline-flex items-center gap-1.5 bg-emerald-500/10 border border-emerald-500/25 text-emerald-400 text-xs font-bold px-3 py-1 rounded-full' style='font-family:Syne,sans-serif;'>");
out.println("<span class='blip w-1.5 h-1.5 rounded-full bg-emerald-400 inline-block'></span>");
out.println("REGISTRATION COMPLETE");
out.println("</span></div>");

// Card
out.println("<div class='card-in bg-[#111827] border border-white/8 rounded-2xl overflow-hidden shadow-2xl'>");
out.println("<div class='h-1 w-full bg-gradient-to-r from-emerald-400 via-teal-400 to-cyan-400'></div>");
out.println("<div class='p-8'>");

// Success icon with animated SVG checkmark
out.println("<div class='flex justify-center mb-6'>");
out.println("<div class='float-y icon-success relative'>");
out.println("<div class='ring-pulse absolute inset-0 rounded-full border-2 border-emerald-400'></div>");
out.println("<div class='relative w-20 h-20 rounded-full bg-emerald-500/15 border border-emerald-500/30 flex items-center justify-center'>");
out.println("<svg width='36' height='36' viewBox='0 0 36 36' fill='none' xmlns='http://www.w3.org/2000/svg'>");
out.println("<path class='check-draw' d='M7 18 L15 26 L29 10' stroke='#10b981' stroke-width='3' stroke-linecap='round' stroke-linejoin='round'/>");
out.println("</svg>");
out.println("</div></div></div>");

// Heading
out.println("<div class='text-center mb-6'>");
out.println("<h3 class='item-in d2 text-2xl font-bold text-white' style='font-family:Syne,sans-serif;font-weight:800;letter-spacing:-0.3px;'>Registration Successful!</h3>");
out.println("<div class='line-grow mt-2 w-28 mx-auto'></div>");
out.println("<p class='item-in d3 text-white/40 text-sm mt-3'>Your account has been created successfully.</p>");
out.println("</div>");

// Info rows for the registered user
out.println("<div class='item-in d3 bg-black/30 border border-white/6 rounded-xl p-4 mb-6 space-y-2'>");
out.println("<p class='text-white/25 text-xs font-bold uppercase tracking-wider mb-3' style='font-family:Syne,sans-serif;'>Account Details</p>");
out.println("<div class='row-in flex justify-between text-xs' style='animation-delay:0.5s'><span class='text-white/35'>Name</span><span class='text-white/65 font-medium'>" + name + "</span></div>");
out.println("<div class='row-in flex justify-between text-xs' style='animation-delay:0.6s'><span class='text-white/35'>Student ID</span><span class='text-white/65 font-medium'>" + sid + "</span></div>");
out.println("<div class='row-in flex justify-between text-xs' style='animation-delay:0.7s'><span class='text-white/35'>Email</span><span class='text-white/65 font-medium'>" + email + "</span></div>");
out.println("<div class='row-in flex justify-between text-xs' style='animation-delay:0.8s'><span class='text-white/35'>Role</span><span class='text-emerald-400 font-bold' style='font-family:Syne,sans-serif;'>USER</span></div>");
out.println("</div>");

// CTA button
out.println("<div class='item-in d4'>");
out.println("<a href='login.html' class='btn-sweep w-full px-5 py-4 rounded-xl bg-gradient-to-r from-emerald-500 to-teal-500 text-white font-bold text-sm shadow-lg' style='font-family:Syne,sans-serif;'>");
out.println("<span class='flex items-center gap-2'>🔓 Proceed to Login</span>");
out.println("<span class='text-xs opacity-55 bg-white/10 px-2 py-0.5 rounded-md'>GO</span>");
out.println("</a></div>");

out.println("</div></div>");// close card inner + card

// Footer ticker
out.println("<div class='item-in d5 mt-4 overflow-hidden rounded-xl bg-white/3 border border-white/6 py-1.5'>");
out.println("<div class='ticker-track text-white/18 text-xs font-bold tracking-widest uppercase' style='font-family:Syne,sans-serif;'>");
out.println("<span class='px-8'>✦ STUDENT PORTAL &nbsp;&nbsp;✦ WELCOME ABOARD &nbsp;&nbsp;✦ ACCOUNT CREATED &nbsp;&nbsp;✦ ACADEMIC YEAR 2025–26 &nbsp;&nbsp;</span>");
out.println("<span class='px-8'>✦ STUDENT PORTAL &nbsp;&nbsp;✦ WELCOME ABOARD &nbsp;&nbsp;✦ ACCOUNT CREATED &nbsp;&nbsp;✦ ACADEMIC YEAR 2025–26 &nbsp;&nbsp;</span>");
out.println("</div></div>");

out.println("</div>");// close relative wrapper
out.println("</body></html>");
}catch(Exception e){
res.sendRedirect("error.html");
}
}
}