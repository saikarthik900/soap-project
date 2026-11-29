package com.emergency.resourceservice;
import jakarta.persistence.*;
@Entity @Table(name="resources") public class Resource {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
private String name; private String category; private String location; private Integer quantity; private String status = "AVAILABLE";
public Long getId(){return id;} public void setId(Long v){id=v;}
public String getName(){return name;} public void setName(String v){name=v;} public String getCategory(){return category;} public void setCategory(String v){category=v;} public String getLocation(){return location;} public void setLocation(String v){location=v;} public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){quantity=v;} public String getStatus(){return status;} public void setStatus(String v){status=v;}
}