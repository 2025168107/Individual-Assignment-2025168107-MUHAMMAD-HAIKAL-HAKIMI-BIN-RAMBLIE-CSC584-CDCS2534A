import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        session.setAttribute("profileName", request.getParameter("name"));
        session.setAttribute("profileStudentId", request.getParameter("studentId"));
        session.setAttribute("profileProgram", request.getParameter("program"));
        session.setAttribute("profileEmail", request.getParameter("email"));
        session.setAttribute("profileHobbies", request.getParameter("hobbies"));
        session.setAttribute("profileIntroduction", request.getParameter("introduction"));

        response.sendRedirect("profile_display.jsp");
    }
}