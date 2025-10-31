import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Fill extends Heartbar
{
    private int health = 100;   
    private final int maxWidth = 56;
    private final int height = 4;

    public Fill() {
        updateBar();
    }

    public void act() {
        updateBar();
    }

    public void setHealth(int value) {
        health = Math.max(0, Math.min(100, value)); 
        updateBar();
    }

    public void decrease(int amount) {
        setHealth(health - amount); 
    }
    
    public void increase(int amount) {
        setHealth(health + amount); 
    }

    public int getValue() { 
        return health;
    }

    private void updateBar() {
        GreenfootImage img = new GreenfootImage(maxWidth, height);
        img.setColor(Color.RED);
        int currentWidth = (int)(maxWidth * (health / 100.0));
        img.fillRect(0, 0, currentWidth, height);
        setImage(img);
    }
}
