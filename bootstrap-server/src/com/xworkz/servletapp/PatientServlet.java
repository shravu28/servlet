package com.xworkz.servletapp;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/patient",loadOnStartup = 1)
public class PatientServlet extends GenericServlet {
    public PatientServlet(){
        System.out.println("created PatientServlet...");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        String id = servletRequest.getParameter("id");
        String name = servletRequest.getParameter("name");
        String age = servletRequest.getParameter("age");
        String gender = servletRequest.getParameter("gender");
        String bloodgroup = servletRequest.getParameter("bloodgroup");
        String phone = servletRequest.getParameter("phone");
        String address = servletRequest.getParameter("address");
        String disease = servletRequest.getParameter("disease");
        String date = servletRequest.getParameter("date");
        String doctor = servletRequest.getParameter("doctor");

        System.out.println(id);
        System.out.println(name);
        System.out.println(age);
        System.out.println(gender);
        System.out.println(bloodgroup);
        System.out.println(phone);
        System.out.println(address);
        System.out.println(disease);
        System.out.println(date);
        System.out.println(doctor);

    }

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }
}
