import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/verify")
public class emailVerifyController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (request.getSession(false) != null && request.getSession(false).getAttribute("email") != null) {
            request.getRequestDispatcher("views/verify.jsp").forward(request, response);
        } else {

            response.sendRedirect(request.getContextPath() + "/forget");
        }
    }


    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String otpInput = request.getParameter("otp");
        String otpSession = (String) request.getSession().getAttribute("otp");
        Long otpTime = (Long) request.getSession().getAttribute("otpTime");
        String alertMsg="";
        long now = System.currentTimeMillis();
        if (otpTime == null || (now - otpTime) > 5 * 60 * 1000) {
            response.getWriter().println("⚠️ OTP đã hết hạn!");
            return;
        }

        if (otpSession != null && otpSession.equals(otpInput)) {
        	request.getRequestDispatcher("views/reset.jsp").forward(request, response);
        } else {
            alertMsg = "OTP không đúng!";
			request.setAttribute("alert", alertMsg);
			request.getRequestDispatcher("views/verify.jsp").forward(request, response);
        }
    }
}
