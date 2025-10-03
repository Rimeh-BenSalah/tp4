package tp4;

public class Test_Segment {

	public static void main(String[] args) {
		Point p1 = new Point(1, 0,"a");
		System.out.println(p1);
        Point p2 = new Point(2, 3,"b");
        System.out.println(p2);
        Point p3 = new Point(4, 0,"c");
        System.out.println(p3);
        Segment s1 = new Segment(p1, p2);
        Segment s2 = new Segment();
        System.out.println("S1:"+ s1);
        System.out.println("Longueur du s1:"+ s1.longueur());
        System.out.println("S2:"+ s2);
        System.out.println("Longueur du s2:"+ s2.longueur());
        System.out.println( p3 + " appartient au s1? " + s1.appartient(p3));
        s1.translaterSeg(3,1);
        System.out.println(s1);
        
	}

}
