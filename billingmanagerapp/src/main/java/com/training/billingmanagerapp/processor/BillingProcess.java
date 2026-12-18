package com.training.billingmanagerapp.processor;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.training.billingmanagerapp.model.Item;

@Component
public class BillingProcess {
	
	private Integer totalBill = 0;
	
	private List<Item> selectedItems = new ArrayList<>();
	
	public void displaySelectedItems() {
		selectedItems.stream().forEach(System.out::println);
	}
	
	public List<Item> selectItem(Item item){
		selectedItems.add(item);
		return selectedItems;
	}

	public Integer calculateTotalBill() {
//		for (Item item : selectedItems) {
//			totalBill = totalBill+item.getPrice();
//		}
//		return totalBill;
		return selectedItems.stream().mapToInt(Item::getPrice).sum();
	}
	
	public void checkout() {
		System.out.println("1. ADD MORE");
		if(selectedItems.size()>0) {
			System.out.println("2. CHECKOUT");
		}
	}
}
