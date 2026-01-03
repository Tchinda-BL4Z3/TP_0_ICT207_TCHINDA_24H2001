public class Animal {
    protected String nom;

    public Animal(String nom) {
        this.nom = nom;
    }
    public void crier() {
        System.out.println("\n\t [ L'animal pousse un cri. ]");
    }
    public void crier(String cri) {
        System.out.println(this.nom + "\t crie : " + cri);
    }
    public String getNom() {
        return nom;
    }
    public String getNom(String prefixe) {
        return prefixe + " " + nom;
    }
    @Override
    public String toString() {
        return "\n\t # Animal [" + nom + "]";
    }
}

public class Pangolin extends Animal {
    private int nbEcailles;

    public Pangolin(String nom, int nbEcailles) {
        super(nom);
        this.nbEcailles = nbEcailles;
    }
    public int getNbEcailles() {
        return nbEcailles;
    }
    public void setNbEcailles(int nbEcailles) {
        this.nbEcailles = nbEcailles;
    }
    @Override
    public void crier() {
        System.out.print("\n\t [ Le pangolin '" + nom + "' émet un petit sifflement. ]");
    }
    @Override
    public String toString() {
        return super.toString() + "\n\t Pangolin [nbEcailles = " + nbEcailles + "]";
    }
}

public class PangolinALongueQueue extends Pangolin {
    private int longueurQueue;

    public PangolinALongueQueue(String nom, int nbEcailles, int longueurQueue) {
        super(nom, nbEcailles);
        this.longueurQueue = longueurQueue;
    }
    public int getLongueurQueue() {
        return longueurQueue;
    }
    @Override
    public void crier() {
        System.out.print("\n\t [ Le pangolin à longue queue " + nom + " siffle longuement. ]");
    }
    @Override
    public String toString() {
        return super.toString() + "\n\t PangolinALongueQueue [longueurQueue=" + longueurQueue + "]";
    }
}

public class Canard extends Animal {
    private String couleurPlumes;

    public Canard(String nom, String couleurPlumes) {
        super(nom);
        this.couleurPlumes = couleurPlumes;
    }
    public String getCouleurPlumes() {
        return couleurPlumes;
    }
    @Override
    public void crier() {
        System.out.print("\n\t [ Le canard '" + nom + "' fait : Coin Coin ! ]");
    }
    @Override
    public String toString() {
        return super.toString() + "\n\t Canard [couleurPlumes = " + couleurPlumes + "]";
    }
}

public class Prof extends Animal {
    private int nbEtudiants;

    public Prof(String nom, int nbEtudiants) {
        super(nom);
        this.nbEtudiants = nbEtudiants;
    }
    @Override
    public void crier() {
        System.out.print("\n\t [ Le prof '" + nom + "' s'écrie : Silence dans la salle ! ]");
    }
    public void endormir() {
        System.out.print("\n\t [ Le prof endort ses " + nbEtudiants + " étudiants avec son cours. ]");
    }
    @Override
    public String toString() {
        return super.toString() + "\n\t Prof [nbEtudiants = " + nbEtudiants + "]";
    }
}


public class TestAnimal {
    public static void main(String[] args) {
        Animal[] animaux = new Animal[4];
        animaux[0] = new Canard("Donald", "Blanches");
        animaux[1] = new Pangolin("Pangi", 500);
        animaux[2] = new Prof("M. Dupont", 30);
        animaux[3] = new PangolinALongueQueue("Longui", 450, 80);

        System.out.print("\n\t =====[ Démonstration du polymorphisme : chaque animal crie à sa façon ]===== \n");

        for (Animal a : animaux) {
            System.out.println(a.toString());
            a.crier(); 
            System.out.println("\t");
        }
        System.out.print("\n");
    }
}