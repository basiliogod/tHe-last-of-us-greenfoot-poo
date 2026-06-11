import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Zombie4 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Zombie4 extends Zombie
{
    private int timer = 0;
    public Zombie4(){
        GreenfootImage image=new GreenfootImage("boss.png");
        image.scale(200,200);
        setImage(image);
        hp=25;
    }
    
    @Override
    public void act() {
        verificarColisaoComJogador();
        timer++;
        if (timer >= 120) {
            soltarGosma();
            timer = 0;
        }
    }
         private void soltarGosma() {
        Gosma gosma = new Gosma();
        getWorld().addObject(gosma, getX(), getY());

        double angulo = Greenfoot.getRandomNumber(51) + 30;
        double radianos = Math.toRadians(angulo);
        double velocidade = 5;

        double dirX = -velocidade * Math.cos(radianos);
        double dirY = velocidade * Math.sin(radianos);

        gosma.setDirection(dirX, dirY);
    }
    @Override
    public void hit() {
        hp--;
        if (hp <= 0) {
            Level2 world = (Level2) getWorld();
            if (world != null) {
                world.mostrarLevelCompleted();
            }
            Greenfoot.playSound("kill.mp3");
            getWorld().removeObject(this);
        }
    }
}
