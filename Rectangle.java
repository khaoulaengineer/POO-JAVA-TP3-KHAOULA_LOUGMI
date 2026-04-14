package tp3;
public class Rectangle {

    private double largeur;
    private double hauteur;
    public Rectangle(double largeur, double hauteur) {
        this.largeur = largeur;
        this.hauteur = hauteur;
    } public double surface() {

        return largeur * hauteur;
    }

    public double perimetre() {
        return 2 * (largeur + hauteur);
    }

    public void afficher() {
        System.out.println("Rectangle [largeur=" + largeur + ", hauteur=" + hauteur + "]");
        System.out.println("  Surface   : " + surface());
        System.out.println("  Périmètre : " + perimetre());
    }


    public double getLargeur() {
        return largeur;
    }
    public double getHauteur() {
        return hauteur;
    }
    public void setLargeur(double largeur) {
        this.largeur = largeur;
    }
    public void setHauteur(double hauteur) {
        this.hauteur = hauteur;
    }

    public static void main(String[] args) {
        Rectangle r = new Rectangle(5, 3);
        r.afficher();

    }
}


