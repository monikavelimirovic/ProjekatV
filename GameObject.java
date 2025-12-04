
public abstract class GameObject {

		private int x, y;
		private Collidablle collider;


public GameObject(int x, int y, Collidablle collider) {
	this.x = x;
	this.y = y;
	this.collider = collider;
		}
  public int getX() {
	  return x; }
public int getY() {
	return y; }

public Collidablle getCollider() { 
	return collider; }

public boolean intersects(GameObject o) {
	return collider.intersects(o.getCollider());
		}


		public abstract String getDisplayName();
		}

