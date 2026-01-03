public class Point{
    public static void main(String[] args) {

        System.out.println("\n\t ======[ Creation d'une class : `Point(x, y)` ]====== \n");    
    }

    double x, y;
    Point(double a, double b){
        int n;
        x = a;
        y = b;
    }
    Point(){
        x = 0;
        y = 0;
    }
    void deplacer(double dx, double dy){
        x = x + dx;
        y = y + dy;
    }

}
