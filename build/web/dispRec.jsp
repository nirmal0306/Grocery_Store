<HTML>  
<HEAD>  
<TITLE>Display</TITLE>  
<link REL="STYLESHEET" HREF="myCss.css" TYPE="text/css">
<style>
    h1 {
        margin-top: 50px;
        font-family: Arial, sans-serif;
        color: #f57c00;
        text-shadow: 2px 2px 4px rgba(0,0,0,0.2);
    }

    body {
        background-color: #f2f2f2;
        font-family: Arial, sans-serif;
        color: #333;
    }

    div.abc {
        margin: 20px auto;
        margin-left: 60px;
        padding: 30px;
        width: 25%;
        background-color: white;
        border-radius: 10px;
        box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
    }

    .form-group {
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-bottom: 15px;
    }

    .form-group label {
        margin-right: 10px;
        width: 40%;
    }

    input[type="text"], select {
        width: 60%;
        padding: 8px;
        border-radius: 5px;
        border: 1px solid #ccc;
    }

    input[type="submit"] {
        background-color: #f57c00;
        color: white;
        border: none;
        padding: 10px 20px;
        cursor: pointer;
        border-radius: 5px;
        transition: background-color 0.3s;
    }

    input[type="submit"]:hover {
        background-color: #e65100;
    }

    center {
        margin-top: 20px;
    }

</style>
</HEAD>  
<body>
    <h1 class="h1" align="center">Sun Town Grocery Store</h1>
    <div class="abc" id="f1">
        <br>
        <center>
            <%@ page import="java.sql.*"%>

            <FORM METHOD="get" ACTION="CRUD.bsr">
                <%
                  try {
                      Class.forName("com.mysql.jdbc.Driver");
                      Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/wtad", "root","");
                      Statement statement = connection.createStatement();
                      ResultSet resultSet = statement.executeQuery("select * from product where 1=2");
                      ResultSetMetaData resultSetMetaData = resultSet.getMetaData();
                      int columnCount = resultSetMetaData.getColumnCount();
                     
                      out.println("<div class='form-group'>");
                      out.println("<label>Search by:</label>");
                      out.println("<select name='fldName'>");
                      for(int i = 1; i <= columnCount; i++) {
                          out.print("<option value='" + resultSetMetaData.getColumnName(i) +"' >" + resultSetMetaData.getColumnName(i) + "</option>");
                      }
                      out.println("</select>");
                      out.println("</div>");
                  } catch(Exception ex) {
                      out.println("Error with input: " + ex);
                  }
                %>

                <div class="form-group">
                    <label for="fldVal">Value:</label>
                    <input type="text" name="fldVal" id="fldVal" />
                </div>
                
                <input type="hidden" name="action" value="display" />
                <br><br>
                <input type="submit" value="Show Result" />
            </FORM>
        </center>
    </div>
</body>
</HTML>
