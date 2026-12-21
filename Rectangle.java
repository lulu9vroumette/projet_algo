/**
 * Représente un rectangle défini par sa longueur et sa largeur.
 */
public class Rectangle {

    // Attributs (dimensions en unités quelconques)
    private float longueur;
    private float largeur;

    /**
     * Initialise un rectangle avec une longueur et une largeur données.
     */
    public Rectangle(float longueur, float largeur) {
        this.longueur = longueur;
        this.largeur = largeur;
    }

    // Retourne la longueur du rectangle
    public float getLongueur() {
        return longueur;
    }

    // Retourne la largeur du rectangle
    public float getLargeur() {
        return largeur;
    }

    // Met à jour la longueur et retourne la nouvelle valeur
    public float setLongueur(float longueur) {
        this.longueur = longueur;
        return longueur;
    }

    // Met à jour la largeur et retourne la nouvelle valeur
    public float setLargeur(float largeur) {
        this.largeur = largeur;
        return largeur;
    }

    // Calcule et retourne le périmètre : 2 * (longueur + largeur)
    public float calc_perimetre() {
        return 2 * (this.longueur + this.largeur);
    }

    // Calcule et retourne la surface : longueur * largeur
    public float calc_surface() {
        return this.longueur * this.largeur;
    }

    // Affiche les dimensions, le périmètre et la surface dans la console
    public void afficher() {
        System.out.println("Longueur : " + this.longueur);
        System.out.println("Largeur : " + this.largeur);
        System.out.println("Périmètre : " + this.calc_perimetre());
        System.out.println("Surface : " + this.calc_surface());
    }
    // Indique si le rectangle est un carré (longueur égale à la largeur)
    public boolean estCarre() {
        return Float.compare(this.longueur, this.largeur) == 0;
    }
}