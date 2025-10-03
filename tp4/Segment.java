package tp4;

public class Segment {
	public Point extr1;
	public Point extr2;
	public Segment(Point extr1,Point extr2) {
		this.extr1=extr1;
		this.extr2=extr2;
	}
	public Segment() {
		extr1 = new Point(2, 3,"c");
		extr2 = new Point(1, 1,"d");
		}
    @Override
    public String toString() {
        return ("[" + extr1  +  extr2 + "]");
    }
    public double longueur() {
        return extr1.distance(extr2);
    }
    public boolean appartient(Point p) {
        if (extr1.ord == extr2.ord) {
            if (extr1.abs < extr2.abs) {
                return p.ord == extr1.ord && p.abs >= extr1.abs && p.abs <= extr2.abs;
            } else {
                return p.ord == extr1.ord && p.abs >= extr2.abs && p.abs <= extr1.abs;
            }
        }
        if (extr1.abs == extr2.abs) {
            if (extr1.ord < extr2.ord) {
                return p.abs == extr1.abs && p.ord >= extr1.ord && p.ord <= extr2.ord;
            } else {
                return p.abs == extr1.abs && p.ord >= extr2.ord && p.ord <= extr1.ord;
            }
        }
        return false;
    }
    public void translaterSeg(int a, int b) {
        extr1.abs += a;
        extr1.ord += b;
        extr2.abs += a;
        extr2.ord += b;
    }
}
