package com.demo.model;

import java.time.LocalDate;

public class Vehicle implements Comparable<Vehicle> {
	private int vid;
	private String vname;
	private String vmodel;
	private double price;
	private LocalDate mfdt;

	public Vehicle() {
		super();
	}

	public Vehicle(int vid, String vname, String vmodel, double price, LocalDate mfdt) {
		super();
		this.vid = vid;
		this.vname = vname;
		this.vmodel = vmodel;
		this.price = price;
		this.mfdt = mfdt;
	}

	public int getVid() {
		return vid;
	}

	public void setVid(int vid) {
		this.vid = vid;
	}

	public String getVname() {
		return vname;
	}

	public void setVname(String vname) {
		this.vname = vname;
	}

	public String getVmodel() {
		return vmodel;
	}

	public void setVmodel(String vmodel) {
		this.vmodel = vmodel;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public LocalDate getMfdt() {
		return mfdt;
	}

	public void setMfdt(LocalDate mfdt) {
		this.mfdt = mfdt;
	}

	@Override
	public String toString() {
		return "Vehicle [vid=" + vid + ", vname=" + vname + ", vmodel=" + vmodel + ", price=" + price + ", mfdt=" + mfdt
				+ "]";
	}

	@Override
	public int compareTo(Vehicle o) {
		System.out.println("called to comaprable method");
		Vehicle other=((Vehicle)o);
	
		return this.vname.compareTo(o.vname);
	}

}
