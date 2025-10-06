package com.pluralsight;

public class Vehicle {

    // Declare class variables; what makes this a com.pluralsight.Vehicle object
    private long vehicleId;
    private String makeModel;
    private String color;
    private long odometerReading;
    private double price;

    /*
        In this exercise, create a new project named CarInventory. Create it in the
        workbook-2 folder. Make sure it is using Java 17!
        Remember: When creating a new Java project, create a new git repository and
        commit your changes often! Don’t forget to push to github.com. Always create
        the Github repository before creating a new Java project.
        Use your CarRental project as a guide. Re-create the Vehicle class by clicking
        File -> New -> Class.
        In your Vehicle class, add the private class fields (id, makeModel, etc). Now
        use IntelliJ tools to:
            1. create a parameterized constructor
            2. create getters and setters for each property
            3. code the toString() method
        You can port over any remaining code you have by copying it to the clipboard
        and pasting it in the new IntelliJ project.
        Check the Problems window to see if you have any errors. Once you have fixed
        them all, run the application by clicking the green arrow on the toolbar!
        Finally... make sure each file is formatted and indented correctly by pressing
        CTRL+ALT+L
            1. Ensure all your changes are committed and pushed to GitHub
            2. Send your repository URL to your Instructor
     */

    public Vehicle(long vehicleId, String makeModel, String color, long odometerReading, double price) {

        this.vehicleId = vehicleId;
        this.makeModel = makeModel;
        this.color = color;
        this.odometerReading = odometerReading;
        this.price = price;

    }

    // intellij generated constructor
    public Vehicle(double price, long odometerReading, String color, String makeModel, long vehicleId) {
        this.price = price;
        this.odometerReading = odometerReading;
        this.color = color;
        this.makeModel = makeModel;
        this.vehicleId = vehicleId;
    }

    // getter methods, returns the data members of the com.pluralsight.Vehicle object it is used on
    public long getVehicleId() {
        return vehicleId;
    }

    public String getMakeModel() {
        return makeModel;
    }

    public String getColor() {
        return color;
    }

    public long getOdometerReading() {
        return odometerReading;
    }

    public double getPrice() {
        return price;
    }

    // setter methods, accepts a vehicle object and updates the data members
    public void setVehicleId(long vehicleId) {
        this.vehicleId = vehicleId;
    }

    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setOdometerReading(int odometerReading) {
        this.odometerReading = odometerReading;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "vehicleId=" + vehicleId +
                ", makeModel='" + makeModel + '\'' +
                ", color='" + color + '\'' +
                ", odometerReading=" + odometerReading +
                ", price=" + price +
                '}';
    }
}
