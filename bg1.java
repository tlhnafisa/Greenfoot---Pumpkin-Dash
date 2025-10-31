import greenfoot.*;

public class bg1 extends World implements ScrollableWorld {
    public int scrollX = 0;
    public Jack jack;
    public int score;
    private Label scoreLabel;
    public int worldWidth = 5000;
    private GreenfootSound bgMusic1 = new GreenfootSound("bg1.wav");
    
    public bg1() {
        super(600, 400, 1, false);
        setBackground("2.png");
        bgMusic1.playLoop();
        GreenfootImage stageImage = new GreenfootImage("Stage 1.png");
        StageScreen1 stage = new StageScreen1(stageImage);
        addObject(stage, getWidth()/2, getHeight()/2);
        setupStage();
    }
    
    public void setupStage() {
        jack = new Jack();
        addObject(jack, 150, 350);
        
        addObject(new Ghost(), 900, 360);
        addObject(new Ghost(), 1600, 360);
        addObject(new Ghost(), 3000, 360);
        addObject(new Ghost(), 4200, 360);
        addObject(new Ghost(), 5000, 360);

        addObstacleAt(700);
        addObstacleAt(900);
        addObstacleAt(1200);
        addObstacleAt(2200);
        addObstacleAt(3400);
        addObstacleAt(4100);

        // Tambahkan Candy
        for (int i = 0; i < 10; i++) {
            int x = Greenfoot.getRandomNumber(4500) + 300; 
            int y = Greenfoot.getRandomNumber(110) + 240; 
            addObject(new Candy(), x, y);
        }
        // Heart
        for (int i = 0; i < 2; i++) {
            int x = Greenfoot.getRandomNumber(4300) + 500;
            int y = Greenfoot.getRandomNumber(110) + 210;
            addObject(new Heart(), x, y);
        }
        // Label skor di kanan atas
        score = 0;
        scoreLabel = new Label("Poin: 0", 30);
        addObject(scoreLabel, getWidth() - 80, 30);
        
        Finish finish = new Finish();
        addObject(finish, 4950, 350);

    }

    public void act() {
        if(scoreLabel != null) {
            scoreLabel.setLocation(getWidth() - 80, 30);
        }
    }

    public void scrollWorld(int dx) {
        for (Object obj : getObjects(null)) {
            Actor a = (Actor) obj;
            if (!(a instanceof Jack)) {
                a.setLocation(a.getX() + dx, a.getY());
            }
        }
    }

    public int getScrollX() {
        return scrollX;
    }
    
    public int getWorldWidth() {
        return worldWidth;
    }

    public void addScore(int points) {
        score += points;
        scoreLabel.setText("Poin: " + score);
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
        scoreLabel.setText("Poin: " + score);
    }
    
    public int getVirtualWidth() {
        return 5000; 
    }
   
    public void nextStage() {
        Greenfoot.playSound("stage.wav");
        StageScreen2 stage = new StageScreen2(new GreenfootImage("Stage 2.png"));
        addObject(stage, getWidth() / 2, getHeight() / 2);
    
        Greenfoot.delay(80);
    
        bgMusic1.stop();
        bg2 next = new bg2(this.score);
        Greenfoot.setWorld(next);
    
        next.addExistingJack(this.jack);
    }

    private void addObstacleAt(int x) {
        addObject(new Obstacle(), x, 350);
    }
}
