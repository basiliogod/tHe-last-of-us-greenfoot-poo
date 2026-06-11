import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Zombie2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Zombie2 extends Zombie
{
    public Zombie2(){
        GreenfootImage image=new GreenfootImage("zombie_gosma.png");
        image.scale(130,140);
        setImage(image);
        hp=5;
        speed=1;
    }
    
    @Override
    public void act(){
        if (getX() <= 0 || getX() >= getWorld().getWidth() - 1) {
        GreenfootImage image=new GreenfootImage("zombie_gosma.png");
        image.scale(130,140);
        mudarDirecaoEImagem(image);
        }
        super.act();
    }
    
    @Override
    public void verificarColisaoComObstaculo() {
        for (Obstaculo obstaculo : getWorld().getObjects(Obstaculo.class)) {
            if (estaTocandoObstaculo(obstaculo)) {
                GreenfootImage image1 = new GreenfootImage("zombie_gosma2.png");
                image1.scale(130, 150);
                setImage(image1);
                movingRight = !movingRight;
                setLocation(getX() + (movingRight ? 10 : -10), getY());
                break;
            }
        }
        super.verificarColisaoComObstaculo();
    }
    private void mudarDirecaoEImagem(GreenfootImage image) {
        setImage(image);
        movingRight = !movingRight;
        setLocation(getX() + (movingRight ? 10 : -10), getY());
    }
}
