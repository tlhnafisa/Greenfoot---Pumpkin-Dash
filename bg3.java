import greenfoot.*;

public class bg3 extends World implements ScrollableWorld {
    public int scrollX = 0;
    public Jack jack;
    public int score;
    private Label scoreLabel;
    private GreenfootSound bgMusic3 = new GreenfootSound("bg3.wav");

    public bg3(int prevScore) {
        super(600, 400, 1, false);
        this.score = prevScore;
        setBackground("7.png");
        setupStage();
    }

    public void setupStage() {
        addObstacleAt(600);
        addObstacleAt(1550);
        addObstacleAt(2100);
        addObstacleAt(2700);
        addObstacleAt(3300);
        addObstacleAt(3802);
        addObstacleAt(4500);
        addObstacleAt(5900);
        addObstacleAt(6500);
        addObstacleAt(7300);
        addObstacleAt(7900);
        addObstacleAt(8800);
        addObstacleAt(9600);
        addObstacleAt(10500);
        addObstacleAt(11100);
        // Tambah musuh
        addObject(new Ghost(), 900, 360);
        addObject(new Ghost(), 1500, 360);
        addObject(new Ghost(), 1800, 360);
        addObject(new Ghost(), 2500, 360);
        addObject(new Ghost(), 3200, 360);
        addObject(new Ghost(), 3300, 360);
        addObject(new Ghost(), 4000, 360);
        addObject(new Ghost(), 4100, 360);
        addObject(new Ghost(), 4550, 360);
        addObject(new Ghost(), 5050, 360);
        addObject(new Ghost(), 5350, 360);
        addObject(new Ghost(), 6700, 360);
        addObject(new Ghost(), 7100, 360);
        addObject(new Ghost(), 7250, 360);
        addObject(new Ghost(), 8000, 360);
        addObject(new Ghost(), 8650, 360);
        addObject(new Ghost(), 9300, 360);
        addObject(new Ghost(), 9900, 360);
        addObject(new Ghost(), 10250, 360);
        addObject(new Ghost(), 10800, 360);
        addObject(new Ghost(), 11000, 360);
        addObject(new Ghost(), 11350, 360);
        addObject(new Ghost(), 11600, 360);
        addObject(new Ghost(), 12000, 360);
        addObject(new Ghost(), 13500, 360);
        addObject(new Ghost(), 14350, 360);
        addObject(new Ghost(), 15000, 360);

        // Tambah candy
        for (int i = 0; i < 10; i++) {
            int x = Greenfoot.getRandomNumber(11400) + 400;
            int y = Greenfoot.getRandomNumber(110) + 240;
            addObject(new Candy(), x, y);
        }
        // Heart
            for (int i = 0; i < 5; i++) {
                int x = Greenfoot.getRandomNumber(11100) + 500;
                int y = Greenfoot.getRandomNumber(110) + 210;
                addObject(new Heart(), x, y);
            }
        // Label skor
        scoreLabel = new Label("Poin: " + score, 30);
        addObject(scoreLabel, getWidth() - 80, 30);
        
        Finish finish = new Finish();
        addObject(finish, 11900, 350);
    }

    @Override
    public void act() {
        bgMusic3.playLoop();
        if (scoreLabel != null) {
                scoreLabel.setLocation(getWidth() - 80, 30);
        }
    }

    @Override
    public void scrollWorld(int dx) {
    for (Actor a : getObjects(Actor.class)) {   
        if (a instanceof Obstacle || a instanceof Candy || a instanceof Ghost || a instanceof Finish) {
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

    @Override
    public int getScrollX() { return scrollX; }

    @Override
    public int getVirtualWidth() { return 12000; }

    @Override
    public void nextStage() {
        bgMusic3.stop();
        Greenfoot.setWorld(new Win(score));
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
