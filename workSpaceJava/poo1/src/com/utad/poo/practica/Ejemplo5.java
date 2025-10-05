package com.utad.poo.practica;

public class Ejemplo5 {
	public static final int MAX_ITEMS = 10;
	public static void main(String[] args) {
		
		int[] items = {2,4,6,8,10,9,7,5,3,1};
		boolean found = false;
		int find = 10;
		
		//loop for en vez de while teniendo en cuenta el !found
		int i = 0; 
		for(i = 0; i< MAX_ITEMS; i++) {
			if(!found) {
				found = (items[i]== find);
			}else if(found) {
				break;
			}
		}
		System.out.println(i-1);
	}
}
