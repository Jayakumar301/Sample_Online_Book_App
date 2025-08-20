
package Mypac;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class MainServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        resp.setContentType("text/html");
        PrintWriter pw=resp.getWriter();
        String sbook=req.getParameter("book");
        Cookie c=new Cookie("bookname",sbook);
        resp.addCookie(c);
        ServletContext sc=getServletContext();
        sc.setAttribute("bname",sbook);
        resp.sendRedirect("CookieServlet");

    }
     
}
