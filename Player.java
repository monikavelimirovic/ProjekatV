
public class Player extends GameObject {
	private String name;
    private int health;

    public Player(String name, int health, int x, int y, Collidablle col) {
        super(x, y, col);

        try {
           if (name == null) throw new IllegalArgumentException("Ime je prazno!");
            
            name = name.trim();
           if (name.isEmpty()) 
                throw new IllegalArgumentException("Ime ne moze biti prazno!");

        
          if (!Character.isUpperCase(name.charAt(0)))
                throw new IllegalArgumentException("Prvo slovo imena mora bit veliko");

    
          if (health < 0 || health > 100)
                throw new IllegalArgumentException("Health mora biti izmkedju 0 i 100");

            this.name = name;
            this.health = health;

        } catch (IllegalArgumentException ex) {
            System.out.println("Nastao je problem u pravljenju playera: " + ex.getMessage());
            throw ex;
        }
    }

 public int getHealth() {
        return health;}

  public void setHealth(int h) {
       if (h < 0) h = 0;
      if (h > 100) h = 100;
      this.health = h;
    }

    @Override
    public String getDisplayName() {
        return name;
    }

    @Override
    public String toString() {
        return "Player[name=" + name + ", health=" + health +
               ", x=" + getX() + ", y=" + getY() + "]";
    }
}

