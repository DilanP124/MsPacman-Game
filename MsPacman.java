// Dilan Patel
// 2-24-2026
// Assignment 3 - View (camera follow + draws model)

import java.awt.image.BufferedImage;
import java.awt.Graphics;
import javax.imageio.ImageIO;
import java.io.File;

public class MsPacman extends Sprite {
    private int px, py;
    private int vx, vy; // Velocity in x and y directions
    
    private int dir = 0;
    private int frame = 0;
    private int animTick = 0;

    private double speed = 6.0;
    
    private static BufferedImage[][] images = null;
    
    public MsPacman(int x, int y) {
        this.x = x;
        this.y = y;
        this.w = 32; // Assuming a width of 32 pixels
        this.h = 32; // Assuming a height of 32 pixels

        lazyLoadImages();
    }

    private static void lazyLoadImages() 
    {
        if(images != null)
            return;

        images = new BufferedImage[4][3];
        try
        {
            int k = 1;
            for(int d = 0; d < 4; d++) {
                for(int f = 0; f < 3; f++) {
                    images[d][f] = ImageIO.read(new File("images/mspacman" + k + ".png"));
                    k++;
                }
            }
        }
        catch(Exception e)
        {
            e.printStackTrace(System.err);
            System.exit(1);
        }
    }

    public void drawMsPacman(Graphics g, int scrollPos)
    {
        g.drawImage(getImage(), x, y - scrollPos, w, h, null);
    }

    public void setVelocity(int vx, int vy) {
        this.vx = vx;
        this.vy = vy;

        if(vx > 0) dir = 2; // Right
        else if(vx < 0) dir = 0; // Left
        else if(vy > 0) dir = 3; // Down
        else if(vy < 0) dir = 1; // Up
    }

    public boolean update()
	{
		// save previous position for collision resolution
		px = x;
		py = y;

		boolean moving = (vx != 0 || vy != 0);

		if(moving)
		{
			x += (int)Math.round(vx * speed);
			y += (int)Math.round(vy * speed);

			// animate only while moving
			animTick++;
			if(animTick >= 2)
			{
				animTick = 0;
				frame = (frame + 1) % 3;
			}
		}
		else
		{
			// idle frame
			frame = 0;
			animTick = 0;
		}

		// doorway wrap (horizontal)
		if(x < -w) x = Game.VIEW_WIDTH;
		if(x > Game.VIEW_WIDTH) x = -w;

        return true;
	}


   public BufferedImage getImage()
	{
		lazyLoadImages();
		return images[dir][frame];
	}

	// Manual overlap test (no Rectangle)
	public static boolean overlaps(int ax1, int ay1, int ax2, int ay2,            int bx1, int by1, int bx2, int by2)
	{
		return ax1 < bx2 && ax2 > bx1 && ay1 < by2 && ay2 > by1;
	}
    
   

    public int left() { return x; }
    public int right() { return x + w; }
    public int top() { return y; }
    public int bottom() { return y + h; }

    public int prevLeft() { return px; }
    public int prevRight() { return px + w; }
    public int prevTop() { return py; }
    public int prevBottom() { return py + h; }

    public void setX(int x) { this.x = x;}
    public void setY(int y) { this.y = y;}

    public void draw(Graphics g, int scrollPos) {
        g.drawImage(getImage(), x, y - scrollPos, w, h, null);
    }

    public Json marshal() {
        Json ob = Json.newObject();
        ob.add("x", x);
        ob.add("y", y);
        ob.add("w", w);
        ob.add("h", h);
        return ob;
    }

    public boolean isMsPacman() { return true; }

    public String toString()
    {
        return "MsPacman at (" + x + ", " + y + ", " + w + ", " + h + ")";
    }
}