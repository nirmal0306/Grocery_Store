<html>
<head>
<title>Grocery Store</title>
<LINK REL="STYLESHEET" HREF="myCss.css" TYPE="text/css">
<style>
    h1 {
        margin-top: 80px;
        font-family: Arial, sans-serif;
        color: #f57c00;
        text-shadow: 2px 2px 4px rgba(0,0,0,0.2);
    }

    body {
        background-color: #f2f2f2;
        font-family: Arial, sans-serif;
        color: #333;
    }

    div {
        margin-left: 130px;
    }

    table {
        margin-top: 30px;
        border-collapse: collapse;
        width: 70%;
        background-color: rgba(255, 255, 255, 0.9);
        border-radius: 10px;
        box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
    }

    th, td {
        padding: 12px 20px;
        text-align: left;
    }

    th {
        background-color: #f57c00;
        color: white;
        font-weight: bold;
    }

    tr:nth-child(even) {
        background-color: #f2f2f2;
    }

    tr:nth-child(odd) {
        background-color: #ffffff;
    }

    input[type="submit"], input[type="reset"], input[type="button"] {
        background-color: #f57c00;
        color: white;
        border: none;
        padding: 10px 20px;
        margin: 10px;
        cursor: pointer;
        border-radius: 5px;
        font-size: 14px;
        transition: background-color 0.3s;
    }

    input[type="submit"]:hover, input[type="reset"]:hover, input[type="button"]:hover {
        background-color: #e65100;
    }

    hr {
        border: 0;
        height: 2px;
        background-color: #f57c00;
        margin: 20px 0;
    }

    td input[type="text"], td input[type="date"] {
        width: 100%;
        padding: 8px;
        border-radius: 5px;
        border: 1px solid #ccc;
    }
</style>
<script type="text/javascript" src="myJs.js"></script>
</head>

<%@page import="java.sql.*"%>
<%!
 String className= "com.mysql.jdbc.Driver";
 String url= "jdbc:mysql://localhost:3306/wtad";
 String user= "root";
 String password= "";
 String n;
%>

<body>
<%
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
%>

<center>
    <h1>Sun Town Grocery Store</h1>
    <div id="f1" align="center">
        <form method="POST" action="CRUD.bsr" onSubmit="return frmValidate(this)">
            <table align="center" id="t1">
                <tr>
                    <td colspan=2 align="center">Product <hr></td>
                </tr>
                <tr>
                    <td>Id:</td>
                    <td><input type="text" name="Id" value="<%=n%>" readonly></td>
                </tr>
                <tr>
                    <td>Product name:</td>
                    <td><input type="text" name="Name" /></td>
                </tr>
                <tr>
                    <td>Product price:</td>
                    <td><input type="text" name="Price" onkeypress='return isNum(event)' /></td>
                </tr>
                <tr>
                    <td>Item quantity:</td>
                    <td><input type="text" name="Quantity" onkeypress='return isNum(event)' /></td>
                </tr>
                <tr>
                    <td>Expiry Date:</td>
                    <td><input type="date" name="Date" /></td>
                </tr>
                <tr>
                    <td colspan=2 align="center">
                        <hr>
                        <input type="hidden" name="action" value="add">
                        <input type="submit" value="Insert">
                        <input type="reset" value="Clear">
                        <input type="button" value="Display" onclick="doDisplay();">
                        <input type="button" value="Search" onclick="doSearch();">
                    </td>
                </tr>
            </table>
        </form>
    </div>
</center>
</body>
</html>
