import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Obstaculo here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Obstaculo extends Actor
{
    public Obstaculo(){
        GreenfootImage image = new GreenfootImage("obstaculo.png");
        image.scale(128,160);
        setImage(image);
    }
}
