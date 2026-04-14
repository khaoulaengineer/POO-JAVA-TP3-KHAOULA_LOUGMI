package tp3;

public class Point {
    double x , y;
    public Point (){
        this.x = 0 ;
        this.y = 0 ;

    }
    public Point (double x , double y){
        this.x = x ;
        this.y = y ;
    }
    public void afficher (Point p){

        System.out.println("Point("+ p.x +","+ p.y +")");
    }
    public void deplacer( Point p ,double dx , double dy){
        p.x += dx ;
        p.y += dy ;
    }
    double Distance(Point p, Point q){

        return Math.sqrt(Math .pow(q.x- p.x,2)+Math.pow(q.y-p.y ,2));
    }
    public  void main(String[] args) {
        Point a = new Point(2, 5);
        Point b = new Point(-1, 6);

        afficher(a);
        deplacer(a, 3.0, 2.0);
        afficher(a);

        double d = Distance(a, b);
        System.out.println("Distance : " + d);
    }
    }


