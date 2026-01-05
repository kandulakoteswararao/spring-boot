package com.FoodDelivery.entity;

import jakarta.persistence.ManyToOne;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class MenuItems {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String itemsName;
	private double prise;
	
	@ManyToOne
	private Restaurant restaurant;
	
	public MenuItems(Long id, String itemsName, double prise, Restaurant restaurant) {
		super();
		this.id = id;
		this.itemsName = itemsName;
		this.prise = prise;
		this.restaurant = restaurant;
	}

	public MenuItems() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getItemsName() {
		return itemsName;
	}

	public void setItemsName(String itemsName) {
		this.itemsName = itemsName;
	}

	public double getPrise() {
		return prise;
	}

	public void setPrise(double prise) {
		this.prise = prise;
	}

	public Restaurant getRestaurant() {
		return restaurant;
	}

	public void setRestaurant(Restaurant restaurant) {
		this.restaurant = restaurant;
	}

	@Override
	public String toString() {
		return "MenuItems [id=" + id + ", itemsName=" + itemsName + ", prise=" + prise + ", restaurant=" + restaurant
				+ "]";
	}
	

}

