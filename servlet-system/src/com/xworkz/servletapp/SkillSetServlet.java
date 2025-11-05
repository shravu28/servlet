package com.xworkz.servletapp;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/skillset",loadOnStartup = 1)
public class SkillSetServlet extends GenericServlet {
    public SkillSetServlet(){
        System.out.println("created SkillSetServlet......");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

    }
}
