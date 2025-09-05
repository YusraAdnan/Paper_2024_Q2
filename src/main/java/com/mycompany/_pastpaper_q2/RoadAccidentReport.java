package com.mycompany._pastpaper_q2;

//Child class of RoadAccidents class
public class RoadAccidentReport extends RoadAccidents
{
    //Constructor initializing the parent class variables
    public RoadAccidentReport(String vType, String city, int ttlAccidents)
    {
        super(vType, city, ttlAccidents);
    }
    
    //Method prints out the report using the inherited methods from parent class
    public void printAccidentReport()
    {
        System.out.println("Vehicle Type: " + getAccidentVehicleType());
        System.out.println("City: " + getCity());
        System.out.println("Number of Accidents: " + getAccidentTotal());

    }
}
