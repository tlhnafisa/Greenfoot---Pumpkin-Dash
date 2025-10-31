import greenfoot.*;

public class Heart extends Actor {
    public Heart() {
        setImage("Heart.png");         
        getImage().scale(30, 30); 
    }

    @Override
    public void act() {
        Jack jack = (Jack) getOneIntersectingObject(Jack.class);
        if (jack != null) {
            jack.increaseHealth(1); 
            getWorld().removeObject(this); 
        }
    }
    
}
