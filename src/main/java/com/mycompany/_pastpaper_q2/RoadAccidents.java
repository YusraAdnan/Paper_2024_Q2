package com.mycompany._pastpaper_q2;

/* 1. If an abstract class implement an interface the abstract class 
    does not have to implement/override the interface methods. 
    If it does not implement the interface methods, the child classes of the abstract 
    class will HAVE to implement the interface methods

   2. If an abstract class implements an interface and overrides the methods
    of the interface, then the child classes do not have to implement the interface methods
    they inherit the interface methods from the abstract class (or they have choice to override them again)*/

public abstract class RoadAccidents implements IRoadAccidents
{
    //Class variables
    String vehicleType;
    String cityName;
    int totalAccidents;
    
    //Constructor 
    public RoadAccidents(String vType, String city, int ttlAccidents)
    {
        this.vehicleType = vType;
        this.cityName = city;
        this.totalAccidents = ttlAccidents;
    }
    
    //Overriden methods from the interface 
    @Override
    public String getAccidentVehicleType()
    {
        return vehicleType;
    }
    
    @Override
    public String getCity()
    {
        return cityName;
    }
    
    @Override
    public int getAccidentTotal()
    {
        return totalAccidents;
    }
}
