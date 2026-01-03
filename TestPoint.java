class Point {
    double x, y;

    Point(double a, double b) {
        this.x = a;
        this.y = b;
    }

    Point() {
        this.x = 0;
        this.y = 0;
    }

    void deplacer(double dx, double dy) {
        this.x = this.x + dx;
        this.y = this.y + dy;
    }

    void afficher() {
        System.out.println("\n\t [ Point: (" + this.x + ", " + this.y + ") ]");
    }

    double distance(Point p) {
    	return Math.sqrt((this.x - p.x)*(this.x - p.y) + (this.y - p.y)*(this.y - p.y));
        // return Math.sqrt(Math.pow(this.x - p.x, 2) + Math.pow(this.y - p.y, 2)); 
        // Formule : racine((x2-x1)² + (y2-y1)²)
    }
}

public class TestPoint {
    public static void main(String[] args) {
    
        // Création (appel constructeur avec paramètres)
        Point p1 = new Point(3, 1); 
        // Création (appel constructeur par défaut)
        Point p2 = new Point();       
        // Création d'un troisième point
        Point p3 = new Point(3, 1);

        System.out.println("\n\t ======[ Creation de Points Coordonnees(x, y) ]======");
        System.out.println("\n\t [ Coordonnées initiales P2: " + p2.x + " ," + p2.y +" ] \n");
        
        System.out.print("\t ==> Point : P3 ");
        p3.afficher();

        System.out.println("\t [ Distance P1 - P2: " + p1.distance(p2) +" ] \n");
        System.out.println("\t [ Déplacement de P3 de (-3, -2) ]");
        p3.deplacer(-3, -2);
        System.out.print("\n\t ==> P3 après déplacement : ");
        p3.afficher();
        System.out.print("\n");
    }
}
