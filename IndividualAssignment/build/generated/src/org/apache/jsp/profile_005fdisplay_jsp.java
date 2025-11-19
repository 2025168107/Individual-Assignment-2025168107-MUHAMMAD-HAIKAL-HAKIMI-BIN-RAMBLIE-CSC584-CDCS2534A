package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class profile_005fdisplay_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html; charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <title>Your Profile</title>\n");
      out.write("    <style>\n");
      out.write("        body {\n");
      out.write("            margin: 0;\n");
      out.write("            padding: 0;\n");
      out.write("            font-family: \"Segoe UI\", Tahoma, sans-serif;\n");
      out.write("            background: linear-gradient(to bottom right, #c9e6ff, #f2f7ff);\n");
      out.write("            min-height: 100vh;\n");
      out.write("            display: flex;\n");
      out.write("            align-items: center;\n");
      out.write("            justify-content: center;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .card {\n");
      out.write("            max-width: 650px;\n");
      out.write("            background: white;\n");
      out.write("            margin: 20px;\n");
      out.write("            padding: 35px 30px;\n");
      out.write("            border-radius: 12px;\n");
      out.write("            box-shadow: 0 8px 20px rgba(0,0,0,0.12);\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        h2 {\n");
      out.write("            text-align: center;\n");
      out.write("            color: #2a4d8f;\n");
      out.write("            margin-bottom: 25px;\n");
      out.write("            font-size: 26px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .row {\n");
      out.write("            margin-bottom: 18px;\n");
      out.write("            padding-bottom: 10px;\n");
      out.write("            border-bottom: 1px solid #e8e8e8;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .label {\n");
      out.write("            font-size: 15px;\n");
      out.write("            font-weight: bold;\n");
      out.write("            color: #445b7c;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .value {\n");
      out.write("            display: block;\n");
      out.write("            font-size: 17px;\n");
      out.write("            margin-top: 3px;\n");
      out.write("            color: #222;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .back-btn {\n");
      out.write("            display: block;\n");
      out.write("            width: 200px;\n");
      out.write("            margin: 25px auto 0;\n");
      out.write("            padding: 12px;\n");
      out.write("            text-align: center;\n");
      out.write("            background: #2a4d8f;\n");
      out.write("            color: white;\n");
      out.write("            text-decoration: none;\n");
      out.write("            border-radius: 6px;\n");
      out.write("            font-size: 15px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .back-btn:hover {\n");
      out.write("            background: #1c3863;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("\n");

    String name = (String) session.getAttribute("profileName");
    String studentId = (String) session.getAttribute("profileStudentId");
    String program = (String) session.getAttribute("profileProgram");
    String email = (String) session.getAttribute("profileEmail");
    String hobbies = (String) session.getAttribute("profileHobbies");
    String intro = (String) session.getAttribute("profileIntroduction");

      out.write("\n");
      out.write("\n");
      out.write("<div class=\"card\">\n");
      out.write("    <h2>Profile Summary</h2>\n");
      out.write("\n");
      out.write("    <div class=\"row\">\n");
      out.write("        <span class=\"label\">Full Name</span>\n");
      out.write("        <span class=\"value\">");
      out.print( name != null ? name : "Not Provided" );
      out.write("</span>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <div class=\"row\">\n");
      out.write("        <span class=\"label\">Student ID</span>\n");
      out.write("        <span class=\"value\">");
      out.print( studentId != null ? studentId : "Not Provided" );
      out.write("</span>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <div class=\"row\">\n");
      out.write("        <span class=\"label\">Program</span>\n");
      out.write("        <span class=\"value\">");
      out.print( program != null ? program : "Not Provided" );
      out.write("</span>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <div class=\"row\">\n");
      out.write("        <span class=\"label\">Email</span>\n");
      out.write("        <span class=\"value\">");
      out.print( email != null ? email : "Not Provided" );
      out.write("</span>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <div class=\"row\">\n");
      out.write("        <span class=\"label\">Hobbies</span>\n");
      out.write("        <span class=\"value\">");
      out.print( hobbies != null ? hobbies : "Not Provided" );
      out.write("</span>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <div class=\"row\">\n");
      out.write("        <span class=\"label\">About Me</span>\n");
      out.write("        <span class=\"value\">");
      out.print( intro != null ? intro : "Not Provided" );
      out.write("</span>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <a href=\"index.html\" class=\"back-btn\">← Back to Form</a>\n");
      out.write("</div>\n");
      out.write("\n");
      out.write("</body>\n");
      out.write("</html>");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
