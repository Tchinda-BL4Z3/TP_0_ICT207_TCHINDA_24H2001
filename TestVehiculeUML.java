abstract class Vehicule {
    int type; 
    public abstract void seDeplacer();
}

class Train extends Vehicule {
    @Override
    public void seDeplacer() {
        System.out.println("\t Class [Train] \t : Le train se déplace sur des rails. \n");
    }
}

class Voiture extends Vehicule {
    @Override
    public void seDeplacer() {
        System.out.println("\t Class [Voiture] : La voiture se déplace sur la route. \n");
    }
}

class Bateau extends Vehicule {
    @Override
    public void seDeplacer() {
        System.out.println("\t Class [Bateau]\t : Le bateau se déplace sur l'eau. \n");
    }
}

public class TestVehiculeUML {
    public static void main(String[] args) {
        // Polymorphisme : 
        Vehicule[] mesVehicules = new Vehicule[3];
        mesVehicules[0] = new Train();
        mesVehicules[1] = new Voiture();
        mesVehicules[2] = new Bateau();

        System.out.println("\n\t [ --- Démonstration du Polymorphisme --- ] \n");
        for (Vehicule v : mesVehicules) {
            
            v.seDeplacer(); 
        }
    }
}

