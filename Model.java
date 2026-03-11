// Dilan Patel
// 2-24-2026
// Assignment 3 - View (camera follow + draws model)
import java.util.Iterator;
import java.util.ArrayList;
import java.awt.Graphics;

public class Model
{
	
	private ArrayList<Sprite> sprites;
	private MsPacman msPacman;

	public Model()
	{
		sprites = new ArrayList<Sprite>();
		msPacman = new MsPacman(200, 200);
		sprites.add(msPacman);
	}

	public void update()
	{
		msPacman.update();

		for(Sprite s : sprites) {
			if(s.isTile()) {
				Tile t = (Tile)s;

				// Check for collision with MsPacman
			int tx1 = t.getX();
			int ty1 = t.getY();
			int tx2 = t.getX() + t.getW();
			int ty2 = t.getY() + t.getH();

			int px1 = msPacman.left();
			int py1 = msPacman.top();
			int px2 = msPacman.right();
			int py2 = msPacman.bottom();

			if(MsPacman.overlaps(px1, py1, px2, py2, tx1, ty1, tx2, ty2)) {
				
				int prevL = msPacman.prevLeft();
				int prevR = msPacman.prevRight();
				int prevT = msPacman.prevTop();
				int prevB = msPacman.prevBottom();

				if(prevR <= tx1)
				{ msPacman.setX(tx1 - msPacman.getW()); }
				else if(prevL >= tx2)
				{ msPacman.setX(tx2); }
				else if(prevB <= ty1)
				{ msPacman.setY(ty1 - msPacman.getH()); }
				else if(prevT >= ty2)
				{ msPacman.setY(ty2); }
			}
		}
	}
}
	

	public void drawMsPacman(Graphics g, int scrollPos) {
		msPacman.drawMsPacman(g, scrollPos);
	}

	public MsPacman getmsPacman() {
		return msPacman;
	}

	public void setMsPacmanVelocity(int vx, int vy) {
		msPacman.setVelocity(vx, vy); 
	}

	public ArrayList<Sprite> getSprites() {
		return sprites;
	}

	public boolean tileExistsAt(int x, int y) {
		for(Sprite s : sprites) {
			if(s.isTile() && s.getX() == x && s.getY() == y) {
				return true;
			}
		}
		return false;
	}

	public void addSprite(Sprite s) {
		sprites.add(s);
	}	

	public void clear() {
		sprites.clear();
		sprites.add(msPacman);
	}
		//Removes one tile
	public void removeTileAt(int mx, int my)
	{
		Iterator<Sprite> iter = sprites.iterator();
		while(iter.hasNext()) {
			Sprite s = iter.next();
			if(s.isTile()) {
				Tile t = (Tile)s;
				if(t.contains(mx, my)) {
					iter.remove();
					return;
				}
			}
		}
	}

	public Json marshal()
	{
		Json ob = Json.newObject();
		Json spriteList = Json.newList();

		for(Sprite s : sprites) {
			spriteList.add(s.marshal());
			}

		ob.add("sprites", spriteList);
		return ob;
	}


	public void unmarshal(Json ob)
	{
		sprites.clear();
		sprites.add(msPacman); // Add MsPacman back to the list

		Json spriteList = ob.get("tiles");
		for(int i = 0; i < spriteList.size(); i++)
		{
			Json spriteOb = spriteList.get(i);
			Tile tile = new Tile(spriteOb);
			sprites.add(tile);
		}
	}

}
