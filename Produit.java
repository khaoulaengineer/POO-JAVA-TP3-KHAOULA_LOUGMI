package tp3;

import java.util.ArrayList;

 class Produit {



    private int    id;
    private String nom;
    private String description;
    private double prix;
    private int    quantite;

    private static ArrayList<Produit> catalogue = new ArrayList<>();
    private static int compteurId = 1;  // Auto-incrément d'ID


    public Produit(String nom, String description, double prix, int quantite) {
        this.id          = compteurId++;
        this.nom         = nom;
        this.description = description;
        this.prix        = prix;
        this.quantite    = quantite;
    }

    public static void ajouterProd(String nom, String description, double prix, int quantite) {
        Produit p = new Produit(nom, description, prix, quantite);
        catalogue.add(p);
        System.out.println(" Produit ajouté : " + p);
    }
    public static void modifierProd(int id, String nouveauNom, String nouvelleDesc,
                                    double nouveauPrix, int nouvelleQte) {
        Produit p = getProduitByID(id);
        if (p == null) {
            System.out.println(" Produit ID=" + id + " introuvable.");
            return;
        }
        p.nom         = nouveauNom;
        p.description = nouvelleDesc;
        p.prix        = nouveauPrix;
        p.quantite    = nouvelleQte;
        System.out.println(" Produit modifié : " + p);
    }

    /** Supprimer un produit par son ID */
    public static void supprimerProd(int id) {
        Produit p = getProduitByID(id);
        if (p == null) {
            System.out.println("Produit ID=" + id + " introuvable.");
            return;
        }
        catalogue.remove(p);
        System.out.println("Produit ID=" + id + " supprimé.");
    }
    public static Produit getProduitByID(int id) {
        for (Produit p : catalogue) {
            if (p.id == id) return p;
        }
        return null;
    }
    public static void getAllProduit() {
        if (catalogue.isEmpty()) {
            System.out.println("Le catalogue est vide.");
            return;
        }
        System.out.println("------ Catalogue des Produits -------");
        for (Produit p : catalogue) {
            System.out.println(p);
        }
    }
    @Override
    public String toString() {
        return "[ID=" + id + "] " + nom
                + " | " + description
                + " | Prix: " + prix + " DH"
                + " | Qté: " + quantite;
    }
    public int    getId()          {
        return id;
    }
    public String getNom()         {
        return nom;
    }
    public String getDescription() {
        return description;
    }
    public double getPrix()        {
        return prix;
    }
    public int    getQuantite()    {
        return quantite;
    }

    public static void main(String[] args) {

        Produit.ajouterProd("Laptop",    "PC portable 15 pouces", 8500, 10);
        Produit.ajouterProd("Souris",    "Souris sans fil",        150,  50);
        Produit.ajouterProd("Clavier",   "Clavier mécanique",      350,  30);

        Produit.getAllProduit();

        System.out.println();
        Produit.modifierProd(2, "Souris Pro", "Souris ergonomique Bluetooth", 200, 45);
        Produit trouve = Produit.getProduitByID(1);
        System.out.println("Produit trouvé : " + trouve);

        Produit.supprimerProd(3);

        System.out.println();

        Produit.getAllProduit();
    }
 }

