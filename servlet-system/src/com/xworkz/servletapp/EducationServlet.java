package com.xworkz.servletapp;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet (urlPatterns = "/education",loadOnStartup = 1)
public class EducationServlet extends GenericServlet {
    public EducationServlet(){
        System.out.println("created PersonalInformation....");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

    }
}
