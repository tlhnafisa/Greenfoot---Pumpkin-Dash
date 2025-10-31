import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
public class StageScreen2 extends Actor
{
        private GreenfootImage originalImage; 
    private int alpha = 255;             

    public StageScreen2(GreenfootImage img) {
        originalImage = new GreenfootImage(img);
        setImage(new GreenfootImage(originalImage));
    }

    public void act() {
        fadeOut();
    }

    private void fadeOut() {
        if(alpha > 0) {
            alpha -= 4; 
            if(alpha < 0) alpha = 0;

            GreenfootImage img = new GreenfootImage(originalImage);
            img.setTransparency(alpha); 
            setImage(img);
        } else {
            getWorld().removeObject(this);
        }
    }

}
    
