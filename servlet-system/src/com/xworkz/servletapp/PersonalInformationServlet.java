package com.xworkz.servletapp;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;


@WebServlet(urlPatterns = "/personal",loadOnStartup = 1)
public class PersonalInformationServlet extends GenericServlet {
    public PersonalInformationServlet(){
        System.out.println("created PersonalInformation....");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running service.......GeneralServlet");
    }
    @Override
    public void init(ServletConfig config)throws ServletException {
        super.init(config);
    }
}
