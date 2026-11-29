package com.emergency.incidentservice;
import jakarta.persistence.*;
@Entity @Table(name="incidents") public class Incident {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
private String title; private String type; private String location; private String description; private String status = "REPORTED";
public Long getId(){return id;} public void setId(Long v){id=v;}
public String getTitle(){return title;} public void setTitle(String v){title=v;} public String getType(){return type;} public void setType(String v){type=v;} public String getLocation(){return location;} public void setLocation(String v){location=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;} public String getStatus(){return status;} public void setStatus(String v){status=v;}
}