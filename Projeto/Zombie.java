import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Zombie here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Zombie extends Actor
{
    public int hp;
    public int speed;
    public boolean movingRight = false;
    public Zombie(){
        hp=2;
        speed=3;
    }
    
    public void act(){
        moveZombie();
        verificarColisaoComObstaculo();
        verificarColisaoComJogador();
    }
    private void moveZombie() {
        move(movingRight ? speed : -speed);
    }
    public void verificarColisaoComJogador() {
        if (isTouching(EllieGame.class)) {
            EllieGame ellie = (EllieGame) getOneIntersectingObject(EllieGame.class);
            if (ellie != null) {
            ellie.perderVida();
             if (!(this instanceof Zombie4)) {
            getWorld().removeObject(this);
        }
            Greenfoot.playSound("dano_ellie.mp3");
        }
        } else if (isTouching(JoelGame.class)) {
            JoelGame joel = (JoelGame) getOneIntersectingObject(JoelGame.class);
            if (joel != null) {
            joel.perderVida();
                         if (!(this instanceof Zombie4)) {
            getWorld().removeObject(this);
        }
            Greenfoot.playSound("dano.mp3");
            }
        }
    }
    public void verificarColisaoComObstaculo() {
        for (Obstaculo obstaculo : getWorld().getObjects(Obstaculo.class)) {
            if (estaTocandoObstaculo(obstaculo)) {
                movingRight = !movingRight;
                setLocation(getX() + (movingRight ? 10 : -10), getY());
                break;
            }
        }
    }
    public boolean estaTocandoObstaculo(Obstaculo obstaculo) {
        int zumbiX = getX();
        int zumbiY = getY();
        int obstaculoX = obstaculo.getX();
        int obstaculoY = obstaculo.getY();
        double distancia = Math.hypot(zumbiX - obstaculoX, zumbiY - obstaculoY);
        return distancia <= 80;
    }
    public void hit() {
    hp--;
    if (hp <= 0) {
        World world = getWorld();
        
        if (world instanceof Level1) {
            Level1 level1 = (Level1) world;
            level1.addScore(1);
            level1.updateScore();
            Greenfoot.playSound("kill.mp3");
        } else if (world instanceof Level2) {
            Level2 level2 = (Level2) world;
            Greenfoot.playSound("kill.mp3");
        }

        world.removeObject(this);
    }
}

}
