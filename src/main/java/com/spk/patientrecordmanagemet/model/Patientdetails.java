package com.spk.patientrecordmanagemet.model;

public class Patientdetails {
    String patientid;
    String patientName;
    String patientAddress;
    int patientAge;
    int patientPhonenumber;
    String patientDisease;
    boolean alreadychecked;
    String status;
    Patientdetails(String patientid,String patientName,String patientAddress,int patientAge,int patientphonenumber,String patientDisease,boolean alreadychecked,String status)
    {
        this.patientid=patientid;
        this.patientName=patientName;
        this.patientAddress=patientAddress;
        this.patientAge=patientAge;
        this.patientPhonenumber=patientphonenumber;
        this.patientDisease=patientDisease;
        this.alreadychecked=alreadychecked;
        this.status=status;
    }
    public void register()
    {

    }
    public updateDetails()
    {

    }
    public void viewHistory()
    {

    }




}
