import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Ghost extends gameobject
{
    private int speed = 3;         
    private GreenfootImage[] frames;
    private int frame = 0;
    private int frameDelay = 10;
    private int frameCount = 0;
    private int frameIndex = 0;

    public Ghost() {
        loadImages();
        setImage(frames[0]);
        getImage().setTransparency(180); 
    }

    public void act()
    {
        moveLeft();
        animate();
        checkJackCollision();
        checkOutOfScreen();
    }

    private void loadImages() {
        frames = new GreenfootImage[2];
        frames[0] = new GreenfootImage("sprite_0.png");
        frames[1] = new GreenfootImage("sprite_1.png");

        for (GreenfootImage img : frames) {
            img.scale(60, 40);
            img.setTransparency(180);
        }
    }

    private void moveLeft() {
        setLocation(getX() - speed, getY());
    }

    private void animate() {
        frameCount++;
        if (frameCount >= frameDelay) {
            frameCount = 0;
            frame = (frame + 1) % frames.length;
            setImage(frames[frame]);
            getImage().setTransparency(180);
        }
    }

    private void checkJackCollision() {
        Jack jack = (Jack)getOneIntersectingObject(Jack.class);
        if (jack != null) {
            if (jack.fill != null) {
                jack.fill.decrease(1); 
            }
            jack.setLocation(jack.getX() - 10, jack.getY());
        }
    }

    private void checkOutOfScreen() {
        if (getX() < -50) {
            World world = getWorld();
            if (world != null) {
                world.removeObject(this);
            }
        }
    }
}
