
package Mypac;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;


public class AddToCartServlet extends HttpServlet {

        @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       resp.setContentType("text/html");
       PrintWriter pw=resp.getWriter();
       ServletContext sc=getServletContext();
       int bcount=0,bprice=0,bfinal_price=0;
       String btitle;
        String books[]=req.getParameterValues("cb");
        String bt[]=new String[books.length];
           int bp[]=new int[books.length];
           pw.print("<div>");
           pw.print("<body style= background-color:black>");
           pw.print("<h2 style=color:red align=center>Here are your Cart Details Please Check Once And Proceed</h2>");
           pw.print("<table border=1 align=center style= background-color:mediumspringgreen text-align:center>");
           pw.print("<tr>");
           pw.print("<th>Sno</th>");
           pw.print("<th>Book Name</th>");
           pw.print("<th>Book Price</th>");
           pw.print("</tr>");
      try{ if(req.getParameterValues("cb")!=null){
           for(int i=0;i<books.length;i++){
               int len=Integer.parseInt(books[i].substring(0,2));
               btitle=books[i].substring(2,len-1);
               bt[i]=btitle;
               bprice=Integer.parseInt(books[i].substring(len,books[i].length()));
               bp[i]=bprice;
           }
       }
       else{
           String bname="";
           RequestDispatcher rd=req.getRequestDispatcher((String) sc.getAttribute(bname+".html"));
           rd.include(req, resp);
       }}catch(Exception e){
           System.out.println("Exception ");
       }
       for(int i=0;i<books.length;i++){
           
           pw.print("<tr>");
           pw.print("<th>"+(i+1)+"</th>");
           pw.print("<th>"+bt[i]+"</th>");
           pw.print("<th>"+bp[i]+"</th>");
           pw.print("</tr>");
          
           bfinal_price=bfinal_price+bp[i];
           bcount=bcount+1;
       }
       pw.print("<tr>");
       pw.print("<th>");
        pw.print("<button><a href=index.html>back</a></button>");
        pw.print("</th>");
       
        
        pw.print("<th>");
        pw.print("---Cart Details---");
         pw.print("</th>");
         
        
        pw.print("<th>");
        pw.print("<button><a href=PaymentGateway.html>proceed</a></button>");
         pw.print("</th>");
        pw.print("</tr>");
        pw.print("</table>");
        pw.print("</body>");
        pw.print("</div>");
        if(bcount>1){
            bfinal_price=(int)(bfinal_price-(bfinal_price*0.25));
        }
        else{
            pw.print("<h1 align=center style=color:red>You Missed The Offer</h1>");
        }
        pw.print("<h1 align=center style=color:hotpink>Cart Amount:"+bfinal_price+"</h1>");
        sc.setAttribute("final_amount",bfinal_price);

}
}
