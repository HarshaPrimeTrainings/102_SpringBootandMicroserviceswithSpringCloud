package com.training.billingmanagerapp.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import org.springframework.stereotype.Component;

@Component
public class Menu {

	
	public void showMenu() {
		System.out.println("1. Breakfast");
		System.out.println("2. Lunch");
		System.out.println("3. Beverages");
	}
	
	public List<Item> getBreakfast(){
		List<Item> bl = List.of(new Item("IDLI", 40),
				new Item("DOSA", 60),
				new Item("PANCAKE", 100),
				new Item("POOHA", 30));
		dispalyItems(bl);
		return bl;
	}
	
	public List<Item> getLunch(){
		List<Item> ll = List.of(new Item("THALI", 140),
				new Item("COMBO", 80),
				new Item("BIRIYANI", 100),
				new Item("ENGLISH_LUNCH", 230));
		dispalyItems(ll);
		return ll;
	}
	
	public List<Item> getBevarages(){
		List<Item> bvl = List.of(new Item("COFFE", 40),
				new Item("TEA", 60),
				new Item("MOCKTAIL", 100),
				new Item("JUICE", 30));
		dispalyItems(bvl);
		return bvl;
	}
	
	private void dispalyItems(List<Item> items) {
		int id = 1;
		for(Item it:items) {
			System.out.println(id+"."+it);
			id++;
		}
		// java 8 
		//IntStream.range(0, items.size()).forEach(i->System.out.println((i+1)+"."+items.get(i)));
		
	}
	
}
