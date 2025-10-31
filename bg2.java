import greenfoot.*;

public class bg2 extends World implements ScrollableWorld {
    public int scrollX = 0;
    public Jack jack;
    public int score;
    private Label scoreLabel;
    private GreenfootSound bgMusic2 = new GreenfootSound("bg2.wav");
        
    public bg2(int prevScore) {
        super(600, 400, 1, false);
        this.score = prevScore;
        setBackground("6.png");
        setupStage(); 
    }

    public void setupStage() {
    
        // Obstacle khusus bg2
        addObstacleAt(600);
        addObstacleAt(1500);
        addObstacleAt(1802);
        addObstacleAt(2000);
        addObstacleAt(2600);
        addObstacleAt(3200);
        addObstacleAt(4100);
        addObstacleAt(4700);
        addObstacleAt(5000);
        addObstacleAt(6200);
        addObstacleAt(7000);
    
        // Musuh di bg2
        addObject(new Ghost(), 1000, 360);
        addObject(new Ghost(), 1400, 360);
        addObject(new Ghost(), 2000, 360);
        addObject(new Ghost(), 2500, 360);
        addObject(new Ghost(), 3500, 360);
        addObject(new Ghost(), 3600, 360);
        addObject(new Ghost(), 4500, 360);
        addObject(new Ghost(), 5000, 360);
        addObject(new Ghost(), 6100, 360);
        addObject(new Ghost(), 6800, 360);
        addObject(new Ghost(), 8000, 360);
        addObject(new Ghost(), 8500, 360);
        addObject(new Ghost(), 9000, 360);
    
        // Candy
            for (int i = 0; i < 10; i++) {
                int x = Greenfoot.getRandomNumber(7500) + 400;
                int y = Greenfoot.getRandomNumber(110) + 240;
                addObject(new Candy(), x, y);
            }
        // Heart
            for (int i = 0; i <3; i++) {
                int x = Greenfoot.getRandomNumber(7300) + 500;
                int y = Greenfoot.getRandomNumber(110) + 210;
                addObject(new Heart(), x, y);
            }
            
        scoreLabel = new Label("Poin: " + score, 30);
        addObject(scoreLabel, getWidth() - 80, 30);
            
        Finish finish = new Finish();
        addObject(finish, 7900, 350);
        }
        
    @Override
    public void act() {
        bgMusic2.playLoop();
        if (scoreLabel != null) {
            scoreLabel.setLocation(getWidth() - 80, 30);
        }
    }
    
    @Override
    public void scrollWorld(int dx) {
    for (Actor a : getObjects(Actor.class)) {
        if (!(a instanceof Jack) && !(a instanceof Label)) {
            a.setLocation(a.getX() + dx, a.getY());
        }
    }
        scrollX -= dx;
    }
    
    @Override
    public void addScore(int points) {
        score += points;
        scoreLabel.setText("Poin: " + score);
    }
    
    @Override
    public int getScore() { return score; }
    
    @Override
    public void setScore(int score) {
        this.score = score;
        if(scoreLabel != null) scoreLabel.setText("Poin: " + score);
    }

    public int getScrollX() {
        return scrollX;
    }
 
    @Override
    public int getVirtualWidth() {
    return 8000; 
    }

    @Override
    public void nextStage() {
        GreenfootImage stageImage = new GreenfootImage("5.png");
        Greenfoot.playSound("stage.wav");
        StageScreen3 stage = new StageScreen3(stageImage);
        addObject(stage, getWidth()/2, getHeight()/2);
        
        Greenfoot.delay(80);
    
        bgMusic2.stop();
        bg3 next = new bg3(this.score);
        next.addExistingJack(this.jack);
        Greenfoot.setWorld(next);
    }

    private void addObstacleAt(int x) {
        addObject(new Obstacle(), x, 350);
    }
    
    public void addExistingJack(Jack existingJack) {
        this.jack = existingJack;
        addObject(jack, 150, 350);
    
        
        if (jack.fill != null && jack.backHeart != null) {
            addObject(jack.backHeart, jack.getX(), jack.getY() - 60);
            addObject(jack.fill, jack.getX(), jack.getY() - 60);
        }
    }
}
