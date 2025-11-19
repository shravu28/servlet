package com.xworkz.bubbleapp;

import com.xworkz.bubbleapp.dto.SurveyServletDto;
import com.xworkz.bubbleapp.impl.SurveyServletService;
import com.xworkz.bubbleapp.service.SurveyServletImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = "/SurveyServlet",loadOnStartup = 1)
public class SurveyServlet extends HttpServlet {
    public SurveyServlet(){
        System.out.println(" Created SurveyServlet.....");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


        System.out.println("Running doPost in SurveyServlet");

        String name=req.getParameter("name");
        String occupation=req.getParameter("occupation");
        String education=req.getParameter("education");
        String nativePlace=req.getParameter("nativePlace");
        String bikeNo=req.getParameter("bikeNo");
        String carNo = req.getParameter("carNo");
        String mobile = req.getParameter("mobile");
        String aadhar = req.getParameter("aadhar");
        String pan = req.getParameter("pan");
        String voterId = req.getParameter("voterId");
        String passport = req.getParameter("passport");
        String ration = req.getParameter("ration");
        String income = req.getParameter("income");
        String bankAccount = req.getParameter("bankAccount");
        String fatherName = req.getParameter("fatherName");
        String motherName = req.getParameter("motherName");
        String married = req.getParameter("married");
        String WifeHusband = req.getParameter("WifeHusband");
        String children = req.getParameter("children");
        String cycles = req.getParameter("cycles");
        String familyMembers = req.getParameter("familyMembers");
        String insuranceCompany = req.getParameter("insuranceCompany");
        String insuranceNo = req.getParameter("insuranceNo");
        String laptopModel = req.getParameter("laptopModel");
        String tvModel = req.getParameter("tvModel");
        String landAcres = req.getParameter("landAcres");
        String sites = req.getParameter("sites");
        String rtcNo = req.getParameter("rtcNo");
        String taxesPaid = req.getParameter("taxesPaid");
        String govtEmployee = req.getParameter("govtEmployee");
        String disabled = req.getParameter("disabled");
        String caste = req.getParameter("caste");
        String religion = req.getParameter("religion");
        String motherTongue = req.getParameter("motherTongue");
        String age = req.getParameter("age");
        String dob = req.getParameter("dob");
        String diseases = req.getParameter("diseases");
        String height = req.getParameter("height");
        String weight = req.getParameter("weight");
        String complexion = req.getParameter("complexion");
        String bloodGroup = req.getParameter("bloodGroup");
        String shoeSize = req.getParameter("shoeSize");
        String noShoes = req.getParameter("noShoes");
        String friendName = req.getParameter("friendName");
        String electricBill = req.getParameter("electricBill");
        String waterBill = req.getParameter("waterBill");
        String ownerName = req.getParameter("ownerName");
        String crop = req.getParameter("crop");
        String loanNo = req.getParameter("loanNo");
        String loanBalance = req.getParameter("loanBalance");
        String loanType = req.getParameter("loanType");
        String gold = req.getParameter("gold");
        String silver = req.getParameter("silver");
        String petName = req.getParameter("petName");
        String cows = req.getParameter("cows");
        String shares = req.getParameter("shares");




        req.setAttribute("name",name);
        req.setAttribute("occupation",occupation);
        req.setAttribute("education",education);
        req.setAttribute("nativePlace",nativePlace);
        req.setAttribute("bikeNo",bikeNo);
        req.setAttribute("carNo",carNo);
        req.setAttribute("mobile",mobile);
        req.setAttribute("aadhar",aadhar);
        req.setAttribute("pan",pan);
        req.setAttribute("voterId",voterId);
        req.setAttribute("passport",passport);
        req.setAttribute("ration",ration);
        req.setAttribute("income",income);
        req.setAttribute("bankAccount",bankAccount);
        req.setAttribute("fatherName",fatherName);
        req.setAttribute("motherName",motherName);
        req.setAttribute("married",married);
        req.setAttribute("WifeHusband",WifeHusband);
        req.setAttribute("children",children);
        req.setAttribute("cycles",cycles);
        req.setAttribute("familyMembers",familyMembers);
        req.setAttribute("insuranceCompany",insuranceCompany);
        req.setAttribute("insuranceNo",insuranceNo);
        req.setAttribute("laptopModel",laptopModel);
        req.setAttribute("tvModel",tvModel);
        req.setAttribute("landAcres",landAcres);
        req.setAttribute("sites",sites);
        req.setAttribute("rtcNo",rtcNo);
        req.setAttribute("taxesPaid",taxesPaid);
        req.setAttribute("govtEmployee",govtEmployee);
        req.setAttribute("disabled",disabled);
        req.setAttribute("caste",caste);
        req.setAttribute("religion",religion);
        req.setAttribute("motherTongue",motherTongue);
        req.setAttribute("age",age);
        req.setAttribute("dob",dob);
        req.setAttribute("diseases",diseases);
        req.setAttribute("height",height);
        req.setAttribute("weight",weight);
        req.setAttribute("complexion",complexion);
        req.setAttribute("bloodGroup",bloodGroup);
        req.setAttribute("shoeSize",shoeSize);
        req.setAttribute("noShoes",noShoes);
        req.setAttribute("friendName",friendName);
        req.setAttribute("electricBill",electricBill);
        req.setAttribute("waterBill",waterBill);
        req.setAttribute("ownerName",ownerName);
        req.setAttribute("crop",crop);
        req.setAttribute("loanNo",loanNo);
        req.setAttribute("loanBalance",loanBalance);
        req.setAttribute("loanType",loanType);
        req.setAttribute("gold",gold);
        req.setAttribute("silver",silver);
        req.setAttribute("petName",petName);
        req.setAttribute("cows",cows);
        req.setAttribute("shares",shares);

        SurveyServletDto surveyServletDto=new SurveyServletDto(name,occupation,education,nativePlace,bikeNo,carNo,mobile,aadhar,pan,voterId,passport,ration,income,bankAccount,fatherName,motherName,married,WifeHusband,children,cycles,familyMembers,insuranceCompany,insuranceNo,laptopModel,tvModel,landAcres,sites,rtcNo,taxesPaid,govtEmployee,disabled,caste,religion,motherTongue,age,dob,diseases,height,weight,complexion,bloodGroup,shoeSize,noShoes,friendName,electricBill,waterBill,ownerName,crop,loanNo,loanBalance,loanType,gold,silver,petName,cows,shares);

        System.out.println("SurveyServletDto --->"+surveyServletDto);

        SurveyServletService surveyServletService=new SurveyServletImpl();
        surveyServletService.validateAndSave((surveyServletDto));

        System.out.println(surveyServletDto.toString());



        req.getRequestDispatcher("SurveyServlet.jsp").forward(req,resp);
        System.out.println("after request forward");
    }
}
