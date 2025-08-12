package com.elm.servlet;

import com.elm.util.DBUtil;
import com.elm.model.Employee;
import com.elm.model.LeaveRequest;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/main")
public class MainServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("login".equals(action)) doLogin(req, resp);
            else if ("apply".equals(action)) doApply(req, resp);
            else if ("decide".equals(action)) doDecide(req, resp);
            else if ("logout".equals(action)) doLogout(req, resp);
            else resp.sendRedirect("login.jsp");
        } catch (Exception e) { throw new ServletException(e); }
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("view".equals(action)) doView(req, resp);
            else if ("logout".equals(action)) doLogout(req, resp);
            else resp.sendRedirect("login.jsp");
        } catch (Exception e) { throw new ServletException(e); }
    }

    private void doLogin(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT id,name,email,role FROM employees WHERE email=? AND password=?");
        ps.setString(1,email); ps.setString(2,password);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            Employee emp = new Employee(rs.getInt("id"), rs.getString("name"), rs.getString("email"), rs.getString("role"));
            req.getSession().setAttribute("user", emp);
            if ("ADMIN".equals(emp.getRole())) resp.sendRedirect("admin.jsp");
            else resp.sendRedirect("employee.jsp");
        } else {
            DBUtil.close(rs, ps, conn);
            req.setAttribute("error","Invalid credentials");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }
    }

    private void doApply(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        HttpSession s = req.getSession(false); if (s==null) { resp.sendRedirect("login.jsp"); return; }
        Employee u = (Employee) s.getAttribute("user"); if (u==null) { resp.sendRedirect("login.jsp"); return; }
        Date sd = Date.valueOf(req.getParameter("startDate"));
        Date ed = Date.valueOf(req.getParameter("endDate"));
        String reason = req.getParameter("reason");
        Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("INSERT INTO leave_requests(employee_id,start_date,end_date,reason) VALUES(?,?,?,?)");
        ps.setInt(1,u.getId()); ps.setDate(2,sd); ps.setDate(3,ed); ps.setString(4,reason);
        ps.executeUpdate();
        DBUtil.close(null, ps, conn);
        resp.sendRedirect("employee.jsp?msg=applied");
    }

    private void doView(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        HttpSession s = req.getSession(false); if (s==null) { resp.sendRedirect("login.jsp"); return; }
        Employee u = (Employee) s.getAttribute("user");
        if (u==null) { resp.sendRedirect("login.jsp"); return; }
        Connection conn = DBUtil.getConnection();
        PreparedStatement ps;
        if ("ADMIN".equals(u.getRole())) {
            ps = conn.prepareStatement("SELECT * FROM leave_requests WHERE status='PENDING' ORDER BY applied_at DESC");
        } else {
            ps = conn.prepareStatement("SELECT * FROM leave_requests WHERE employee_id=? ORDER BY applied_at DESC");
            ps.setInt(1, u.getId());
        }
        ResultSet rs = ps.executeQuery();
        List<LeaveRequest> list = new ArrayList<>();
        while (rs.next()) {
            LeaveRequest l = new LeaveRequest();
            l.setId(rs.getInt("id"));
            l.setEmployeeId(rs.getInt("employee_id"));
            l.setStartDate(rs.getDate("start_date"));
            l.setEndDate(rs.getDate("end_date"));
            l.setReason(rs.getString("reason"));
            l.setStatus(rs.getString("status"));
            list.add(l);
        }
        req.setAttribute("leaves", list);
        DBUtil.close(rs, ps, conn);
        if ("ADMIN".equals(u.getRole())) req.getRequestDispatcher("admin.jsp").forward(req, resp);
        else req.getRequestDispatcher("employee.jsp").forward(req, resp);
    }

    private void doDecide(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        HttpSession s = req.getSession(false); if (s==null) { resp.sendRedirect("login.jsp"); return; }
        Employee u = (Employee) s.getAttribute("user"); if (u==null || !"ADMIN".equals(u.getRole())) { resp.sendRedirect("login.jsp"); return; }
        int leaveId = Integer.parseInt(req.getParameter("leaveId"));
        String action = req.getParameter("decision");
        String status = "REJECT".equalsIgnoreCase(action) ? "REJECTED" : "APPROVED";
        Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("UPDATE leave_requests SET status=?, decided_by=?, decided_at=CURRENT_TIMESTAMP WHERE id=?");
        ps.setString(1,status); ps.setInt(2, u.getId()); ps.setInt(3, leaveId);
        ps.executeUpdate();
        DBUtil.close(null, ps, conn);
        resp.sendRedirect("main?action=view");
    }

    private void doLogout(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession s = req.getSession(false); if (s!=null) s.invalidate();
        resp.sendRedirect("login.jsp");
    }
}
