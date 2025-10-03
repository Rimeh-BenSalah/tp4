package tp4;

public class Point {
	public int abs;
	public int ord;
	public String nom;
	public Point(int abs,int ord,String nom) {
		this.abs=abs;
		this.ord=ord;
		this.nom=nom;
	}
	public Point() {
		abs=2;
		ord=1;
		nom="a";
	}
	public void afficher() {
		System.out.println(nom+"("+abs+","+ord+")");
	}
	public int distance(Point p) {
	    int x = this.abs - p.abs;
	    int y = this.ord - p.ord;
	    return x * x + y * y;
	}
	@Override
	public String toString() {
	    return nom + "(" + abs + "," + ord + ")";
	}

	}
