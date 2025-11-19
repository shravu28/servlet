package com.xworkz.coffeapp;

import com.xworkz.dto.CoffeeDto;
import com.xworkz.impl.Coffeservice;
import com.xworkz.service.CoffeServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = "/CoffeServlet",loadOnStartup = 1)
public class CoffeServlet extends HttpServlet {
    public CoffeServlet(){
        System.out.println("created CoffeServlet.....");
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        System.out.println("Running doPost in CoffeServlet");

        String type=req.getParameter("type");
        String price=req.getParameter("price");
        String quantity=req.getParameter("quantity");
        String farmer=req.getParameter("farmer");
        String location=req.getParameter("location");


        req.setAttribute("type",type);
        req.setAttribute("price",price);
        req.setAttribute("quantity",quantity);
        req.setAttribute("farmer",farmer);
        req.setAttribute("location",location);

        CoffeeDto coffeeDto=new CoffeeDto(type,price,quantity,farmer,location);
        System.out.println("CoffeeDyo --->"+coffeeDto);

        Coffeservice coffeservice=new CoffeServiceImpl();
        coffeservice.validateAndSave((coffeeDto));

        System.out.println(coffeeDto.toString());


        req.getRequestDispatcher("Coffe.jsp").forward(req,resp);
        System.out.println("after request forward");


    }
}
