package com.xworkz.servletapp;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/drivinglicence",loadOnStartup = 1)
public class DrivingLicenseServlet extends GenericServlet {
    public DrivingLicenseServlet(){
        System.out.println("created DrivingLicense.....");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        String applicantId = servletRequest.getParameter("applicantId");
        String name = servletRequest.getParameter("name");
        String fatherName = servletRequest.getParameter("fatherName");
        String dob = servletRequest.getParameter("dob");
        String gender = servletRequest.getParameter("gender");
        String bloodGroup = servletRequest.getParameter("bloodGroup");
        String address = servletRequest.getParameter("address");
        String mobile = servletRequest.getParameter("mobile");
        String email = servletRequest.getParameter("email");
        String state = servletRequest.getParameter("state");
        String city = servletRequest.getParameter("city");
        String vehicleType = servletRequest.getParameter( "vehicleType");
        String licenseType = servletRequest.getParameter("licenseType");


        System.out.println(applicantId);
        System.out.println(name);
        System.out.println(fatherName);
        System.out.println(dob);
        System.out.println(gender);
        System.out.println(bloodGroup);
        System.out.println(address);
        System.out.println(mobile);
        System.out.println(email);
        System.out.println(state);
        System.out.println(city);
        System.out.println(vehicleType);
        System.out.println(licenseType);
    }

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }
}
