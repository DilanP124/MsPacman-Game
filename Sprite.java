// Dilan Patel
// 2-24-2026
// Assignment 3 - View (camera follow + draws model)
import java.awt.Graphics;

public abstract class Sprite {
    
    protected int x;
    protected int y;
    protected int w;
    protected int h;

    public abstract boolean update();
    public abstract void draw(Graphics g, int scrollPos);
    public abstract Json marshal();

    public boolean isTile() {
        return false;
    }

    public boolean isMsPacman() {
        return false;
    }

    public boolean isGhost() {
        return false;
    }

    public boolean isFruit() {
        return false;
    }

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

    public boolean overlaps(Sprite s) {
        return this.x < s.x + s.w && this.x + this.w > s.x &&
               this.y < s.y + s.h && this.y + this.h > s.y;
    }

    public String toString() {
        return "Sprite at (" + x + ", " + y + ", " + w + ", " + h + ")";
    }
}
