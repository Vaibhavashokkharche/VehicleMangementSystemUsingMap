package com.demo.dao;

import java.util.List;
import java.util.Map;

import com.demo.model.Vehicle;

public interface VehicleDao {

	List<Vehicle> findAll();

	boolean save(Vehicle v);

	boolean removeById(int id);

	boolean modifyById(int id, double nprice);

	Vehicle findById(int id);

	List<Vehicle> getByPrice(double price);

	List<Vehicle> findByName(String nm);

	Map<Integer, Vehicle> sortById();

	Map<Integer, Vehicle> sortByName();
	
	
	

}
