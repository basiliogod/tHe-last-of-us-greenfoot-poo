import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Bala here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Bala extends Actor
{
    public Bala() {
        GreenfootImage image = new GreenfootImage("bala.png");
        image.scale(60, 50);
        setImage(image);
    }
    public void act() {
        move(10);
        if (isAtEdge()) {
            getWorld().removeObject(this);
            return;
        }
        if (isTouching(Zombie.class)) {
            Zombie zombie = (Zombie) getOneIntersectingObject(Zombie.class);
        if(zombie!=null){
            zombie.hit();
        }
            getWorld().removeObject(this);
            return;
        }
        if (isTouching(Obstaculo.class)) {
            getWorld().removeObject(this);
        }
    }
}
