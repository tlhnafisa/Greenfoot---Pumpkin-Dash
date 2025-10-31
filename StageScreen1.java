import greenfoot.*; 
public class StageScreen1 extends Actor
{
    private GreenfootImage originalImage;
    private int alpha = 255;             
    public StageScreen1(GreenfootImage img) {
        originalImage = new GreenfootImage(img);
        setImage(new GreenfootImage(originalImage));
    }

    public void act() {
        fadeOut();
    }

    private void fadeOut() {
        if(alpha > 0) {
            alpha -= 3; 
            if(alpha < 0) alpha = 0;

            GreenfootImage img = new GreenfootImage(originalImage);
            img.setTransparency(alpha); 
            setImage(img);
        } else {
            getWorld().removeObject(this);
        }
    }

}
