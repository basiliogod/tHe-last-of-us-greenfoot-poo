import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Pedra here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Pedra extends Actor
{
    public Pedra(){
        GreenfootImage image = new GreenfootImage("pedra.png");
        image.scale(40, 40);
        setImage(image);
    }

}
