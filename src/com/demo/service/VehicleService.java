package com.demo.service;

import java.util.List;
import java.util.Map;

import com.demo.model.Vehicle;

public interface VehicleService {

	List<Vehicle> getAll();

	boolean addNewVehicle();

	boolean deleteById(int id);

	boolean updateById(int id, double nprice);

	Vehicle getById(int id);

	List<Vehicle> getByPrice(double price);

	List<Vehicle> getByName(String nm);

	Map<Integer, Vehicle> sortById();

	Map<Integer, Vehicle> sortbyName();

}
