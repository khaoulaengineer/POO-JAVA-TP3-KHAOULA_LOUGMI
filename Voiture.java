package tp3;

public class Voiture {final  String marque;
    private double vitesse;
    private static final double VITESSE_MAX = 240.0;
    private static final double VITESSE_MIN = 0.0;

    public Voiture(String marque) {
        this.marque  = marque;
        this.vitesse = 0;
    }
    public void accelerer(double increment) {
        if (increment <= 0) {
            System.out.println("L'incrément doit être positif.");
            return;
        }
        vitesse += increment;
        if (vitesse > VITESSE_MAX) {
            vitesse = VITESSE_MAX;
            System.out.println("Vitesse maximale atteinte : " + VITESSE_MAX + " km/h");
        } else {
            System.out.println(" Accélération → Vitesse actuelle : " + vitesse + " km/h");
        }
    }
    public void freiner(double decrement) {
        if (decrement <= 0) {
            System.out.println(" Le décrément doit être positif.");
            return;
        }
        vitesse -= decrement;
        if (vitesse < VITESSE_MIN) {
            vitesse = VITESSE_MIN;
            System.out.println(" La voiture est à l'arrêt.");
        } else {
            System.out.println(" Freinage → Vitesse actuelle : " + vitesse + " km/h");
        }
    }

    public void afficher() {
        System.out.println("Voiture : " + marque + " | Vitesse : " + vitesse + " km/h");
    }
    public static void main(String[] args) {
        Voiture v = new Voiture("DACIA");

        v.afficher();
        v.accelerer(80);
        v.accelerer(100);
        v.accelerer(100);
        v.freiner(50);
        v.freiner(200);
        v.afficher();
    }
}
