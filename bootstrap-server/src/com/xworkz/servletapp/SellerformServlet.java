package com.xworkz.servletapp;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/sellerform",loadOnStartup = 1)
public class SellerformServlet extends GenericServlet {
    public SellerformServlet(){
        System.out.println("created SellerformServlet......");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        String sellerId = servletRequest.getParameter("sellerId");
        String name = servletRequest.getParameter("name");
        String contact = servletRequest.getParameter("contact");
        String email = servletRequest.getParameter("email");
        String address = servletRequest.getParameter("address");
        String propertyType = servletRequest.getParameter("propertyType");
        String area = servletRequest.getParameter("area");
        String price = servletRequest.getParameter("price");
        String year = servletRequest.getParameter("year");
        String remarks = servletRequest.getParameter("remarks");


        System.out.println(sellerId);
        System.out.println(name);
        System.out.println(contact);
        System.out.println(email);
        System.out.println(address);
        System.out.println(propertyType);
        System.out.println(area);
        System.out.println(price);
        System.out.println(year);
        System.out.println(remarks);
    }

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }
}
