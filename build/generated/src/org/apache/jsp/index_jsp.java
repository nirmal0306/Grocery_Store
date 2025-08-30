package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class index_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {


 String className= "com.mysql.jdbc.Driver";
 String url= "jdbc:mysql://localhost:3306/wtad";
 String user= "root";
 String password= "";
 String n;

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("<html>\n");
      out.write("<head>\n");
      out.write("<title>Grocery Store</title>\n");
      out.write("<LINK REL=\"STYLESHEET\" HREF=\"myCss.css\" TYPE=\"text/css\">\n");
      out.write("<style>\n");
      out.write("    h1 {\n");
      out.write("        margin-top: 80px;\n");
      out.write("        font-family: Arial, sans-serif;\n");
      out.write("        color: #f57c00;\n");
      out.write("        text-shadow: 2px 2px 4px rgba(0,0,0,0.2);\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    body {\n");
      out.write("        background-color: #f2f2f2;\n");
      out.write("        font-family: Arial, sans-serif;\n");
      out.write("        color: #333;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    div {\n");
      out.write("        margin-left: 130px;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    table {\n");
      out.write("        margin-top: 30px;\n");
      out.write("        border-collapse: collapse;\n");
      out.write("        width: 70%;\n");
      out.write("        background-color: rgba(255, 255, 255, 0.9);\n");
      out.write("        border-radius: 10px;\n");
      out.write("        box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    th, td {\n");
      out.write("        padding: 12px 20px;\n");
      out.write("        text-align: left;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    th {\n");
      out.write("        background-color: #f57c00;\n");
      out.write("        color: white;\n");
      out.write("        font-weight: bold;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    tr:nth-child(even) {\n");
      out.write("        background-color: #f2f2f2;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    tr:nth-child(odd) {\n");
      out.write("        background-color: #ffffff;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    input[type=\"submit\"], input[type=\"reset\"], input[type=\"button\"] {\n");
      out.write("        background-color: #f57c00;\n");
      out.write("        color: white;\n");
      out.write("        border: none;\n");
      out.write("        padding: 10px 20px;\n");
      out.write("        margin: 10px;\n");
      out.write("        cursor: pointer;\n");
      out.write("        border-radius: 5px;\n");
      out.write("        font-size: 14px;\n");
      out.write("        transition: background-color 0.3s;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    input[type=\"submit\"]:hover, input[type=\"reset\"]:hover, input[type=\"button\"]:hover {\n");
      out.write("        background-color: #e65100;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    hr {\n");
      out.write("        border: 0;\n");
      out.write("        height: 2px;\n");
      out.write("        background-color: #f57c00;\n");
      out.write("        margin: 20px 0;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    td input[type=\"text\"], td input[type=\"date\"] {\n");
      out.write("        width: 100%;\n");
      out.write("        padding: 8px;\n");
      out.write("        border-radius: 5px;\n");
      out.write("        border: 1px solid #ccc;\n");
      out.write("    }\n");
      out.write("</style>\n");
      out.write("<script type=\"text/javascript\" src=\"myJs.js\"></script>\n");
      out.write("</head>\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("<body>\n");

  Connection con;
  Statement stm;
  ResultSet rs;
  try {
   Class.forName(className);
   con = DriverManager.getConnection(url, user, password);
   String sql = "SELECT max(item_id)+1 FROM product";
   stm = con.createStatement();
   rs = stm.executeQuery(sql);
   rs.next();
   n = String.valueOf(rs.getInt(1));
   } catch(Exception e) {
   out.println(""+e);
  }

      out.write("\n");
      out.write("\n");
      out.write("<center>\n");
      out.write("    <h1>Sun Town Grocery Store</h1>\n");
      out.write("    <div id=\"f1\" align=\"center\">\n");
      out.write("        <form method=\"POST\" action=\"CRUD.bsr\" onSubmit=\"return frmValidate(this)\">\n");
      out.write("            <table align=\"center\" id=\"t1\">\n");
      out.write("                <tr>\n");
      out.write("                    <td colspan=2 align=\"center\">Product <hr></td>\n");
      out.write("                </tr>\n");
      out.write("                <tr>\n");
      out.write("                    <td>Id:</td>\n");
      out.write("                    <td><input type=\"text\" name=\"Id\" value=\"");
      out.print(n);
      out.write("\" readonly></td>\n");
      out.write("                </tr>\n");
      out.write("                <tr>\n");
      out.write("                    <td>Product name:</td>\n");
      out.write("                    <td><input type=\"text\" name=\"Name\" /></td>\n");
      out.write("                </tr>\n");
      out.write("                <tr>\n");
      out.write("                    <td>Product price:</td>\n");
      out.write("                    <td><input type=\"text\" name=\"Price\" onkeypress='return isNum(event)' /></td>\n");
      out.write("                </tr>\n");
      out.write("                <tr>\n");
      out.write("                    <td>Item quantity:</td>\n");
      out.write("                    <td><input type=\"text\" name=\"Quantity\" onkeypress='return isNum(event)' /></td>\n");
      out.write("                </tr>\n");
      out.write("                <tr>\n");
      out.write("                    <td>Expiry Date:</td>\n");
      out.write("                    <td><input type=\"date\" name=\"Date\" /></td>\n");
      out.write("                </tr>\n");
      out.write("                <tr>\n");
      out.write("                    <td colspan=2 align=\"center\">\n");
      out.write("                        <hr>\n");
      out.write("                        <input type=\"hidden\" name=\"action\" value=\"add\">\n");
      out.write("                        <input type=\"submit\" value=\"Insert\">\n");
      out.write("                        <input type=\"reset\" value=\"Clear\">\n");
      out.write("                        <input type=\"button\" value=\"Display\" onclick=\"doDisplay();\">\n");
      out.write("                        <input type=\"button\" value=\"Search\" onclick=\"doSearch();\">\n");
      out.write("                    </td>\n");
      out.write("                </tr>\n");
      out.write("            </table>\n");
      out.write("        </form>\n");
      out.write("    </div>\n");
      out.write("</center>\n");
      out.write("</body>\n");
      out.write("</html>\n");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
