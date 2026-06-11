import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Zombie3 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Zombie3 extends Zombie
{
    public Zombie3() {
        GreenfootImage image = new GreenfootImage("morcego.png");
        image.scale(90, 90);
        setImage(image);
        hp = 1;
        speed = 2;
    }
     @Override
    public void act() {
        moveZombie();
        verificarLimitesMovimento();
        verificarColisaoComJogador();
    }

    private void moveZombie() {
        move(movingRight ? speed : -speed);
    }

    private void verificarLimitesMovimento() {
        int x = getX();

        if (x <= 150) {
            movingRight = true;
        }

        if (x >= 1000) {
            movingRight = false;
        }
    }
}
