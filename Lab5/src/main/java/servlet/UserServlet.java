package servlet;

import dao.UserDAO;
import entity.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * BÀI 4: Servlet xử lý các hành động quản lý User
 * Các route:
 *   GET  /user/index      → Hiển thị danh sách
 *   GET  /user/edit/{id}  → Hiển thị user lên form
 *   POST /user/create     → Thêm user mới
 *   POST /user/update     → Cập nhật user
 *   POST /user/delete     → Xóa user
 */
@WebServlet("/user/*")
public class UserServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            pathInfo = "/index";
        }

        if (pathInfo.equals("/index")) {
            // Hiển thị danh sách user
            List<User> users = userDAO.findAll();
            request.setAttribute("items", users);
            request.getRequestDispatcher("/user.jsp").forward(request, response);

        } else if (pathInfo.startsWith("/edit/")) {
            // Lấy id từ URL: /edit/{id}
            String id = pathInfo.substring(6);
            User user = userDAO.findById(id);
            List<User> users = userDAO.findAll();
            request.setAttribute("items", users);
            request.setAttribute("form", user);  // đưa user lên form
            request.getRequestDispatcher("/user.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String pathInfo = request.getPathInfo();
        if (pathInfo == null) pathInfo = "/";

        if (pathInfo.equals("/create")) {
            // Thêm user mới
            User user = getUserFromRequest(request);
            userDAO.create(user);
            response.sendRedirect(request.getContextPath() + "/user/index");

        } else if (pathInfo.equals("/update")) {
            // Cập nhật user
            User user = getUserFromRequest(request);
            userDAO.update(user);
            response.sendRedirect(request.getContextPath() + "/user/index");

        } else if (pathInfo.equals("/delete")) {
            // Xóa user
            String id = request.getParameter("id");
            userDAO.remove(id);
            response.sendRedirect(request.getContextPath() + "/user/index");
        }
    }

    // Đọc thông tin user từ form request
    private User getUserFromRequest(HttpServletRequest request) {
        String id       = request.getParameter("id");
        String password = request.getParameter("password");
        String fullname = request.getParameter("fullname");
        String email    = request.getParameter("email");
        boolean admin   = "true".equals(request.getParameter("admin"));
        return new User(id, password, email, fullname, admin);
    }
}
