package tp3;

public class NbreComplexe {
    private double reel ; 
    private double imaginaire ;
    public NbreComplexe(double reel , double imaginaire ){
        this.reel =reel;
        this.imaginaire=imaginaire;
    }
    public NbreComplexe addition(NbreComplexe p){
        double r = this.reel +p.reel;
        double i = this.imaginaire +p.imaginaire ;
        return new NbreComplexe(r,i);
    }
    public NbreComplexe multiplication (NbreComplexe p){
        double r = this.reel * p.reel - this.imaginaire * p.imaginaire;
        double i = this.reel * p.imaginaire + this.imaginaire * p.reel;
        return new NbreComplexe(r, i);
    }
    public void afficher() {
        if (imaginaire >= 0) {
            System.out.println(reel + " + " + imaginaire + "i");
        } else {
            System.out.println(reel + " - " + Math.abs(imaginaire) + "i");
        }
    }
    public double getReel(){
        return reel;
    }
    public double getImaginaire(){
        return imaginaire;
    }
    public static void main(String[] args) {
        NbreComplexe z1 = new NbreComplexe(3, 2);   // 3 + 2i
        NbreComplexe z2 = new NbreComplexe(1, -4);  // 1 - 4i

        System.out.print("z1 = "); z1.afficher();  // 3.0 + 2.0i
        System.out.print("z2 = "); z2.afficher();  // 1.0 - 4.0i

        NbreComplexe somme = z1.addition(z2);
        System.out.print("z1 + z2 = "); somme.afficher();  // 4.0 - 2.0i

        NbreComplexe produit = z1.multiplication(z2);
        System.out.print("z1 * z2 = "); produit.afficher(); // 11.0 - 10.0i
    }
}
