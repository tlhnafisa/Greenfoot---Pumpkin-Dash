import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Jack extends gameobject
{
    private int gravity = 1;
    private int speed = 3;
    private int jumpStrength = -15;
    private int vy = 0;
    private boolean facingLeft = false;
    private boolean isJumping = false, isOnGround = false;
    private boolean isDead = false;
    private boolean autoMoveToCenter = true;
    private boolean playerControlEnabled = false;

    private GreenfootImage[] idleFrames;
    private GreenfootImage[] walkFrames;
    private GreenfootImage[] jumpFrames;
    private GreenfootImage[] deadFrames;
    private int frame = 0;
    private int frameCount = 0;
    private int frameDelay = 7;
    private String currentAnim = "idle";


    public Fill fill;
    public backheart backHeart;
    private int health = 5;      
    private int maxHealth = 5;
    
    private int hitTimer = 0;
    private boolean isFlashing = false;

    public Jack() {
        loadAnimations();
        setImage(idleFrames[0]);

        fill = new Fill();
        backHeart = new backheart();
    }

    @Override
    public void addedToWorld(World world) {
    if (world != null && (fill == null || backHeart == null || fill.getWorld() == null)) {
        fill = new Fill();
        backHeart = new backheart();
        world.addObject(backHeart, getX(), getY() - 60);
        world.addObject(fill, getX(), getY() - 60);
    }
    }

    public void act() {
        handleInput();
        applyGravity();
        updatePosition();
        animate(currentAnim, frameDelay);
        checkCandy();
        checkGhostCollision();
        checkFinish();
        checkHealth();
        checkHeartPickup();

        if (getWorld() != null) {
            backHeart.setLocation(getX(), getY() - 60);
            fill.setLocation(getX(), getY() - 60);
        }
        
        if (hitTimer > 0) {
            hitTimer--;
            if (hitTimer == 0) isFlashing = false;
        }
        
        if (autoMoveToCenter) {
            moveToCenter();
            return;
        }
    
        if (playerControlEnabled) {
            updatePosition(); 
        }
        
        if (fill != null && backHeart != null) {
            fill.setLocation(getX(), getY() - 60);
            backHeart.setLocation(getX(), getY() - 60);
        }

        checkObstacleCollision();
    }

    private void loadAnimations() {
        try {
            idleFrames = new GreenfootImage[] {
                new GreenfootImage("Idle (1).png"),
                new GreenfootImage("Idle (3).png"),
                new GreenfootImage("Idle (5).png")
            };
            walkFrames = new GreenfootImage[] {
                new GreenfootImage("Walk (1).png"),
                new GreenfootImage("Walk (3).png"),
                new GreenfootImage("Walk (6).png")
            };
            jumpFrames = new GreenfootImage[] {
                new GreenfootImage("Jump (1).png"),
                new GreenfootImage("Jump (5).png"),
                new GreenfootImage("Jump (7).png")
            };
            deadFrames = new GreenfootImage[] {
                new GreenfootImage("Dead (1).png"),
                new GreenfootImage("Dead (4).png"),
                new GreenfootImage("Dead (10).png")
            };

            scaleAll(idleFrames, 60, 80);
            scaleAll(walkFrames, 60, 80);
            scaleAll(jumpFrames, 60, 80);
            scaleAll(deadFrames, 60, 80);
        }
        catch (Exception e) {
            System.out.println("Error loading animations: " + e.getMessage());
        }
    }
    
    private void updatePosition() {
    ScrollableWorld world = (ScrollableWorld) getWorld();
    if (world == null) return;

    int worldCenter = world.getWidth() / 2;
    int moveSpeed = 3;
    boolean moved = false; 

    if (Greenfoot.isKeyDown("right")) {
        facingLeft = false;
        currentAnim = "walk";
        int oldX = getX();

        if (getX() < worldCenter) {
            setLocation(getX() + moveSpeed, getY());
        } else {
            if (world.getScrollX() - moveSpeed >= -(world.getVirtualWidth() - world.getWidth())) {
                world.scrollWorld(-moveSpeed);
            } else if (getX() + moveSpeed < world.getWidth() - getImage().getWidth() / 2) {
                setLocation(getX() + moveSpeed, getY());
            }
        }

        checkObstacleCollision();
        if (getX() != oldX) moved = true;
        } else if (Greenfoot.isKeyDown("left")) {
            facingLeft = true;
            currentAnim = "walk";
            
            int oldX = getX();
    
            if (getX() > 100) {
                setLocation(getX() - moveSpeed, getY());
            } else if (world.getScrollX() + moveSpeed <= 0) {
                world.scrollWorld(moveSpeed);
            } else if (getX() - moveSpeed > getImage().getWidth() / 2) {
                setLocation(getX() - moveSpeed, getY());
            }
            checkObstacleCollision();
    
            if (getX() != oldX) moved = true;
            }else {
                if (isOnGround) currentAnim = "idle";
                }
            if (!moved && (Greenfoot.isKeyDown("left") || Greenfoot.isKeyDown("right"))) {
            currentAnim = "walk";
        }
    }

    private void animate(String action, int delay) {
        GreenfootImage[] frames = switch (action) {
            case "walk" -> walkFrames;
            case "jump" -> jumpFrames;
            case "dead" -> deadFrames;
            default -> idleFrames;
        };

        if (frames == null || frames.length == 0) return;

        frameCount++;
        if (frameCount >= delay) {
            frameCount = 0;
            frame = (frame + 1) % frames.length;
        }

        GreenfootImage img = new GreenfootImage(frames[frame]);
        if (facingLeft) img.mirrorHorizontally();
        if (isFlashing && hitTimer % 10 < 5) img.setTransparency(80);
        setImage(img);
    }

    private void scaleAll(GreenfootImage[] frames, int w, int h) {
        for (GreenfootImage f : frames) if (f != null) f.scale(w, h);
    }

    private void handleInput() {
        if (Greenfoot.isKeyDown("right")) {
            facingLeft = false;
            currentAnim = "walk";
            moveHorizontally(speed);
        } else if (Greenfoot.isKeyDown("left")) {
            facingLeft = true;
            currentAnim = "walk";
            moveHorizontally(-speed);
        } else {
            if (isOnGround) currentAnim = "idle";
        }

        if (Greenfoot.isKeyDown("up") && isOnGround) {
            vy = jumpStrength;
            isJumping = true;
            isOnGround = false;
            currentAnim = "jump";
        }
    }

    private void moveHorizontally(int dx) {
        World w = getWorld();
        if (!(w instanceof ScrollableWorld)) return;
        ScrollableWorld world = (ScrollableWorld) w;
    
        int screenCenter = w.getWidth() / 2;
        int scrollX = world.getScrollX();
        int maxScroll = world.getVirtualWidth() - w.getWidth();
        
        if (dx > 0) { 
            if (getX() < screenCenter && Math.abs(scrollX) < maxScroll) {
                world.scrollWorld(-dx);
            } else if (Math.abs(scrollX) >= maxScroll) {
                int rightEdge = w.getWidth() - getImage().getWidth()/2;
                if (getX() < rightEdge) setLocation(getX() + dx, getY());
            }
        } else { 
            if (getX() > getImage().getWidth()/2) {
                setLocation(getX() + dx, getY());
            } else if (scrollX < 0) {
                world.scrollWorld(-dx); 
            }
        }
        checkObstacleCollision();
    }
    
    private void moveToCenter() {
    int screenCenterX = getWorld().getWidth() / 2;
    if (getX() < screenCenterX - 3) {
        setLocation(getX() + 3, getY());
        currentAnim = "walk"; 
        facingLeft = false;
    } else {
        setLocation(screenCenterX, getY());
        autoMoveToCenter = false;
        playerControlEnabled = true; 
        currentAnim = "idle";
    }
    }

    private void applyGravity() {
        vy += gravity;
        setLocation(getX(), getY() + vy);

        if (getY() >= 350) {
            vy = 0;
            isJumping = false;
            isOnGround = true;
            setLocation(getX(), 350);
        }
    }

    private void checkObstacleCollision() {
        Actor obstacle = getOneIntersectingObject(Obstacle.class);
        if (obstacle == null) return;
    
        int jackHalfW = getImage().getWidth() / 2;
        int obsHalfW = obstacle.getImage().getWidth() / 2;
        int obsHalfH = obstacle.getImage().getHeight() / 2;
    
        int jackLeft = getX() - jackHalfW;
        int jackRight = getX() + jackHalfW;
        int jackBottom = getY() + getImage().getHeight() / 2;
    
        int obsLeft = obstacle.getX() - obsHalfW;
        int obsRight = obstacle.getX() + obsHalfW;
        int obsTop = obstacle.getY() - obsHalfH;
    
        if (jackBottom > obsTop && getY() < obstacle.getY()) {
            setLocation(getX(), obsTop - getImage().getHeight() / 2);
            vy = 0;
            isJumping = false;
            isOnGround = true;
        }
    
        if (jackRight > obsLeft && getX() < obstacle.getX()) {
            setLocation(obsLeft - jackHalfW, getY());
        }
    
        if (jackLeft < obsRight && getX() > obstacle.getX()) {
            setLocation(obsRight + jackHalfW, getY());
        }
    }
    

    private void checkCandy() {
        Candy candy = (Candy) getOneIntersectingObject(Candy.class);
        if (candy != null) {
            World w = getWorld();
            Greenfoot.playSound("candy.wav");
            if (w instanceof bg1) ((bg1) w).addScore(10);
            else if (w instanceof bg2) ((bg2) w).addScore(10);
            w.removeObject(candy);
        }
    }

    private void checkGhostCollision() {
        Ghost ghost = (Ghost) getOneIntersectingObject(Ghost.class);
        if (ghost != null && hitTimer == 0) {
            if (fill != null) fill.decrease(1);
            hitTimer = 60;
            isFlashing = true;
            Greenfoot.playSound("ghost.wav");
        }
    }

    private void checkFinish() {
        Actor finish = getOneIntersectingObject(Finish.class);
        if (finish != null && getWorld() instanceof ScrollableWorld) {
            ScrollableWorld w = (ScrollableWorld) getWorld();
            w.nextStage();
        }
    }

    private void checkHealth() {
        if (fill.getValue() <= 0) {
            GreenfootImage dead1 = new GreenfootImage("Dead (1).png");
            GreenfootImage dead4 = new GreenfootImage("Dead (4).png");
            GreenfootImage dead10 = new GreenfootImage("Dead (10).png");
        
            int w = getImage().getWidth();
            int h = getImage().getHeight();
        
            dead1.scale(w, h);
            dead4.scale(w, h);
            dead10.scale(w, h);
        
            setImage(dead1);
            Greenfoot.delay(5);
            setImage(dead4);
            Greenfoot.delay(5);
            setImage(dead10);
            
            Greenfoot.playSound("gameover.wav");
            getWorld().showText("GAME OVER", getWorld().getWidth() / 2, getWorld().getHeight() / 2);
            Greenfoot.stop();
            
        }
    }
    
    private void checkHeartPickup() {
        Heart heart = (Heart) getOneIntersectingObject(Heart.class);
        if (heart != null && fill != null) {
            fill.increase(20); 
            getWorld().removeObject(heart); 
        }
    }    
    
    public void increaseHealth(int amount) {
        if (health < maxHealth) {
            health += amount;
            if (health > maxHealth) {
                health = maxHealth; 
            }
    
            updateHealthBar();
        }
    }

    public void updateHealthBar() {
        if (fill != null) {
            int barWidth = 100; 
            int barHeight = 10;
            int filledWidth = (int) ((double) health / maxHealth * barWidth);
    
            GreenfootImage bar = new GreenfootImage(barWidth, barHeight);
            bar.setColor(Color.RED);
            bar.fillRect(0, 0, filledWidth, barHeight);
    
            fill.setImage(bar);
        }
    }

    public int getHealth() {
        return fill.getValue();
    }
}
