package com.example.oop_48_eco_resort_such_as_dusai;

public class ResortService {

    private String serviceName;
    private String description;
    private String facilities;
    private String promotionalInformation;

    public ResortService(String serviceName, String description,
                         String facilities, String promotionalInformation) {

        this.serviceName = serviceName;
        this.description = description;
        this.facilities = facilities;
        this.promotionalInformation = promotionalInformation;
    }

    public void updateService(String newName, String newDescription,
                              String newFacilities, String newPromotion) {

        serviceName = newName;
        description = newDescription;
        facilities = newFacilities;
        promotionalInformation = newPromotion;

        System.out.println("Resort Service Updated Successfully.");
    }

    public void displayService() {
        System.out.println("Service Name: " + serviceName);
        System.out.println("Description: " + description);
        System.out.println("Facilities: " + facilities);
        System.out.println("Promotional Information: " + promotionalInformation);
        System.out.println("==============================");
    }
}