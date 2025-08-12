<%@ page import="java.util.List,com.elm.model.LeaveRequest,com.elm.model.Employee" %>
<%
    Employee user = (Employee) session.getAttribute("user");
    if (user==null || !"ADMIN".equals(user.getRole())) { response.sendRedirect("login.jsp"); }
    List<LeaveRequest> leaves = (List<LeaveRequest>) request.getAttribute("leaves");
%>
<html><body class="container mt-3">
<h3>Admin Dashboard - <%= user.getName()%></h3>
<a href="main?action=view">Refresh</a> | <a href="main?action=logout">Logout</a>
<hr>
<h4>Pending Leaves</h4>
<table class="table table-sm">
<tr><th>ID</th><th>Emp ID</th><th>Start</th><th>End</th><th>Reason</th><th>Action</th></tr>
<% if (leaves!=null) for (LeaveRequest l: leaves) { %>
<tr>
<td><%= l.getId() %></td>
<td><%= l.getEmployeeId() %></td>
<td><%= l.getStartDate() %></td>
<td><%= l.getEndDate() %></td>
<td><%= l.getReason() %></td>
<td>
<form method="post" action="main" style="display:inline;">
    <input type="hidden" name="action" value="decide">
    <input type="hidden" name="leaveId" value="<%= l.getId()%>">
    <button name="decision" value="approve" class="btn btn-success btn-sm">Approve</button>
</form>
<form method="post" action="main" style="display:inline;">
    <input type="hidden" name="action" value="decide">
    <input type="hidden" name="leaveId" value="<%= l.getId()%>">
    <button name="decision" value="reject" class="btn btn-danger btn-sm">Reject</button>
</form>
</td>
</tr>
<% } %>
</table>
</body></html>
