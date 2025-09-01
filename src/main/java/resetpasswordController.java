import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import service.userDao;
import service.userDaoImpl;

@WebServlet("/reset")
public class resetpasswordController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (request.getSession(false) != null && request.getSession(false).getAttribute("email") != null) {
            request.getRequestDispatcher("views/reset.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/forget");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String password = request.getParameter("password");
        String confirm = request.getParameter("confirm");
        String email = (String) request.getSession().getAttribute("email");

        if (email == null) {
            response.sendRedirect(request.getContextPath() + "/forget");
            return;
        }

        if (!password.equals(confirm)) {
            request.setAttribute("error", "Mật khẩu xác nhận không khớp!");
            request.getRequestDispatcher("views/reset.jsp").forward(request, response);
            return;
        }


        userDao dao = new userDaoImpl();
        boolean updated = dao.updatePassword(email, password);

        if (updated) {
            request.getSession().removeAttribute("otp");
            request.getSession().removeAttribute("otpTime");
            request.getSession().removeAttribute("email");

            request.setAttribute("success", "Đặt lại mật khẩu thành công! Vui lòng đăng nhập lại.");
            request.getRequestDispatcher("views/reset.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Có lỗi xảy ra khi đặt lại mật khẩu.");
            request.getRequestDispatcher("views/reset.jsp").forward(request, response);
        }
    }
}
