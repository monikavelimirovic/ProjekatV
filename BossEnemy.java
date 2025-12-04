
public class BossEnemy extends Enemy {
	public BossEnemy(String t,int d,int h,int x,int y,Collidablle c){
		super(t,d,h,x,y,c);
		}
	
	public int getEffectiveDamage(){
		return damage*2;
		}
	}

