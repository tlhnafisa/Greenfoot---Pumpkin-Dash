import greenfoot.*;

/**
 * Label sederhana untuk menampilkan teks di layar.
 */
public class Label extends gameobject
{
    private String text;
    private int fontSize;
    
    public Label(String text, int fontSize)
    {
        this.text = text;
        this.fontSize = fontSize;
        updateImage();
    }

    public void setText(String newText)
    {
        this.text = newText;
        updateImage();
    }

    private void updateImage()
    {
        GreenfootImage img = new GreenfootImage(text, fontSize, Color.WHITE, new Color(0, 0, 0, 0));
        setImage(img);
    }
}
