package com.example.empgrid.Model;

import jakarta.persistence.*;

@Entity
public class Leaves {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String lid;
    private String useridd;
    private String startdt;
    private String enddt;
    private String resone;
    private String Status="Pending";

    public String getLid() {
        return lid;
    }

    public void setLid(String lid) {
        this.lid = lid;
    }

    public String getUseridd() {
        return useridd;
    }

    public void setUseridd(String useridd) {
        this.useridd = useridd;
    }

    public String getStartdt() {
        return startdt;
    }

    public void setStartdt(String startdt) {
        this.startdt = startdt;
    }

    public String getEnddt() {
        return enddt;
    }

    public void setEnddt(String enddt) {
        this.enddt = enddt;
    }

    public String getResone() {
        return resone;
    }

    public void setResone(String resone) {
        this.resone = resone;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    @Override
    public String toString() {
        return "Leaves{" +
                "lid='" + lid + '\'' +
                ", useridd='" + useridd + '\'' +
                ", startdt='" + startdt + '\'' +
                ", enddt='" + enddt + '\'' +
                ", resone='" + resone + '\'' +
                ", Status='" + Status + '\'' +
                '}';
    }
}
