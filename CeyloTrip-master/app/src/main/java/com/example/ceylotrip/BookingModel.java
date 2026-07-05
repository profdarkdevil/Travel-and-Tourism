package com.example.ceylotrip;

import com.google.firebase.firestore.Exclude;

public class BookingModel {

    @Exclude
    private String documentId;

    String packageName;
    String travelDate;
    String status;
    int totalPrice;

    int adults;
    int children;
    boolean hasLocalGuide;
    boolean hasTransport;

    public BookingModel() {
    }

    @Exclude
    public String getDocumentId() { return documentId; }
    @Exclude
    public void setDocumentId(String documentId) { this.documentId = documentId; }

    public String getPackageName() { return packageName; }
    public String getTravelDate() { return travelDate; }
    public String getStatus() { return status; }
    public int getTotalPrice() { return totalPrice; }
    public int getAdults() { return adults; }
    public int getChildren() { return children; }
    public boolean isHasLocalGuide() { return hasLocalGuide; }
    public boolean isHasTransport() { return hasTransport; }
}