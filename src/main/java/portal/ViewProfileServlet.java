package portal;
import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet("/view")
public class ViewProfileServlet extends HttpServlet {
protected void doGet(HttpServletRequest req,HttpServletResponse res)
throws ServletException,IOException {
try{
HttpSession session=req.getSession();
int sid=(int)session.getAttribute("sid");
Connection con=DBConnection.getConn();
PreparedStatement ps=con.prepareStatement(
"select * from users where sid=?");
ps.setInt(1,sid);
ResultSet rs=ps.executeQuery();
PrintWriter out=res.getWriter();
out.println("<!DOCTYPE html>");
out.println("<html lang='en'>");
out.println("<head>");
out.println("<meta charset='UTF-8'>");
out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
out.println("<title>User Profile</title>");
out.println("<script src='https://cdn.tailwindcss.com'></script>");
out.println("<link href='https://fonts.googleapis.com/css2?family=Syne:wght@600;700;800&family=DM+Sans:wght@300;400;500&display=swap' rel='stylesheet'>");
out.println("<style>");
out.println("*{box-sizing:border-box;margin:0;padding:0;}");
out.println("body{font-family:'DM Sans',sans-serif;background:#0b0f1a;min-height:100vh;display:flex;align-items:center;justify-content:center;padding:2rem 1rem;overflow-x:hidden;}");
out.println("body::before{content:'';position:fixed;inset:0;background-image:linear-gradient(rgba(59,130,246,0.04) 1px,transparent 1px),linear-gradient(90deg,rgba(59,130,246,0.04) 1px,transparent 1px);background-size:48px 48px;pointer-events:none;z-index:0;}");
out.println(".orb{position:fixed;border-radius:50%;filter:blur(90px);pointer-events:none;z-index:0;}");
out.println(".orb-1{width:460px;height:460px;background:radial-gradient(circle,rgba(59,130,246,0.15),transparent 70%);top:-150px;right:-120px;animation:drift1 16s ease-in-out infinite;}");
out.println(".orb-2{width:380px;height:380px;background:radial-gradient(circle,rgba(99,102,241,0.11),transparent 70%);bottom:-110px;left:-90px;animation:drift2 21s ease-in-out infinite;}");
out.println(".orb-3{width:220px;height:220px;background:radial-gradient(circle,rgba(232,255,71,0.05),transparent 70%);top:40%;left:8%;animation:drift3 27s ease-in-out infinite;}");
out.println("@keyframes drift1{0%,100%{transform:translate(0,0)}50%{transform:translate(-45px,55px)}}");
out.println("@keyframes drift2{0%,100%{transform:translate(0,0)}50%{transform:translate(50px,-42px)}}");
out.println("@keyframes drift3{0%,100%{transform:translate(0,0)}50%{transform:translate(28px,35px)}}");
out.println("@keyframes cardIn{0%{opacity:0;transform:translateY(38px) scale(0.95)}100%{opacity:1;transform:translateY(0) scale(1)}}");
out.println(".card-in{animation:cardIn 0.9s cubic-bezier(0.22,1,0.36,1) both;}");
out.println("@keyframes itemIn{0%{opacity:0;transform:translateY(12px)}100%{opacity:1;transform:translateY(0)}}");
out.println(".item-in{animation:itemIn 0.55s cubic-bezier(0.22,1,0.36,1) both;}");
out.println(".d1{animation-delay:0.1s}.d2{animation-delay:0.2s}.d3{animation-delay:0.3s}.d4{animation-delay:0.4s}.d5{animation-delay:0.5s}.d6{animation-delay:0.6s}.d7{animation-delay:0.7s}.d8{animation-delay:0.8s}.d9{animation-delay:0.9s}.d10{animation-delay:1.0s}");
out.println("@keyframes iconPop{0%{transform:scale(0) rotate(-10deg);opacity:0}65%{transform:scale(1.18) rotate(3deg);opacity:1}85%{transform:scale(0.94) rotate(-1deg)}100%{transform:scale(1) rotate(0);opacity:1}}");
out.println(".icon-pop{animation:iconPop 0.65s cubic-bezier(0.34,1.56,0.64,1) 0.1s both;}");
out.println("@keyframes floatY{0%,100%{transform:translateY(0)}50%{transform:translateY(-7px)}}");
out.println(".float-y{animation:floatY 3.8s ease-in-out infinite;}");
out.println("@keyframes lineGrow{0%{width:0}100%{width:100%}}");
out.println(".line-grow::after{content:'';display:block;height:2px;background:linear-gradient(90deg,#3b82f6,#6366f1);animation:lineGrow 0.75s cubic-bezier(0.22,1,0.36,1) 0.45s both;}");
out.println("@keyframes rowSlide{0%{opacity:0;transform:translateX(-14px)}100%{opacity:1;transform:translateX(0)}}");
out.println(".row-slide{animation:rowSlide 0.45s cubic-bezier(0.22,1,0.36,1) both;}");
out.println("@keyframes blip{0%,100%{opacity:1;transform:scale(1)}50%{opacity:0.3;transform:scale(0.6)}}");
out.println(".blip{animation:blip 1.8s ease-in-out infinite;}");
out.println(".btn-green{position:relative;overflow:hidden;transition:transform 0.2s,box-shadow 0.2s;display:inline-flex;align-items:center;gap:0.5rem;}");
out.println(".btn-green::before{content:'';position:absolute;inset:0;background:linear-gradient(90deg,transparent,rgba(255,255,255,0.1),transparent);transform:translateX(-100%);transition:transform 0.45s;}");
out.println(".btn-green:hover::before{transform:translateX(100%);}");
out.println(".btn-green:hover{transform:translateY(-2px);box-shadow:0 12px 28px rgba(16,185,129,0.38);}");
out.println(".btn-green:active{transform:translateY(0);}");
out.println(".btn-blue{position:relative;overflow:hidden;transition:transform 0.2s,box-shadow 0.2s;display:inline-flex;align-items:center;gap:0.5rem;}");
out.println(".btn-blue::before{content:'';position:absolute;inset:0;background:linear-gradient(90deg,transparent,rgba(255,255,255,0.1),transparent);transform:translateX(-100%);transition:transform 0.45s;}");
out.println(".btn-blue:hover::before{transform:translateX(100%);}");
out.println(".btn-blue:hover{transform:translateY(-2px);box-shadow:0 12px 28px rgba(59,130,246,0.38);}");
out.println(".btn-blue:active{transform:translateY(0);}");
out.println("@keyframes ticker{0%{transform:translateX(0)}100%{transform:translateX(-50%)}}");
out.println(".ticker-track{display:flex;width:max-content;animation:ticker 22s linear infinite;}");
out.println(".ticker-track:hover{animation-play-state:paused;}");
out.println("@keyframes avatarRing{0%,100%{box-shadow:0 0 0 0 rgba(59,130,246,0.4)}50%{box-shadow:0 0 0 8px rgba(59,130,246,0)}}");
out.println(".avatar-ring{animation:avatarRing 3s ease-in-out infinite;}");
out.println("</style>");
out.println("</head>");
out.println("<body>");
out.println("<div class='orb orb-1'></div>");
out.println("<div class='orb orb-2'></div>");
out.println("<div class='orb orb-3'></div>");
out.println("<div class='relative z-10 w-full max-w-sm mx-auto'>");

// Badge
out.println("<div class='item-in d1 flex justify-center mb-3'>");
out.println("<span class='inline-flex items-center gap-1.5 bg-blue-500/10 border border-blue-500/25 text-blue-400 text-xs font-bold px-3 py-1 rounded-full' style='font-family:Syne,sans-serif;'>");
out.println("<span class='blip w-1.5 h-1.5 rounded-full bg-blue-400 inline-block'></span>");
out.println("USER PROFILE");
out.println("</span></div>");

// Card
out.println("<div class='card-in bg-[#111827] border border-white/8 rounded-2xl overflow-hidden shadow-2xl'>");
out.println("<div class='h-1 w-full bg-gradient-to-r from-blue-500 via-indigo-500 to-violet-500'></div>");
out.println("<div class='p-8'>");

if(rs.next()) {
    String uname  = rs.getString("sname");
    int    uSid   = rs.getInt("sid");
    int    uAge   = rs.getInt("age");
    String uPhone = rs.getString("phone");
    float  uMarks = rs.getFloat("marks");
    String uEmail = rs.getString("email");

    // Avatar + heading
    out.println("<div class='flex flex-col items-center mb-7'>");
    out.println("<div class='float-y icon-pop avatar-ring relative w-16 h-16 rounded-2xl bg-blue-500/10 border border-blue-500/25 flex items-center justify-center text-3xl mb-4'>");
    out.println("👤");
    out.println("<span class='absolute top-1 left-1 w-2 h-2 border-t border-l border-blue-500/40 rounded-tl'></span>");
    out.println("<span class='absolute top-1 right-1 w-2 h-2 border-t border-r border-blue-500/40 rounded-tr'></span>");
    out.println("<span class='absolute bottom-1 left-1 w-2 h-2 border-b border-l border-blue-500/40 rounded-bl'></span>");
    out.println("<span class='absolute bottom-1 right-1 w-2 h-2 border-b border-r border-blue-500/40 rounded-br'></span>");
    out.println("</div>");
    out.println("<h2 class='item-in d2 text-2xl font-bold text-white' style='font-family:Syne,sans-serif;font-weight:800;letter-spacing:-0.3px;'>" + uname + "</h2>");
    out.println("<div class='line-grow mt-2 w-28'></div>");
    out.println("<span class='item-in d3 mt-2 inline-flex items-center gap-1 text-xs font-bold text-blue-400 bg-blue-500/10 border border-blue-500/20 px-2.5 py-0.5 rounded-full' style='font-family:Syne,sans-serif;'>🎓 STUDENT</span>");
    out.println("</div>");

    // Profile fields
    out.println("<div class='item-in d3 bg-black/30 border border-white/6 rounded-xl p-4 mb-6 space-y-3'>");
    out.println("<p class='text-white/25 text-xs font-bold uppercase tracking-wider mb-3' style='font-family:Syne,sans-serif;'>Academic Details</p>");

    String[][] fields = {
        {"🪪","Student ID",  String.valueOf(uSid),  "d4"},
        {"🎂","Age",         String.valueOf(uAge),  "d5"},
        {"📱","Phone",       uPhone,                "d6"},
        {"📊","Marks",       String.valueOf(uMarks),"d7"},
        {"✉️","Email",       uEmail,                "d8"}
    };
    for(String[] f : fields) {
        out.println("<div class='row-slide flex items-center justify-between gap-3 " + f[3] + "'>");
        out.println("<span class='flex items-center gap-2 text-white/35 text-xs min-w-0'><span class='text-sm'>" + f[0] + "</span>" + f[1] + "</span>");
        out.println("<span class='text-white/70 text-xs font-medium truncate max-w-[160px] text-right' style='font-family:DM Sans,sans-serif;'>" + f[2] + "</span>");
        out.println("</div>");
        out.println("<div class='h-px bg-white/4'></div>");
    }
    out.println("</div>");

    // Action buttons
    out.println("<div class='item-in d9 flex gap-3'>");
    out.println("<a class='btn-green flex-1 justify-center px-4 py-3.5 rounded-xl bg-gradient-to-r from-emerald-500 to-teal-500 text-white font-bold text-sm' style='font-family:Syne,sans-serif;' href='adminUpdate?sid=" + sid + "'>");
    out.println("<span>✏️</span> Update");
    out.println("</a>");
    out.println("<a class='btn-blue flex-1 justify-center px-4 py-3.5 rounded-xl bg-gradient-to-r from-blue-500 to-indigo-500 text-white font-bold text-sm' style='font-family:Syne,sans-serif;' href='index.html'>");
    out.println("<span>🏠</span> Home");
    out.println("</a>");
    out.println("</div>");
}

out.println("</div></div>"); // close card

// Ticker
out.println("<div class='item-in d10 mt-4 overflow-hidden rounded-xl bg-white/3 border border-white/6 py-1.5'>");
out.println("<div class='ticker-track text-white/18 text-xs font-bold tracking-widest uppercase' style='font-family:Syne,sans-serif;'>");
out.println("<span class='px-8'>✦ STUDENT PORTAL &nbsp;&nbsp;✦ USER PROFILE &nbsp;&nbsp;✦ ACADEMIC YEAR 2025–26 &nbsp;&nbsp;✦ SECURE SESSION &nbsp;&nbsp;</span>");
out.println("<span class='px-8'>✦ STUDENT PORTAL &nbsp;&nbsp;✦ USER PROFILE &nbsp;&nbsp;✦ ACADEMIC YEAR 2025–26 &nbsp;&nbsp;✦ SECURE SESSION &nbsp;&nbsp;</span>");
out.println("</div></div>");

out.println("</div>"); // close wrapper
out.println("</body></html>");
}catch(Exception e){
res.sendRedirect("error.html");
}
}
}