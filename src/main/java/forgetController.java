import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import service.*;

@WebServlet("/forget")
public class forgetController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		if (request.getSession(false) != null && request.getSession(false).getAttribute("account") != null) {
			response.sendRedirect(request.getContextPath() + "/waiting");
			return;
		}


		Cookie[] cookies = request.getCookies();
		if (cookies != null) {
			for (Cookie cookie : cookies) {
				if ("username".equals(cookie.getName()) || "email".equals(cookie.getName())) {
					response.sendRedirect(request.getContextPath() + "/waiting");
					return;
				}
			}
		}
		request.getRequestDispatcher("views/forget.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String email = request.getParameter("email");
		String alertMsg = "";
		userDao UserDao = new userDaoImpl();
		if (UserDao.checkExistEmail(email)) {
			String otp = String.valueOf((int) (Math.random() * 900000) + 100000);

			request.getSession().setAttribute("otp", otp);
			request.getSession().setAttribute("email", email);
			request.getSession().setAttribute("otpTime", System.currentTimeMillis());

			service.EmailService.sendOtp(email, otp);

			request.getRequestDispatcher("views/verify.jsp").forward(request, response);
		} else {
			alertMsg = "Tài khoản hoặc mật khẩu không đúng";
			request.setAttribute("alert", alertMsg);
			request.getRequestDispatcher("views/forget.jsp").forward(request, response);
		}
	}
}
