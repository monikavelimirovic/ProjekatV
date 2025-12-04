
public class RectangleCollider implements Collidablle {
 private int x;
 private int y;
 private int w;
 private int h;
 
 public int getX(){ 
	 return x; }
 public int getY(){
	 return y; }
 public int getW(){
	 return w; }
 public int getH(){
	 return h; }
	
public RectangleCollider(int x, int y, int w, int h) {
	this.x=x;
	this.y=y;
	this.w=w;
	this.h=h;}



public boolean intersects(Collidablle p) {
	if (p instanceof RectangleCollider pr) {
	return x < pr.x + pr.w && x + w > pr.x && y < pr.y + pr.h && y + h > pr.y;
	}
	return p.intersects(this);
	}

}
