<html>
<head>
    <title>Edit Page</title>
    <LINK REL="STYLESHEET" HREF="myCss.css" TYPE="text/css">
    <script type="text/javascript" src="myJs.js"></script>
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
</head>

<%@page import="java.sql.*"%>
<%!
 String className = "com.mysql.jdbc.Driver";
 String url = "jdbc:mysql://localhost:3306/wtad";
 String user = "root";
 String password = "";
 String f1, f2, f3, f4, f5;
 Connection con;
 Statement stm;
 ResultSet rs;
%>
<body>
<%
  try {
      Class.forName(className);
      con = DriverManager.getConnection(url, user, password);

      String sql = "SELECT * FROM Product where item_id=" + request.getParameter("eId");
      stm = con.createStatement();
      rs = stm.executeQuery(sql);

      rs.next();
      f1 = String.valueOf(rs.getInt(1));
      f2 = rs.getString(2);
      f3 = String.valueOf(rs.getInt(3));
      f4 = String.valueOf(rs.getInt(4));
      f5 = rs.getString(5);
  } catch(Exception e) {
      out.println("" + e);
  }
%>

<center>
    <h1>Edit Product</h1>
    <div id="f1" align="center">
        <form method="POST" action="CRUD.bsr">
            <table align="center">
                <tr>
                    <td colspan=2 align="center">Product <hr></td>
                </tr>

                <tr>
                    <td>Id:</td>
                    <td><input type="text" name="Id" value="<%=f1%>" readonly></td>
                </tr>

                <tr>
                    <td>Product name:</td>
                    <td><input type="text" name="Name" value="<%=f2%>"></td>
                </tr>

                <tr>
                    <td>Product price:</td>
                    <td><input type="text" name="Price" value="<%=f3%>"></td>
                </tr>

                <tr>
                    <td>Item quantity:</td>
                    <td><input type="text" name="Quantity" value="<%=f4%>"></td>
                </tr>

                <tr>
                    <td>Expiry Date:</td>
                    <td><input type="date" name="Date" value="<%=f5%>"></td>
                </tr>

                <tr>
                    <td colspan=2 align="center">
                        <hr>
                        <input type="hidden" name="action" value="update">
                        <input type="submit" value="Update">
                        <input type="button" value="Display" onclick="doDisplay();">
                        <input type="button" value="Search" onclick="doSearch();">
                        <input type="button" value="Home" onclick="doHome();">
                    </td>
                </tr>
            </table>
        </form>
    </div>
</center>
</body>
</html>