
<%@ page import="java.util.List" %>
<%
    List<String[]> applications =
        (List<String[]>) request.getAttribute("applications");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>My Applications - JobConnect</title>
    <link rel="stylesheet"
          href="<%= request.getContextPath() %>/css/style.css">
    <style>
        .applications-container {
            max-width: 1000px;
            margin: 40px auto;
            padding: 20px;
        }
        .application-card {
            background: white;
            padding: 20px;
            margin: 15px 0;
            border-radius: 10px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        }
        .status {
            font-weight: bold;
            color: #2563eb;
        }
    </style>
</head>
<body>

<div class="applications-container">
    <h1>My Applications</h1>
    <p>Track the status of jobs you have applied for.</p>

    <% if (applications == null || applications.isEmpty()) { %>
        <p>You have not applied for any jobs yet.</p>
    <% } else {
        for (String[] app : applications) { %>

        <div class="application-card">
            <h3><%= app[1] %></h3>
            <p>Application ID: <%= app[0] %></p>
            <p>Status: <span class="status"><%= app[2] %></span></p>
            <p>Applied on: <%= app[3] %></p>
        </div>

    <%  }
       } %>

    <a href="<%= request.getContextPath() %>/index.html">
        Back to Home
    </a>
</div>

</body>
</html>
