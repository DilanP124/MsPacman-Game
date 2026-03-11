// Dilan Patel
// 2-24-2026
// Assignment 3 - View (camera follow + draws model)

import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.awt.Graphics;

public class Tile extends Sprite{
    
    public static final int TILE_SIZE = 40;

    private int imageNum;

    private static BufferedImage[] images = null;

    public Tile(int x, int y) {
        this.x = x;
        this.y = y;
        this.w = TILE_SIZE;
        this.h = TILE_SIZE;

        this.imageNum = (((x+y)/TILE_SIZE) % 2) + 1;

        lazyLoadImages();
    }

    public Tile(Json ob)
    {
        x = (int)ob.getLong("x");
        y = (int)ob.getLong("y");
        w = (int)ob.getLong("w");
        h = (int)ob.getLong("h");
        imageNum = (int)ob.getLong("img");

        lazyLoadImages();
    }

    private static void lazyLoadImages()
    {
        if(images != null)
            return;

        images = new BufferedImage[2];
        try 
        {
            images[0] = ImageIO.read(new File("images/tile1.png"));
            images[1] = ImageIO.read(new File("images/tile2.png"));
        }
        catch(Exception e)
        {
            e.printStackTrace(System.err);
            System.exit(1);
        }
    }

    public BufferedImage getImage()
    {
        lazyLoadImages();
        int idx = imageNum - 1;
        if(idx < 0) idx = 0;
        if(idx > 1) idx = 1;
        return images[idx];
    }

    public static BufferedImage getImageByNum(int num)
    {
        lazyLoadImages();
        if(num == 2) return images[1];
        return images[0];
    }

    public boolean update()
    {
        return true;
    }

    public void draw(Graphics g, int scrollPos)
    {
        g.drawImage(getImage(), x, y - scrollPos, w, h, null);
    }

    public Json marshal()
    {
        Json ob = Json.newObject();
        ob.add("x", x);
        ob.add("y", y);
        ob.add("w", w);
        ob.add("h", h);
        ob.add("img", imageNum);
        return ob;
    }

    public boolean contains(int mx, int my)
    {
        return mx >= x && mx < x + w && my >= y && my < y + h;
    }

    public boolean isTile() {
        return true;
    }

    public String toString()
    {
        return "Tile at (" + x + ", " + y + ", " + w + ", " + h + ")";
    }   

    //Getters for the tile's position and size
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }   

    public int getW() {
        return w;
    }

    public int getH() {
        return h;
    }


    //Setters for the tile's position
    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setW(int w) {
        this.w = w;
    }

    public void setH(int h) {
        this.h = h;
    }


}
