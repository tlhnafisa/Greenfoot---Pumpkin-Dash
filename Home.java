import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Home here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Home extends World
{

    private GreenfootSound homeMusic = new GreenfootSound("home.mp3");
    public Home()
    {    
        super(600,400,1); 
        homeMusic.playLoop();
        setBackground("1.png"); 
        prepare();
    }
    
    private void prepare() {
    start Start = new start();
    addObject(Start, 280, 270);   
    }
    
    public void act() {
        checkStart();
    }
        
    private void checkStart() {
        if (Greenfoot.mouseClicked(null)) {
            MouseInfo mouse = Greenfoot.getMouseInfo();
            
            if (mouse != null) {
                int mx = mouse.getX();
                int my = mouse.getY();
                java.util.List<start> clicked = getObjectsAt(mx, my, start.class);
                if (!clicked.isEmpty()) {
                    homeMusic.stop();
                    Greenfoot.setWorld(new bg1());
                }
            }
        }
    }
}
