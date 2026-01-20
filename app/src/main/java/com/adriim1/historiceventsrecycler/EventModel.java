package com.adriim1.historiceventsrecycler;

public class EventModel {
    private String eventName;
    private String eventDate;
    private String eventLocation;
    private boolean hasFailed = false;

    public EventModel(String eventName, String eventDate, String eventLocation) {
        this.eventName = eventName;
        this.eventDate = eventDate;
        this.eventLocation = eventLocation;
    }

    public String getEventName() { return eventName; }
    public String getEventDate() { return eventDate; }
    public String getEventLocation() { return eventLocation; }

    public boolean isHasFailed() { return hasFailed; }
    public void setHasFailed(boolean hasFailed) { this.hasFailed = hasFailed; }
}
