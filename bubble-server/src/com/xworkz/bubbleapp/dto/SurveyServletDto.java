package com.xworkz.bubbleapp.dto;

import java.io.Serializable;
import java.util.Objects;

public class SurveyServletDto implements Serializable,Comparable<String> {

    private String name;
    private String occupation;
    private String education;
    private String nativePlace;
    private String bikeNo;
    private String carNo;
    private String mobile;
    private String aadhar;
    private String pan ;
    private String voterId;
    private String passport;
    private String ration;
    private String income;
    private String bankAccount;
    private String fatherName;
    private String motherName;
    private String married;
    private String WifeHusband;
    private String children;
    private String cycles;
    private String familyMembers;
    private String insuranceCompany;
    private String insuranceNo;
    private String laptopModel ;
    private String tvModel;
    private String landAcres ;
    private String sites;
    private String rtcNo;
    private String taxesPaid;
    private String govtEmployee;
    private String disabled;
    private String caste;
    private String religion;
    private String motherTongue;
    private String age;
    private String dob;
    private String diseases;
    private String height;
    private String weight;
    private String complexion;
    private String bloodGroup;
    private String shoeSize;
    private String  noShoes;
    private String  friendName;
    private String  electricBill;
    private String  waterBill;
    private String ownerName ;
    private String crop ;
    private String  loanNo;
    private String  loanBalance;
    private String  loanType;
    private String  gold;
    private String  silver;
    private String petName ;
    private String cows ;
    private String shares ;




    public SurveyServletDto(String name,String occupation,String education,String nativePlace,String bikeNo,String carNo,String mobile,String aadhar,String pan,String voterId,String passport ,String  ration,String income,String bankAccount,String fatherName,String motherName ,String married,String wifeHusband , String children ,String cycles,String familyMembers,String insuranceCompany,String insuranceNo,String laptopModel,String tvModel,String landAcres,String sites,String rtcNo,String taxesPaid,String govtEmployee,String disabled,String caste,String religion,String motherTongue,String age,String dob,String diseases,String height,String weight,String complexion,String bloodGroup,String shoeSize,String noShoes,String friendName,String electricBill,String waterBill,String ownerName,String crop,String loanNo,String loanBalance,String loanType,String gold,String silver,String petName,String cows,String shares )  {

        this.name=name;
        this.occupation=occupation;
        this.education=education;
        this.nativePlace=nativePlace;
        this.bikeNo=bikeNo;
        this.carNo=carNo;
        this.mobile=mobile;
        this.aadhar=aadhar;
        this.pan=pan;
        this.voterId=voterId;
        this.passport=passport;
        this.ration=ration;
        this.income=income;
        this.bankAccount=bankAccount;
        this.fatherName=fatherName;
        this.motherName=motherName;
        this.married=married;
        this.WifeHusband=WifeHusband;
        this.children=children;
        this.cycles=cycles;
        this.familyMembers=familyMembers;
        this.insuranceCompany=insuranceCompany;
        this.insuranceNo=insuranceNo;
        this.laptopModel=laptopModel;
        this.tvModel=tvModel;
        this.landAcres=landAcres;
        this. sites = sites;
        this. rtcNo = rtcNo;
        this. taxesPaid=taxesPaid ;
        this. govtEmployee= govtEmployee;
        this. disabled= disabled;
        this. caste=caste ;
        this.religion = religion;
        this.motherTongue =motherTongue ;
        this. age= age;
        this. dob= dob;
        this. diseases=diseases ;
        this. height=height ;
        this.weight = weight;
        this. complexion=complexion ;
        this. bloodGroup= bloodGroup;
        this. shoeSize= shoeSize;
        this.noShoes = noShoes;
        this. friendName= friendName;
        this.electricBill = electricBill;
        this.waterBill = waterBill;
        this.ownerName = ownerName;
        this. crop= crop;
        this. loanNo=loanNo ;
        this.loanBalance =loanBalance ;
        this. loanType= loanType;
        this.gold = gold;
        this. silver= silver;
        this. petName=petName ;
        this. cows= cows;
        this.shares = shares;

    }

    @Override
    public String toString() {
        return "SurveyServletDto{" +
                "name='" + name + '\'' +
                ", occupation='" + occupation + '\'' +
                ", education='" + education + '\'' +
                ", nativePlace='" + nativePlace + '\'' +
                ", bikeNo='" + bikeNo + '\'' +
                ", carNo='" + carNo + '\'' +
                ", mobile='" + mobile + '\'' +
                ", aadhar='" + aadhar + '\'' +
                ", pan='" + pan + '\'' +
                ", voterId='" + voterId + '\'' +
                ", passport='" + passport + '\'' +
                ", ration='" + ration + '\'' +
                ", income='" + income + '\'' +
                ", bankAccount='" + bankAccount + '\'' +
                ", fatherName='" + fatherName + '\'' +
                ", motherName='" + motherName + '\'' +
                ", married='" + married + '\'' +
                ", WifeHusband='" + WifeHusband + '\'' +
                ", children='" + children + '\'' +
                ", cycles='" + cycles + '\'' +
                ", familyMembers='" + familyMembers + '\'' +
                ", insuranceCompany='" + insuranceCompany + '\'' +
                ", insuranceNo='" + insuranceNo + '\'' +
                ", laptopModel='" + laptopModel + '\'' +
                ", tvModel='" + tvModel + '\'' +
                ", landAcres='" + landAcres + '\'' +
                ", sites='" + sites + '\'' +
                ", rtcNo='" + rtcNo + '\'' +
                ", taxesPaid='" + taxesPaid + '\'' +
                ", govtEmployee='" + govtEmployee + '\'' +
                ", disabled='" + disabled + '\'' +
                ", caste='" + caste + '\'' +
                ", religion='" + religion + '\'' +
                ", motherTongue='" + motherTongue + '\'' +
                ", age='" + age + '\'' +
                ", dob='" + dob + '\'' +
                ", diseases='" + diseases + '\'' +
                ", height='" + height + '\'' +
                ", weight='" + weight + '\'' +
                ", complexion='" + complexion + '\'' +
                ", bloodGroup='" + bloodGroup + '\'' +
                ", shoeSize='" + shoeSize + '\'' +
                ", noShoes='" + noShoes + '\'' +
                ", friendName='" + friendName + '\'' +
                ", electricBill='" + electricBill + '\'' +
                ", waterBill='" + waterBill + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", crop='" + crop + '\'' +
                ", loanNo='" + loanNo + '\'' +
                ", loanBalance='" + loanBalance + '\'' +
                ", loanType='" + loanType + '\'' +
                ", gold='" + gold + '\'' +
                ", silver='" + silver + '\'' +
                ", petName='" + petName + '\'' +
                ", cows='" + cows + '\'' +
                ", shares='" + shares + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SurveyServletDto that = (SurveyServletDto) o;
        return Objects.equals(name, that.name) && Objects.equals(occupation, that.occupation) && Objects.equals(education, that.education) && Objects.equals(nativePlace, that.nativePlace) && Objects.equals(bikeNo, that.bikeNo) && Objects.equals(carNo, that.carNo) && Objects.equals(mobile, that.mobile) && Objects.equals(aadhar, that.aadhar) && Objects.equals(pan, that.pan) && Objects.equals(voterId, that.voterId) && Objects.equals(passport, that.passport) && Objects.equals(ration, that.ration) && Objects.equals(income, that.income) && Objects.equals(bankAccount, that.bankAccount) && Objects.equals(fatherName, that.fatherName) && Objects.equals(motherName, that.motherName) && Objects.equals(married, that.married) && Objects.equals(WifeHusband, that.WifeHusband) && Objects.equals(children, that.children) && Objects.equals(cycles, that.cycles) && Objects.equals(familyMembers, that.familyMembers) && Objects.equals(insuranceCompany, that.insuranceCompany) && Objects.equals(insuranceNo, that.insuranceNo) && Objects.equals(laptopModel, that.laptopModel) && Objects.equals(tvModel, that.tvModel) && Objects.equals(landAcres, that.landAcres) && Objects.equals(sites, that.sites) && Objects.equals(rtcNo, that.rtcNo) && Objects.equals(taxesPaid, that.taxesPaid) && Objects.equals(govtEmployee, that.govtEmployee) && Objects.equals(disabled, that.disabled) && Objects.equals(caste, that.caste) && Objects.equals(religion, that.religion) && Objects.equals(motherTongue, that.motherTongue) && Objects.equals(age, that.age) && Objects.equals(dob, that.dob) && Objects.equals(diseases, that.diseases) && Objects.equals(height, that.height) && Objects.equals(weight, that.weight) && Objects.equals(complexion, that.complexion) && Objects.equals(bloodGroup, that.bloodGroup) && Objects.equals(shoeSize, that.shoeSize) && Objects.equals(noShoes, that.noShoes) && Objects.equals(friendName, that.friendName) && Objects.equals(electricBill, that.electricBill) && Objects.equals(waterBill, that.waterBill) && Objects.equals(ownerName, that.ownerName) && Objects.equals(crop, that.crop) && Objects.equals(loanNo, that.loanNo) && Objects.equals(loanBalance, that.loanBalance) && Objects.equals(loanType, that.loanType) && Objects.equals(gold, that.gold) && Objects.equals(silver, that.silver) && Objects.equals(petName, that.petName) && Objects.equals(cows, that.cows) && Objects.equals(shares, that.shares);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, occupation, education, nativePlace, bikeNo, carNo, mobile, aadhar, pan, voterId, passport, ration, income, bankAccount, fatherName, motherName, married, WifeHusband, children, cycles, familyMembers, insuranceCompany, insuranceNo, laptopModel, tvModel, landAcres, sites, rtcNo, taxesPaid, govtEmployee, disabled, caste, religion, motherTongue, age, dob, diseases, height, weight, complexion, bloodGroup, shoeSize, noShoes, friendName, electricBill, waterBill, ownerName, crop, loanNo, loanBalance, loanType, gold, silver, petName, cows, shares);
    }

    @Override
    public int compareTo(String o) {
        return 0;
    }
}

