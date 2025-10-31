import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class StageScreen2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class StageScreen3 extends Actor
{
        private GreenfootImage originalImage; // gambar asli
    private int alpha = 255;             // 255 = penuh, 0 = transparan

    public StageScreen3(GreenfootImage img) {
        originalImage = new GreenfootImage(img);
        setImage(new GreenfootImage(originalImage));
    }

    public void act() {
        fadeOut();
    }

    private void fadeOut() {
        if(alpha > 0) {
            alpha -= 4; // turunkan alpha tiap frame, ubah angkanya untuk cepat/lambat
            if(alpha < 0) alpha = 0;

            GreenfootImage img = new GreenfootImage(originalImage);
            img.setTransparency(alpha); // ubah transparansi
            setImage(img);
        } else {
            // setelah hilang, bisa hapus aktor
            getWorld().removeObject(this);
        }
    }

}
    
