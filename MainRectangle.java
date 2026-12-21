public class MainRectangle {
    public static void main(String[] args) {
        // Test 1 : rectangle non carré
        Rectangle r = new Rectangle(3, 4);
        r.afficher();
        System.out.println("Est un carré : " + r.estCarre());

        System.out.println("--------------------");

        // Test 2 : carré (longueur == largeur)
        Rectangle carre = new Rectangle(5, 5);
        carre.afficher();
        System.out.println("Est un carré : " + carre.estCarre());
    }
}