
package Mypac;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;


public class PaymentConfirmationServlet extends HttpServlet {
    
     @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
         resp.setContentType("text/html");
         PrintWriter pw=resp.getWriter();
         ServletContext sc=getServletContext();
          int Amount= (int) sc.getAttribute("final_amount");
          String name,cvv,psd,cno;
           
         HttpSession hs=req.getSession(true);
         hs.setMaxInactiveInterval(60);
        
         if(Amount!=0){
            name=req.getParameter("a");
            cvv=req.getParameter("b");
            psd=req.getParameter("c");
            cno=req.getParameter("d");
            sc.setAttribute("name", name);
             sc.setAttribute("cvv", cvv);
              sc.setAttribute("cno", cno);
               sc.setAttribute("psd", psd);
            pw.print("<div>");
            pw.print("<body style= background-color:black>");
            pw.print("<h2 style=color:red align=center>Here are your Credit Card Details Please Check Once And Proceed</h2>");
            pw.print("<table border=1 align=center style= background-color:mediumspringgreen text-align:center>");
            pw.print("<tr>");
            pw.print("<th>");
            pw.print("Name");
            pw.print("</th>");
            pw.print("<th>");
            pw.print(name);
            pw.print("</th>");
            pw.print("</tr>");
            pw.print("<tr>");
            pw.print("<th>");
            pw.print("CVV");
            pw.print("</th>");
            pw.print("<th>");
            pw.print(cvv);
            pw.print("</th>");
            pw.print("</tr>");
            pw.print("<tr>");
            pw.print("<th>");
            pw.print("Card No");
            pw.print("</th>");
            pw.print("<th>");
            pw.print(cno);
            pw.print("</th>");
            pw.print("</tr>");
            pw.print("<tr>");
            pw.print("<th colspan=2>");
        pw.print("<button><a href=PaymentServlet>proceed</a></button>");
         pw.print("</th>");
          pw.print("</tr>");
            pw.print("</table>");
            pw.print("</body>");
            pw.print("</div>");
         }
         else{
             RequestDispatcher rd=req.getRequestDispatcher("PaymentGateway.html");
             rd.forward(req, resp);
         }
    }   
    
}
