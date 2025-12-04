
public class Enemy extends GameObject implements Attacker {
	 protected String type;
	    protected int damage;
	    protected int health;

	  public Enemy(String type, int damage, int health, int x, int y, Collidablle col) {
	        super(x, y, col);

	 try {
	       if (type == null || type.trim().isEmpty())
	               throw new IllegalArgumentException("Tip neprijatelja ne moze bit prazan.");
	       if (damage < 0 || damage > 100)
	                throw new IllegalArgumentException("Damage mora bit izmedju 0-100");
           if (health < 0 || health > 100)
	                throw new IllegalArgumentException("Healthy mora biti izmedju 0-100.");

	            this.type = type.trim();
	            this.damage = damage;
	            this.health = health;

	        } catch (IllegalArgumentException e) {
	            System.out.println("Greska u konstruisanju neprijatelja: " + e.getMessage());
	            throw e;
	        }
	    }

	    @Override
	    public int getEffectiveDamage() {
	        return damage;
	    }

	    @Override
	    public String toString() {
	        return "Enemy[type=" + type +
	               ", damage=" + damage +
	               ", health=" + health +
	               ", x=" + getX() +
	               ", y=" + getY() + "]";
	    }

		@Override
		public String getDisplayName() {
			return type;
		}
	}

