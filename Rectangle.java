public class Rectangle {

    //attributs
    private float longueur;
    private float largeur;

        //constructeur
    public Rectangle(float longueur, float largeur) {
        this.longueur = longueur;
        this.largeur = largeur;
    }

    public float getLongueur() {
        return longueur;
    }

    public float getLargeur() {
        return largeur;
    }

    public float setLongueur(float longueur) {
        this.longueur = longueur;
        return longueur;
    }
    public float setLargeur(float largeur) {
        this.largeur = largeur;
        return largeur;
    }
    public float calc_perimetre() {
        return 2 * (this.longueur + this.largeur);
    }
    public float calc_surface() {
        return this.longueur * this.largeur;
    }
public void afficher(){
    System.out.println ("Longueur : " + this.longueur);
    System.out.println ("Largeur : " + this.largeur);
    System.out.println ("Périmètre : " + this.calc_perimetre());
    System.out.println ("Surface : " + this.calc_surface());
}
}
