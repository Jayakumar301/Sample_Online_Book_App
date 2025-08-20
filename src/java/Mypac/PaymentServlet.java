package Mypac;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import java.util.Random;
public class PaymentServlet extends HttpServlet {
    ResultSet rs;
    Statement stmt;
      Connection con;
    @Override
    public void init() throws ServletException {
        try{
         Class.forName("org.apache.derby.jdbc.ClientDriver");
        con=DriverManager.getConnection("jdbc:derby://localhost:1527/lbp3");
         }catch(Exception e){
                 System.out.println("Exception Handled");
        }
    }
    
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
         resp.setContentType("text/html");
         PrintWriter pw=resp.getWriter();
         ServletContext sc=getServletContext();
         String name,psd;
         int cvv,cno,s1;
          int price;
         HttpSession hs=req.getSession(false);
         if(hs==null){
             pw.print("<h1 align=center style=color:red>Time out..Please try another time</h1>");
             pw.print("<h1 align=center style=color:blue>Click the below link to go to home page</h1>");
             pw.print("<h1 align=center style=color:green><button><a href=index.html>back</a></button></h1>");
         }
         else{  
             name=(String) sc.getAttribute("name");
             cvv=(int) sc.getAttribute("cvv");
             cno= (int) sc.getAttribute("cno");
             psd=(String) sc.getAttribute("psd");
             price=(int) sc.getAttribute("final_amount");
             String s="select * from cart";
             try{ 
                 stmt=con.createStatement();
                 rs=stmt.executeQuery(s);
                 if(rs!=null){
                        while(rs.next()){
                            if(rs.getInt(5)== cno){
                                if(rs.getInt(2)==cvv && rs.getString("psd").equals(psd)){
                                    if(rs.getInt(4)>=price){
                                        //pw.print(rs.getInt(5));
                                        //pw.print(price);
                                        int bal=rs.getInt(4);
                                       // bal=bal-price;
                                        //pw.print(bal);
                                        stmt.executeUpdate("update cart set s1="+(bal-price) );
                                        Random r=new Random();
                                        pw.print("<h2 align=center style=color:green>Your Transaction Successfully Processed...!!!</h2>");
                                        pw.print("<h2 align=center style=color:green>You can refer by following this id:"+Math.abs(r.nextInt(1000000000)));
                                         pw.print("<h1 align=center style=color:blue>Click the below link to go to home page</h1>");
                                         pw.print("<h1 align=center style=color:green><a href=index.html>back</a></h1>");
                                    
                                    }
                                    else{
                                         pw.print("<h1 align=center style=color:red>Insufficient Balance</h1>");
                                         pw.print("<h1 align=center style=color:blue>Click the below link to go to home page</h1>");
                                         pw.print("<h1 align=center style=color:green><a href=index.html>back</a></h1>");
                                    }
                                }
                                else{
                                 pw.print("<h1 align=center style=color:red>Invalid CVV or Password</h1>");
                                 pw.print("<h1 align=center style=color:blue>Click the below link to go to Payment Details</h1>");
                                 pw.print("<h1 align=center style=color:green><a href=PaymentGateway.html>back</a</h1>");
                            }
                            }
                            
                            else{
                                 pw.print("<h1 align=center style=color:red>Invalid Card number</h1>");
                                 pw.print("<h1 align=center style=color:blue>Click the below link to go to home page</h1>");
                                 pw.print("<h1 align=center style=color:green><a href=index.html>back</a></h1>");
                            }
                       }          
                 }}catch(Exception e){
                 System.out.println("Exception handled");
                 }
                
             }
         }
    }   
            
