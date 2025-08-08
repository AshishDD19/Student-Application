package in.pentagon.studentapp.servlet;

import java.io.IOException;

import in.pentagon.studentapp.dao.StudentDAO;
import in.pentagon.studentapp.dao.StudentDAOImpl;
import in.pentagon.studentapp.dto.Student;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/update")
public class Update  extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession(false);
//		System.out.println(session.getAttribute("loginSuccess"));
		if(session.getAttribute("loginSuccess") != null) {
			Student s = (Student) session.getAttribute("loginSuccess");
		
			StudentDAO sdao = new StudentDAOImpl();
			s.setName(req.getParameter("name"));
			s.setPhone(Long.parseLong(req.getParameter("phone")) );
			s.setMail(req.getParameter("mail"));
			s.setBranch(req.getParameter("branch"));
			s.setLoc(req.getParameter("loc"));

			boolean res = sdao.updateStudent(s);
			if(res) {
				req.setAttribute("success", "Account updated successfully");
				RequestDispatcher rd = req.getRequestDispatcher("dashboard.jsp");
				rd.forward(req, resp);		
			}else {
				req.setAttribute("error", "Unable to update the account...!");
				RequestDispatcher rd = req.getRequestDispatcher("update.jsp");
				rd.forward(req, resp);
			}
		}else {

			req.setAttribute("error", "Session expired!");
			RequestDispatcher rd = req.getRequestDispatcher("login.jsp");
			rd.forward(req, resp);
		}
	}

}
