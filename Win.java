import greenfoot.*;  

public class Win extends World {
    GreenfootSound winSound = new GreenfootSound("win.wav");   
    public Win(int finalScore) {
        super(600, 400, 1);
        setBackground("10.png"); 
        showText("Total Skor: " + finalScore, getWidth()/2, 320);
        showText("Tekan ENTER untuk bermain lagi", getWidth()/2, 350);
    }

    public void act() {
        winSound.play();
        if (Greenfoot.isKeyDown("enter")) {
            Greenfoot.setWorld(new bg1()); // mulai ulang game dari stage 1
        }
    }

}
