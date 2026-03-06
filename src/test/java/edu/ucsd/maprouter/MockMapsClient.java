package edu.ucsd.maprouter;

public class MockMapsClient implements IMapsClient {
    private double fixedTime;
    MockMapsClient(double time) { 
        this.fixedTime = time;
    }
    public double getMinutesEstimate(String start, String end) { 
        return fixedTime;
    }

    public void setTravelTime(double time) { 
        this.fixedTime = time; 
    }
}
