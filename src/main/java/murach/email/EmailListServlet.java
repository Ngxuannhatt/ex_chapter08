package murach.email;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

import murach.business.Survey;
import murach.business.User;
import murach.data.UserIO;

import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Calendar;
//import murach.data.UserDB;

public class EmailListServlet extends HttpServlet  {
    GregorianCalendar currentDate = new GregorianCalendar();
    int currentYear = currentDate.get(Calendar.YEAR);

    @Override

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("currentYear", currentYear);

        String url = "/index.jsp";

        // get current action
        String action = request.getParameter("action");
        System.out.println("EmailListServlet - action: " + action);
        log("EmailListServlet - action: " + action);

        Date currentDate = new Date();
        request.setAttribute("currentDate", currentDate);

        if (action == null) {
            action = "join";  // default action
        }
        // perform action and set URL to appropriate page
        if (action.equals("join")) {
            url = "/index.jsp";    // the "join" page
        }
        else if (action.equals("add")) {
            // get parameters from the request
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");
            String dateOfBirth = request.getParameter("dateOfBirth");
            String heardFrom = request.getParameter("heardFrom");
            String wantsUpdates = request.getParameter("wantsUpdates");
            String contactVia = request.getParameter("contactVia");


            // store data in User object and save User object in db
            User user = new User(firstName, lastName, email, dateOfBirth);
            // Ghi user vào file và đọc lại toàn bộ danh sách users
            ServletContext sc = getServletContext();
            String path = sc.getRealPath("/WEB-INF/EmailList.txt");
            UserIO.add(user, path);
            ArrayList<User> users = UserIO.getUsers(path);

            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            session.setAttribute("users", users);
            Survey survey= new Survey(user,heardFrom, wantsUpdates, contactVia);
//            UserDB.insert(user);

            // set User object in request object and set URL
//            request.setAttribute("survey", survey);
            url = "/thanks.jsp";   // the "thanks" page
        }

        // forward request and response objects to specified URL
        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}

