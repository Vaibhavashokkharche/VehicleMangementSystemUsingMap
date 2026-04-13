package com.demo.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import com.demo.dao.VehicleDao;
import com.demo.dao.VehicleDaoImpl;
import com.demo.model.Vehicle;

public class VehicleServiceImpl implements VehicleService {
	private VehicleDao vdao;

	
	public VehicleServiceImpl() {
		super();
		this.vdao=new VehicleDaoImpl();
	}



	@Override
	public List<Vehicle> getAll() {
		
		return vdao.findAll();
	}



	@Override
	public boolean addNewVehicle() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter vid");
		int vid=sc.nextInt();
		System.out.println("enter vname");
		String vname=sc.next();
		System.out.println("enter model name");
		String mname=sc.next();
		System.out.println("enter a price");
		double price=sc.nextDouble();
		System.out.println("enter a date (dd/MM/yyyy)");
		String mfdt=sc.next();
		//LocalDate ldt= LocalDate.parse(mfdt, DateTimeFormatter.ofPattern(mfdt));
		LocalDate ldt=LocalDate.parse(mfdt, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		Vehicle v=new Vehicle(vid,vname,mname,price,ldt);
		
		return vdao.save(v);
	}



	@Override
	public boolean deleteById(int id) {
		
		return vdao.removeById(id);
	}



	@Override
	public boolean updateById(int id, double nprice) {
		
		return vdao.modifyById(id,nprice);
	}



	@Override
	public Vehicle getById(int id) {
		
		return vdao.findById(id);
	}



	@Override
	public List<Vehicle> getByPrice(double price) {
		
		return vdao.getByPrice(price);
	}



	@Override
	public List<Vehicle> getByName(String nm) {
		
		return vdao.findByName(nm);
	}



	@Override
	public Map<Integer, Vehicle> sortById() {
		
		return vdao.sortById();
	}



	@Override
	public Map<Integer, Vehicle> sortbyName() {
	
		return vdao.sortByName();
	}



	
	

}
