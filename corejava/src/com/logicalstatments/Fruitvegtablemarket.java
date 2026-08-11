package com.logicalstatments;

import java.util.*;

public class Fruitvegtablemarket {

    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     double veg_total =0;
     double fruit_total = 0;
     String choicecat;
    do {
    	System.out.println("choose the category: ");
     String category = sc.next();
     switch (category) {
      
     case "veg":
    	 String choice;
    	 do {
    		 System.out.println("choose the item: ");
    		 String item = sc.next();
    		 switch(item) {
    		 case "tmt" -> {
    			 System.out.println("The tomato per kg is 50rs");
    			 veg_total += 50;
    		 }
 
    			case "pot" -> {
    			    System.out.println("Potato : Rs 40/kg");
    			    veg_total += 40;
    			}
    			case "oni" -> {
    			    System.out.println("Onion : Rs 35/kg");
    			    veg_total += 35;
    			}
    			case "car" -> {
    			    System.out.println("Carrot : Rs 60/kg");
    			    veg_total += 60;
    			}
    			case "cab" -> {
    			    System.out.println("Cabbage : Rs 30/kg");
    			    veg_total += 30;
    			}
    			case "cal" -> {
    			    System.out.println("Cauliflower : Rs 45/kg");
    			    veg_total += 45;
    			}
    			case "bee" -> {
    			    System.out.println("Beetroot : Rs 55/kg");
    			    veg_total += 55;
    			}
    			case "rad" -> {
    			    System.out.println("Radish : Rs 30/kg");
    			    veg_total += 30;
    			}
    			case "spi" -> {
    			    System.out.println("Spinach : Rs 25/kg");
    			    veg_total += 25;
    			}
    			case "lad" -> {
    			    System.out.println("Lady Finger : Rs 70/kg");
    			    veg_total += 70;
    			}
    			case "bri" -> {
    			    System.out.println("Brinjal : Rs 45/kg");
    			    veg_total += 45;
    			}
    			case "pea" -> {
    			    System.out.println("Green Peas : Rs 90/kg");
    			    veg_total += 90;
    			}
    			case "chi" -> {
    			    System.out.println("Green Chilli : Rs 80/kg");
    			    veg_total += 80;
    			}
    			case "gin" -> {
    			    System.out.println("Ginger : Rs 120/kg");
    			    veg_total += 120;
    			}
    			case "gar" -> {
    			    System.out.println("Garlic : Rs 180/kg");
    			    veg_total += 180;
    			}
    			case "cuc" -> {
    			    System.out.println("Cucumber : Rs 40/kg");
    			    veg_total += 40;
    			}
    			case "pum" -> {
    			    System.out.println("Pumpkin : Rs 35/kg");
    			    veg_total += 35;
    			}
    			case "bot" -> {
    			    System.out.println("Bottle Gourd : Rs 30/kg");
    			    veg_total += 30;
    			}
    			case "bit" -> {
    			    System.out.println("Bitter Gourd : Rs 70/kg");
    			    veg_total += 70;
    			}
    			case "dru" -> {
    			    System.out.println("Drumstick : Rs 90/kg");
    			    veg_total += 90;
    			}
    		 default -> System.out.println("wrong vegtable code: ");
    		 }
    		 System.out.println("DO you want to add item (yes/no) : ");
    		 choice = sc.next();
    	 }while(choice.equalsIgnoreCase("yes"));
    	 break;
     case "fruit":
    	 String choice1;
    	 do {
    		 System.out.println("Choose the item: ");
    		 String item = sc.next();
    		 switch(item) {
    		 case "app" ->{
    			 System.out.println("The apple per kg is 120rs");
    			 fruit_total += 120;
    		 }
    		 case "ban" -> {
    			    System.out.println("Banana : Rs 60/dozen");
    			    fruit_total += 60;
    			}
    			case "man" -> {
    			    System.out.println("Mango : Rs 150/kg");
    			    fruit_total += 150;
    			}
    			case "ora" -> {
    			    System.out.println("Orange : Rs 100/kg");
    			    fruit_total += 100;
    			}
    			case "gra" -> {
    			    System.out.println("Grapes : Rs 90/kg");
    			    fruit_total += 90;
    			}
    			case "pap" -> {
    			    System.out.println("Papaya : Rs 50/kg");
    			    fruit_total += 50;
    			}
    			case "pin" -> {
    			    System.out.println("Pineapple : Rs 80");
    			    fruit_total += 80;
    			}
    			case "gua" -> {
    			    System.out.println("Guava : Rs 70/kg");
    			    fruit_total += 70;
    			}
    			case "pom" -> {
    			    System.out.println("Pomegranate : Rs 180/kg");
    			    fruit_total += 180;
    			}
    			case "wat" -> {
    			    System.out.println("Watermelon : Rs 40/kg");
    			    fruit_total += 40;
    			}
    			case "mus" -> {
    			    System.out.println("Muskmelon : Rs 60/kg");
    			    fruit_total += 60;
    			}
    			case "lic" -> {
    			    System.out.println("Litchi : Rs 200/kg");
    			    fruit_total += 200;
    			}
    			case "che" -> {
    			    System.out.println("Cherry : Rs 350/kg");
    			    fruit_total += 350;
    			}
    			case "pea" -> {
    			    System.out.println("Pear : Rs 150/kg");
    			    fruit_total += 150;
    			}
    			case "plu" -> {
    			    System.out.println("Plum : Rs 220/kg");
    			    fruit_total += 220;
    			}
    			case "kiw" -> {
    			    System.out.println("Kiwi : Rs 300/kg");
    			    fruit_total += 300;
    			}
    			case "str" -> {
    			    System.out.println("Strawberry : Rs 250/kg");
    			    fruit_total += 250;
    			}
    			case "blu" -> {
    			    System.out.println("Blueberry : Rs 450/kg");
    			    fruit_total += 450;
    			}
    			case "dra" -> {
    			    System.out.println("Dragon Fruit : Rs 180/kg");
    			    fruit_total += 180;
    			}
    			case "cus" -> {
    			    System.out.println("Custard Apple : Rs 120/kg");
    			    fruit_total += 120;
    			}
    		 default -> System.out.println("Wrong Fruit Code");
    		 }
    		 System.out.println("DO you want to add item (yes/no) : ");
    		 choice1 = sc.next();
    	 }while(choice1.equalsIgnoreCase("yes"));
    	 break;
     }
     System.out.println("Want to add the another category (Yes/no): ");
    choicecat = sc.next();
    } while (choicecat.equalsIgnoreCase("yes"));
    System.out.println("The total amount for the vegtables is : " + veg_total);
    System.out.println("The total amount for the fruit is : " + fruit_total);
    double total = veg_total + fruit_total;
    System.out.println("The total amount is : " + total );
    }
   }
    