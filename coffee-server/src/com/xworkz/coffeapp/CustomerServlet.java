package com.xworkz.coffeapp;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = "/CustomerServlet",loadOnStartup = 1)
public class CustomerServlet extends HttpServlet {
    public CustomerServlet(){
        System.out.println("created CustomerServlet.......");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        System.out.println("Running doPost in Customer servlet");

        String name=req.getParameter("name");
        String mobile=req.getParameter("mobile");
        String flavour=req.getParameter("flavour");
        String qty=req.getParameter("qty");
        String pay=req.getParameter("pay");

        req.setAttribute("name",name);
        req.setAttribute("mobile",mobile);
        req.setAttribute("flavour",flavour);
        req.setAttribute("qty",qty);
        req.setAttribute("pay",pay);

        req.getRequestDispatcher("Customer.jsp").forward(req,resp);
        System.out.println("after request forward");
    }
}
