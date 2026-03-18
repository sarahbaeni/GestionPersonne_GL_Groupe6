package com.metre.project_personne_telephone;

import java.util.List;


public class Personne {
	private int id;
	private String nom;
	private String postnom;
	private String prenom;
	private String sex;
	private List<Telephone> num_tel_personne;
	public Personne() {

	}
	
	
	public Personne(int id, String nom, String postnom, String prenom, String sex, List<Telephone> num_tel_personne) {

		this.id = id;
		this.nom = nom;
		this.postnom = postnom;
		this.prenom = prenom;
		this.sex = sex;
		this.num_tel_personne = num_tel_personne;
	}


	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getPostnom() {
		return postnom;
	}
	public void setPostnom(String postnom) {
		this.postnom = postnom;
	}
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	public String getSex() {
		return sex;
	}
	public void setSex(String sex) {
		this.sex = sex;
	}
	public List<Telephone> getNum_tel_personne() {
		return num_tel_personne;
	}
	public void setNum_tel_personne(List<Telephone> num_tel_personne) {
		this.num_tel_personne = num_tel_personne;
	}
	
	@Override
	public String toString() {
		StringBuilder strTel = new StringBuilder();
		for (int i = 0; i < this.num_tel_personne.size(); i++) {
			if(i == num_tel_personne.size()-1) {
				strTel.append(num_tel_personne.get(i));
			}
			else {
				strTel.append(num_tel_personne.get(i)).append(", ");
			}
		}
		return String.format("La personne %s %s %s a pour numeros : %s", this.nom, this.postnom, this.prenom, strTel.toString());
		
	}
}
