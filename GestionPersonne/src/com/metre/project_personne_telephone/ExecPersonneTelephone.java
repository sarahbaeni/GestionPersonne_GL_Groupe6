package com.metre.project_personne_telephone;

import java.util.ArrayList;
import java.util.List;

public class ExecPersonneTelephone {

	public static void main(String[] args) {
		Personne personne1 = new Personne(1, "Amani", "Tunga", "Samuel", "M", null);
		Personne personne2 = new Personne(1, "Issa", "Safari", "Gloire", "M", null);
		
		Telephone telephone1 = new Telephone(1, 1, "+243", "997654321");
		Telephone telephone2 = new Telephone(2, 1, "+243", "997654355");
		Telephone telephone3 = new Telephone(1, 1, "+243", "997563521");
		Telephone telephone4 = new Telephone(2, 1, "+243", "994367890");
		
		
		List<Telephone> lst = new ArrayList<>();
		lst.add(telephone1);
		lst.add(telephone2);
		
		personne1.setNum_tel_personne(lst);
		System.out.println(personne1.toString());
		lst.clear();
		
		lst.add(telephone3);
		lst.add(telephone4);
		personne2.setNum_tel_personne(lst);
		
		System.out.println(personne2.toString());
		lst.clear();
		

	}

}
