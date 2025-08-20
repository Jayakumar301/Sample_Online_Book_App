
package Mypac;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;


public class CookieServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        resp.setContentType("text/html");
         PrintWriter pw=resp.getWriter();
         Cookie mycks[]=req.getCookies();
         String bname=null;
         ServletContext sc=getServletContext();
         bname=(String)sc.getAttribute("bname");
         for(Cookie c:mycks){
             if(c.getName().equals("bname")){
                bname=c.getValue();
            }
            
         }
          RequestDispatcher rd=req.getRequestDispatcher(bname+".html");
             rd.include(req, resp);
         pw.print("<h1 align=center style=color:green>Select more than one book to get 25% discount</h1>");
      
        
    }
    
    
}
