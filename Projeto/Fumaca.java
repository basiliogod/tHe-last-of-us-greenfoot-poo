import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Fumaca here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Fumaca extends Actor
{
    private int timer = 5;
    public Fumaca() {
        GreenfootImage image = new GreenfootImage("fumaca.png");
        image.scale(50, 50);
        setImage(image);
    }
    public void act() {
        timer--;
        if (timer <= 0) {
            getWorld().removeObject(this);
        }
    }
}
