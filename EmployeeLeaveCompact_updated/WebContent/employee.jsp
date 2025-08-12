<%@ page import="java.util.List,com.elm.model.LeaveRequest,com.elm.model.Employee" %>
<%
    Employee user = (Employee) session.getAttribute("user");
    if (user==null) { response.sendRedirect("login.jsp"); }
    List<LeaveRequest> leaves = (List<LeaveRequest>) request.getAttribute("leaves");
%>
<html><body class="container mt-3">
<h3>Welcome, <%= user.getName() %></h3>
<a href="main?action=view">Refresh Leaves</a> | <a href="main?action=logout">Logout</a>
<hr>
<h4>Apply Leave</h4>
<form method="post" action="main">
    <input type="hidden" name="action" value="apply">
    Start: <input type="date" name="startDate" required>
    End: <input type="date" name="endDate" required>
    <br>
    Reason:<br><textarea name="reason"></textarea><br>
    <button class="btn btn-success btn-sm">Apply</button>
</form>
<hr>
<h4>My Leaves</h4>
<table class="table table-sm">
<tr><th>ID</th><th>Start</th><th>End</th><th>Reason</th><th>Status</th></tr>
<% if (leaves!=null) for (LeaveRequest l: leaves) { %>
<tr>
<td><%= l.getId() %></td>
<td><%= l.getStartDate() %></td>
<td><%= l.getEndDate() %></td>
<td><%= l.getReason() %></td>
<td><%= l.getStatus() %></td>
</tr>
<% } %>
</table>
</body></html>
