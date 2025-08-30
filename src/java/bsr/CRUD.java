package bsr;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/CRUD.bsr")
public class CRUD extends HttpServlet
{
 String className= "com.mysql.jdbc.Driver";
 String url= "jdbc:mysql://localhost:3306/wtad";
 String user= "root";
 String password= "";
 
 Connection con;
 Statement ps;
 String sql;
 PrintWriter out;
    ServletContext context;
 RequestDispatcher rd;
 
    public void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException
    {     
  doPost(request, response);
 }
 public void doPost(HttpServletRequest request, HttpServletResponse response)
 throws ServletException, IOException
 {
  //doGet(request, response);
  response.setContentType("text/html");
  out= response.getWriter(); 

  out.println("<html><head><LINK REL='STYLESHEET' HREF='myCss.css' TYPE='text/css'>");
  out.println("<script type='text/javascript' src='myJs.js'></script></head><body>");
  
  
  String action;
  try
  {
   Class.forName(className);
   con= DriverManager.getConnection(url, user, password);  
   context= getServletContext();  

   action=request.getParameter("action").toString();
   if(action.equals("add"))
   {
    doAdd(request,response);
   }
   else if(action.equals("update"))
   {
    doUpdate(request,response);
   }
   else if(action.equals("delete"))
   {
    doDelete(request,response);
   }
   else if(action.equals("display"))
   {
    doDisplay(request,response);
   }
   else
   {
    response.sendRedirect("index.jsp");
   }
   ps.close();
   con.close(); 
  }
  catch(Exception e)
  {
   action="";
   out.println("error for doPost : "+e);
  }
  
  
  out.println("</body></html>");
 }
 
 public void doAdd(HttpServletRequest request, HttpServletResponse response)
 throws ServletException, IOException
 {
  String id= request.getParameter("Id");
  String name= request.getParameter("Name");
  String price= request.getParameter("Price");
  String quantity= request.getParameter("Quantity");
  String date= request.getParameter("Date");
   
  try
  {
    String sql = "INSERT INTO product (item_id, item_name, item_price, item_quantity, expiry_date) VALUES ("
                     + id + ", '" + name + "', '" + price + "', '" + quantity + "', '" + date + "')";   
   ps=con.createStatement();
   int ans=ps.executeUpdate(sql);
    
 if (ans != 0) {
      out.println("<script>alert('Record Successfully added');</script>");
  } else {
      out.println("<script>alert('Problem in insert');</script>");
  }
   rd= context.getRequestDispatcher("/index.jsp");   
   rd.include(request, response);    
   
  }
  catch(Exception sx)
  {
   out.println(sx);
  }   
  

 }//doAdd
 
 public void doUpdate(HttpServletRequest request, HttpServletResponse response)
 throws ServletException, IOException
 {
  String id= request.getParameter("Id");
  String name= request.getParameter("Name");
  String price= request.getParameter("Price");
  String quantity= request.getParameter("Quantity");
  String date= request.getParameter("Date");
   
  try
  {
  
   sql= "UPDATE product set item_name='"+name+"', "
           + "item_price='"+price+"', item_quantity='"+quantity+"',"
           + " expiry_date='"+date+"' where item_id="+id;   
   
   ps=con.createStatement();
    
   int ans=ps.executeUpdate(sql);
    
if (ans != 0) {
      out.println("<script>alert('Record Successfully Updated');</script>");
  } else {
      out.println("<script>alert('Problem in Update');</script>");
  }
   rd= context.getRequestDispatcher("/index.jsp");   
   rd.include(request, response);    
  }
  catch(Exception sx)
  {
   out.println(sx);
  }   
 }//doUpdate

 public void doDelete(HttpServletRequest request, HttpServletResponse response)
 throws ServletException, IOException
 {
  String id= request.getParameter("eId");
  try
  {
   sql= "DELETE FROM product WHERE item_id="+id;   
   ps=con.createStatement();
   int ans=ps.executeUpdate(sql);
   if(ans!=0)
   {
    out.println("<div class=errorG>Record Successfully Deleted</div>");
   }
   else
   {
    out.println("<div class=errorR>Delete Fail ...</div>");    
   }  
   rd= context.getRequestDispatcher("/index.jsp");
   rd.include(request, response);
  }
  catch(Exception sx)
  {
   out.println(sx);
  }   
 }//doDelete 
 
 public void doDisplay(HttpServletRequest request, HttpServletResponse response)
 throws ServletException, IOException
 {
   String fldn=request.getParameter("fldName");
  String fldv=request.getParameter("fldVal");
  
  String query;  
  if( (fldn==null ||fldn.equals(' ') ) || (fldv==null ||fldv.equals(' ') ) )
  {
   query = "select * from product order by item_id";
  }
  else
  {
   query = "select * from product where "+fldn+"='"+fldv+"' order by item_id";
  }
  //out.println("SQL Query-> : "+query);
  showTable( query, out);
  
 }
 
 public void showTable(String query, PrintWriter out)
 {
  try
  {
     
   Statement statement = con.createStatement();
   
   // Send query to database and store results.
   ResultSet resultSet = statement.executeQuery(query);
   
   
   ResultSetMetaData resultSetMetaData = resultSet.getMetaData();
   int columnCount = resultSetMetaData.getColumnCount();
   
   // Print results.
out.println("<html><head><style>");
out.println("body {");
out.println("  background-color:#f2f2f2");
out.println("  color:#333");
out.println("  font-family: Arial, sans-serif;");
out.println("}");
out.println("table {");
out.println("  margin-top: 50px;");
out.println("  border-collapse: collapse;");
out.println("  width: 80%;");
out.println("  background-color: rgba(255, 255, 255, 0.8);"); // Light transparent background for the table
out.println("  border-radius: 10px;");
out.println("  overflow: hidden;");
out.println("  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);");
out.println("}");
out.println("th, td {");
out.println("  padding: 12px 20px;");
out.println("  text-align: left;");
out.println("}");
out.println("th {");
out.println("  background-color: #f57c00;");
out.println("  color: white;");
out.println("  font-weight: bold;");
out.println("}");
out.println("tr:nth-child(even) {");
out.println("  background-color: #f2f2f2;");
out.println("}");
out.println("tr:nth-child(odd) {");
out.println("  background-color: #ffffff;");
out.println("}");
out.println("a {");
out.println("  color: #0066cc;");
out.println("  text-decoration: none;");
out.println("}");
out.println("a:hover {");
out.println("  color: #003399;");
out.println("  text-decoration: underline;");
out.println("}");
out.println("button, input[type='button'], input[type='submit'], input[type='reset'] {");
out.println("  background-color: #f57c00;");
out.println("  color: white;");
out.println("  border: none;");
out.println("  padding: 10px 20px;");
out.println("  margin: 10px;");
out.println("  cursor: pointer;");
out.println("  border-radius: 5px;");
out.println("  font-size: 14px;");
out.println("  transition: background-color 0.3s;");
out.println("}");
out.println("button:hover, input[type='button']:hover, input[type='submit']:hover, input[type='reset']:hover {");
out.println("  background-color: #e65100;");
out.println("}");
out.println("</style></head><center>");
out.println("<TABLE BORDER=0 cellpadding='5px'>");

// Column index starts at 1 (a la SQL), not 0 (a la Java).
out.println("<tr><th colspan="+(columnCount+2)+"><h1>Products</h1><hr></th></tr>");
for(int i=1; i <= columnCount; i++) // create Table heading with column name
{
    out.print("<TH>" + resultSetMetaData.getColumnName(i));
}
out.print("<TH>Action");
out.println();

int row=0;
String rowCol="";
// Step through each row in the result set.
while(resultSet.next())
{
    out.println("<TR>");
    // Step across the row, retrieving the data in each column cell as a String.
    row+=1;
    for(int i=1; i <= columnCount; i++)
    {
        if(row%2==0)
        {
            rowCol="#f2f2f2";
        }
        else
        {
            rowCol="#ffffff";
        }
        out.print("<TD bgcolor='"+rowCol+"'>" + resultSet.getString(i));
    }
    out.print("<TD bgcolor='"+rowCol+"'>"
            + "<a href='editForm.jsp?action=edit&eId=" + resultSet.getString(1)+"'>Edit</a> | <a href='CRUD.bsr?action=delete&eId=" + resultSet.getString(1) + "' onClick='return doConfirmDel();'>Delete</a>");
    out.println();
}

if(row==0)
{
    out.println("<tr><th colspan="+(columnCount+2)+"><h1>No Record Found...!</h1></th></tr>");
}

out.println("<TR><TD colspan="+(columnCount+2)+" align='center'>");
out.println("<hr><form><input type='button' value='Home' onclick='doHome();'></form></td></tr>");
out.println("</TABLE>");
out.println("</center></html>");

  }
  catch(Exception ex)
  {
   System.err.println("Error with input: " + ex);
  }
 }//showTable
 
} // end of class