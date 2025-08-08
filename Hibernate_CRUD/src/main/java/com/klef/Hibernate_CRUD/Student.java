package com.klef.Hibernate_CRUD;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	int id;
	  String Fn,Ln;
	  public int getId() {
	    return id;
	  }
	  public void getId(int id) {
	    this.id = id; 
	  }
	  public String getFn() {
	    return Fn;
	  }
	  public void getFN(String fn) {
	    Fn=fn;
	  }
	  public String getLn() {
	    return Ln;
	  }
	  public void getLn(String ln) {
	    Ln=ln;
	  }
	}
	
	
	
