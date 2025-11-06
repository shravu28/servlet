package com.xworkz.servletapp;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/buyerform",loadOnStartup = 1)
public class Buyerformservlet extends GenericServlet {
    public Buyerformservlet(){
        System.out.println("created Buyerformservlet......");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        String buyerId = servletRequest.getParameter("buyerId");
        String name = servletRequest.getParameter("name");
        String age = servletRequest.getParameter("age");
        String gender = servletRequest.getParameter("gender");
        String contact = servletRequest.getParameter("contact");
        String email = servletRequest.getParameter("email");
        String location = servletRequest.getParameter("location");
        String budget = servletRequest.getParameter("budget");
        String propertyType = servletRequest.getParameter("propertyType");
        String remarks = servletRequest.getParameter("remarks");


        System.out.println(buyerId);
        System.out.println(name);
        System.out.println(age);
        System.out.println(gender);
        System.out.println(contact);
        System.out.println(email);
        System.out.println(location);
        System.out.println(budget);
        System.out.println(propertyType);
        System.out.println(remarks);
    }

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }
}
