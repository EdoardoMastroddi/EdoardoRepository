package arrayList;

import java.util.ArrayList;

public class es1 {

	public static void main(String[] args) {

		ArrayList<String> nomi = new ArrayList<>();
			
		
		
		nomi.add("luca");
		nomi.add("giovanni");
		nomi.add("ale");
		
		System.out.println("lista" + nomi);
		
		nomi.set(0,"manu");
		
		nomi.remove(2);
		
		
		System.out.println("lista nuova" + nomi);
		
		System.out.println("numero di elementi"+ nomi.size());
		
		
		System.out.println("lista "+ nomi.get(1));
		
		ArrayList<Integer> num = new ArrayList<>();
	
		
		num.add(2);
		num.add(11);
		num.add(211);
		
		System.out.println("numeri"+ num);
		
		for (int i = 0; i < num.size(); i++) {
			System.out.println(num.get(i));
		}
		
		for (int i = 0; i< num.size(); i++) {
			if (i == 1) {
				System.out.println(num.get(1));
			}
		}
		
	}
	
}
