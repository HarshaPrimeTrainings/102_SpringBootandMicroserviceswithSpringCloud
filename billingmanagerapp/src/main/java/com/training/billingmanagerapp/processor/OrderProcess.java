package com.training.billingmanagerapp.processor;

import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.training.billingmanagerapp.model.Item;
import com.training.billingmanagerapp.model.Menu;

@Component
public class OrderProcess {
	
	@Autowired
	private Menu menu;
	
	@Autowired
	BillingProcess billingProcess;
	
	public void placeOrder() {
		
		while(true) {
		System.out.println("* ".repeat(7)+" BILLING MENU "+" *".repeat(7));
		menu.showMenu();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("* ".repeat(7)+" CHOOSE ITEMS "+" *".repeat(7));
		Integer menuchoice = sc.nextInt();
		
		switch (menuchoice) {
		case 1: {
			System.out.println("* ".repeat(7)+" CHOOSE BreakFast "+" *".repeat(7));
			 List<Item> bfItems = menu.getBreakfast();
			 
			 int breakfastOption  = sc.nextInt();
			 Item item = bfItems.get(breakfastOption-1);
			 
			 billingProcess.selectItem(item);
			 System.out.println("* ".repeat(7)+" SELECTED ITEMS "+" *".repeat(7));
			 billingProcess.displaySelectedItems();
			 billingProcess.checkout();
			 if(sc.nextInt()==2) {
				 System.out.println("* ".repeat(7)+" TOTAL BILL "+" :: "+billingProcess.calculateTotalBill()+" *".repeat(7));
			 return;
			 }
			 
			 break;
			 
		}
		case 2:{
			System.out.println("* ".repeat(7)+" CHOOSE LUNCH "+" *".repeat(7));
			List<Item> lunchItems= menu.getLunch();
			
			int lunchOption  = sc.nextInt();
			 Item item = lunchItems.get(lunchOption-1);
			 
			 billingProcess.selectItem(item);
			 System.out.println("* ".repeat(7)+" SELECTED ITEMS "+" *".repeat(7));
			 billingProcess.displaySelectedItems();
			 billingProcess.checkout();
			 if(sc.nextInt()==2) {
				 System.out.println("* ".repeat(7)+" TOTAL BILL "+" :: "+billingProcess.calculateTotalBill()+" *".repeat(7));
			 return;
			 }
			 break;
		}
		case 3:{
			System.out.println("* ".repeat(7)+" CHOOSE BEVERAGES "+" *".repeat(7));
			 List<Item> beverageItems= menu.getBevarages();
			
			int beverageOption  = sc.nextInt();
			 Item item = beverageItems.get(beverageOption-1);
			 
			 billingProcess.selectItem(item);
			 System.out.println("* ".repeat(7)+" SELECTED ITEMS "+" *".repeat(7));
			 billingProcess.displaySelectedItems();
			 billingProcess.checkout();
			 if(sc.nextInt()==2) {
				 System.out.println("* ".repeat(7)+" TOTAL BILL "+" :: "+billingProcess.calculateTotalBill()+" *".repeat(7));
			 return;
			 }
			 break;
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + menuchoice);
		}
		
		
	}
	}

}
