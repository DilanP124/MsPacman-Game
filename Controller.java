// Dilan Patel
// 2-24-2026
// Assignment 3 - View (camera follow + draws model)
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

public class Controller implements ActionListener, MouseListener, KeyListener
{
	private boolean keepGoing = true;
	private View view;
	private Model model;

	// True adds green while false removes red
	private boolean addMapItem = true;

	// Start in play mode
	private boolean editMode = false;
	
	private boolean keyLeft;
	private boolean keyRight;
	private boolean keyUp;
	private boolean keyDown;

	public Controller(Model m)
	{
		model = m;
		model.unmarshal(Json.load("map.json"));
	}

	public void actionPerformed(ActionEvent e)
	{
		// The Button was pushed I.E. removes itself
		//if(view != null)
			//view.removeButton();
	}

	public boolean isEditMode() {
		return editMode;
	}	

	public boolean isAddMapItem() {
		return addMapItem;
	}

	public boolean update()
	{	
		if(!editMode)
		{
			int vx = 0, vy = 0;
			if(keyLeft) vx -= 1;
			if(keyRight) vx += 1;
			if(keyUp) vy -= 1;
			if(keyDown) vy += 1;

			//If moving horizontally, ignore vertical movement and vice versa
			if(vx != 0) vy = 0;

			model.setMsPacmanVelocity(vx, vy);
		}
		else {
			model.setMsPacmanVelocity(0, 0);
		}

		// Camera follows MsPacman vertically
		if(view != null)
			view.cameraFollowMsPacman();

		return keepGoing;
	}


	// Keyboard elements
	public void mousePressed(MouseEvent e)
	{
		if(!editMode) return;

		int worldY = e.getY() + view.getScrollPos();
		int worldX = e.getX();

		if(addMapItem) 
		{
			int x = Math.floorDiv(worldX, Tile.TILE_SIZE) * Tile.TILE_SIZE;
			int y = Math.floorDiv(worldY, Tile.TILE_SIZE) * Tile.TILE_SIZE;
			if(!model.tileExistsAt(x, y))
				model.addSprite(new Tile(x, y));
		}
		else {
			model.removeTileAt(e.getX(), worldY);
		}
	
	}

	public void mouseClicked(MouseEvent e) { }
	public void mouseReleased(MouseEvent e) {    }
	public void mouseEntered(MouseEvent e) {    }
	public void mouseExited(MouseEvent e) {    }

	public void keyPressed(KeyEvent e) {
		int code = e.getKeyCode();
		if(code == KeyEvent.VK_LEFT) keyLeft = true;
		if(code == KeyEvent.VK_RIGHT) keyRight = true;
		if(code == KeyEvent.VK_UP) keyUp = true;
		if(code == KeyEvent.VK_DOWN) keyDown = true;
	}

	public void setView(View v) { view = v; }
	public void keyReleased(KeyEvent e) 
	{
		if(e.getKeyCode() == KeyEvent.VK_ESCAPE)
			System.exit(0);
	
		int code = e.getKeyCode();
		if(code == KeyEvent.VK_LEFT) keyLeft = false;
		if(code == KeyEvent.VK_RIGHT) keyRight = false;
		if(code == KeyEvent.VK_UP) keyUp = false;
		if(code == KeyEvent.VK_DOWN) keyDown = false;

		char key = Character.toLowerCase(e.getKeyChar());
		if(key == 'q')
		{
			System.exit(0);
		}

		if(key == 'e')
		{
			editMode = !editMode;

			if(editMode)
				addMapItem = true;
		}

		else if(key == 'a' && editMode)
		{
			addMapItem = true;
		}

		else if(key == 'r' && editMode)
		{
			addMapItem = false;
		}

		else if(key == 'c' && editMode)
		{
			model.clear();
		}

		else if(key == 's')
		{
			Json ob = model.marshal();
			ob.save("map.json");
		}

		else if(key == 'l')
		{
			Json ob = Json.load("map.json");
			model.unmarshal(ob);
		}
	}

public void keyTyped(KeyEvent e) {    }

}