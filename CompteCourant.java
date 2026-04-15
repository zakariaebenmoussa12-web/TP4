package tp;

public class CompteCourant extends Compte{
	private double decouvertAutorise;
	public CompteCourant(String numero,String titulaire, double solde,double decouvertAutorise) {
		super(numero,titulaire,solde);
		this.decouvertAutorise=decouvertAutorise;
	}
	public void retirer(double montant) {
		if(solde-montant>=decouvertAutorise) {
			solde-=montant;
		}else {
			System.out.println("depassement du decouvet");
		}
	}
	public void afficher() {
		super.afficher();
		System.out.println("decouvert autorise"+decouvertAutorise);
	}
}
