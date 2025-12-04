
public class CircleCollider implements Collidablle {

    int cx, cy, r;

    public CircleCollider(int cx, int cy, int r) {
        if (r <= 0) throw new IllegalArgumentException();
        this.cx = cx; this.cy = cy; this.r = r;
    }

    private int clamp(int val, int min, int max) {
        return Math.max(min, Math.min(max, val));
    }

    public boolean intersects(Collidablle other) {
        if (other instanceof CircleCollider c) {
            int dx = cx - c.cx;
            int dy = cy - c.cy;
            return dx*dx + dy*dy <= (r + c.r) * (r + c.r);
        }

        if (other instanceof RectangleCollider rec) {
            int px = clamp(cx, rec.getX(), rec.getX() + rec.getW());
            int py = clamp(cy, rec.getY(), rec.getY() + rec.getH());
            int dx = cx - px;
            int dy = cy - py;
            return dx*dx + dy*dy <= r*r;
        }

        return false;
    }
}

