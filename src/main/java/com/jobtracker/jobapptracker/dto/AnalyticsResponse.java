package com.jobtracker.jobapptracker.dto;

public class AnalyticsResponse {

    private double interviewRate;
    private double rejectionRate;
    private double offerRate;
    private long totalApplications;
    private long applicationsByTimePeriod;

    public double getInterviewRate() {
        return interviewRate;
    }

    public void setInterviewRate(double interviewRate) {
        this.interviewRate = interviewRate;
    }

    public double getRejectionRate() {
        return rejectionRate;
    }

    public void setRejectionRate(double rejectionRate) {
        this.rejectionRate = rejectionRate;
    }

    public double getOfferRate() {
        return offerRate;
    }

    public void setOfferRate(double offerRate) {
        this.offerRate = offerRate;
    }

    public long getTotalApplications() {
        return totalApplications;
    }

    public void setTotalApplications(long totalApplications) {
        this.totalApplications = totalApplications;
    }

    public long getApplicationsByTimePeriod() {
        return applicationsByTimePeriod;
    }

    public void setApplicationsByTimePeriod(long applicationsByTimePeriod) {
        this.applicationsByTimePeriod = applicationsByTimePeriod;
    }
}
