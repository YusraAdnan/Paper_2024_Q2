package com.mycompany._pastpaper_q2;

import java.util.Scanner;

public class RunApplication 
{
    public static void main(String[] args) 
    {
       Scanner scanner = new Scanner(System.in);
       System.out.print("Enter the accident vehicle type: ");
       String vehicleTypeInput = scanner.nextLine();
       
       System.out.print("Enter the city for the vehicle accidents: ");
       String cityInput = scanner.nextLine();
       
       System.out.print("Enter the total Car accidents for " + cityInput + ": ");
       int totalAccidentsInput = scanner.nextInt();
       scanner.nextLine();
       
       RoadAccidentReport accidentReport = new RoadAccidentReport(vehicleTypeInput, cityInput, totalAccidentsInput );
       
       System.out.println();
       System.out.println("VEHICLE ACCIDENT REPORT");
       System.out.println("*************************");
       accidentReport.printAccidentReport();
       System.out.println("*************************");

    }
}
