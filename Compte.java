package tp;

public class Compte {
protected String numero;
protected String titulaire;
protected double solde;
public Compte(String numero,String titulaire,double solde ) {
	this.numero=numero;
	this.titulaire=titulaire;
	this.solde=solde;
}
public String getNumero() {
	return numero;
}
public String getTitulare() {
	return titulaire;
}
public double getSolde() {
	return solde;
}
public void deposer(double montant) {
	solde += montant;
}
public void retirer(double montant) {
	if (solde>= montant) {
		solde-=montant;
	}else {
		System.out.println("erreur");
	}
}
public void afficher() {
	System.out.println("numero:"+numero+",titulaire"+titulaire+",solde"+solde);
}
}
