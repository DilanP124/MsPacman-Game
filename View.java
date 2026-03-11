// Dilan Patel
// 2-24-2026
// Assignment 3 - View (camera follow + draws model)
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Dimension;

public class View extends JPanel
{
	private Model model;
	private Controller controller;

	private int scrollPos;

	public static final int VIEW_W = 500;
	public static final int VIEW_H = 500;

	public View(Controller c, Model m)
	{
		controller = c;
		model = m;
		scrollPos = 0;

		this.setPreferredSize(new Dimension(VIEW_W, VIEW_H));
	}

	public int getScrollPos()
	{
		return scrollPos;
	}

	public void setScrollPos(int s)
	{
		scrollPos = s;
	}

	public void cameraFollowMsPacman()
	{
		int desired = model.getmsPacman().getY() - VIEW_H / 2;

		// clamp
		if(desired < 0) desired = 0;
		int maxScroll = Game.WORLD_HEIGHT - VIEW_H;
		if(desired > maxScroll) desired = maxScroll;

		scrollPos = desired;
	}

	@Override
	public void paintComponent(Graphics g)
	{
		super.paintComponent(g);

		// Background
		g.setColor(new Color(254, 189, 149));
		g.fillRect(0, 0, this.getWidth(), this.getHeight());

		// Tiles
		for(Sprite s : model.getSprites())
		{
			s.draw(g, scrollPos);
		}
		
		// Edit-mode indicator
		if(controller != null && controller.isEditMode())
		{
			if(controller.isAddMapItem())
				g.setColor(Color.GREEN);
			else
				g.setColor(Color.RED);

			g.fillRect(0, 0, 100, 100);

			// preview tile
			g.drawImage(Tile.getImageByNum(1), 10, 10, Tile.TILE_SIZE, Tile.TILE_SIZE, null);
		}
	}
}