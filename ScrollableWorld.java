import greenfoot.*;

public interface ScrollableWorld {
    void scrollWorld(int dx);
    int getScrollX();
    int getScore();
    void setScore(int score);
    void addScore(int points);
    void nextStage();
    int getVirtualWidth();
    int getWidth();
}