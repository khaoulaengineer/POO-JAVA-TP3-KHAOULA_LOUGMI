package tp3;

public class CpteBancaire {
    final String numero ;
    private double solde ;
    private static int compteur = 100 ;
    public CpteBancaire(double soldeInitial){
        compteur++;
        this.numero ="CPT-"+ compteur ;
        this.solde = soldeInitial ;
    }
    public void deposer (double x){
        if (x<= 0){
            System.out.println ("Opération impossible.");
            return;
        }
        solde+= x ;
        System.out.println("Dépot )"+x+"effectué. votre nouveau solde est "+solde);
    }
    public void retirer (double x ) {
        if (x <= 0) {
            System.out.println("Impossible d'effectuer cette opération.");
            return;
        }
        if (x > solde) {
            System.out.println("Solde insuffisant. votre solde actuel est :" + solde);
            return;
        }
        solde -= x;
        System.out.println(" Retrait de " + x + "effectué . votre nouveau solde est :" + solde);
    }
    public void transferer(CpteBancaire destination, double montant) {
        if (montant > solde) {
            System.out.println(" Transfert impossible : solde insuffisant.");
            return;
        }
        this.solde       -= montant;
        destination.solde += montant;
        System.out.println("Transfert de " + montant + " vers " + destination.numero + " effectué.");
    }
        public void afficherSolde() {
            System.out.println("Compte " + numero + " — Solde : " + solde + " DH");
        }


          public static void main(String[] args) {
            CpteBancaire c1 = new CpteBancaire(1000);
            CpteBancaire c2 = new CpteBancaire(500);

            c1.afficherSolde();
            c2.afficherSolde();

            c1.deposer(200);
            c1.retirer(150);
            c1.transferer(c2, 300);

            c1.afficherSolde();
            c2.afficherSolde();

            c1.retirer(1000);
        }
    }


