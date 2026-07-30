import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class OrderServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Order Page</title>");
        out.println("</head>");
        out.println("<body style='text-align:center;'>");
        out.println("<h1 style='color:green;'>Order Successful 🎉</h1>");
        out.println("<h2>Thank you for your order!</h2>");
        out.println("</body>");
        out.println("</html>");
    }
}
