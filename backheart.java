import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class backheart here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class backheart extends Heartbar
{
    public backheart() {
            GreenfootImage img = new GreenfootImage(60, 8);
            img.setColor(Color.BLACK);
            img.fillRect(0, 0, 60, 8);
            setImage(img);
        }
}
