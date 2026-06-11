import greenfoot.*;

public class Gosma extends Actor {
    private double dirX;
    private double dirY;
    public Gosma() {
        setImage("gosma.png");
    }

    public void setDirection(double dirX, double dirY) {
        this.dirX = dirX;
        this.dirY = dirY;
    }
    public void act() {
        moveGosma();
        verificarLimite();
        verificarColisaoComJogador();
    }
    private void moveGosma() {
        setLocation(getX() + (int) dirX, getY() - (int) dirY);
    }

    private void verificarLimite() {
        if (getX() <= 0 || getX() >= getWorld().getWidth()) {
            dirX = -dirX;
        }
        if (getY() <= 0) {
            dirY = -dirY;
            setLocation(getX(), 1);
        }
        if (getY() >= 450) {
            getWorld().removeObject(this);
        }
    }
    
    private void verificarColisaoComJogador() {
        if (isTouching(EllieGame.class)) {
            EllieGame ellie = (EllieGame) getOneIntersectingObject(EllieGame.class);
            if (ellie != null) {
                ellie.perderVida();
                Greenfoot.playSound("dano_ellie.mp3");
                getWorld().removeObject(this); 
            }
        } else if (isTouching(JoelGame.class)) {
            JoelGame joel = (JoelGame) getOneIntersectingObject(JoelGame.class);
            if (joel != null) {
                joel.perderVida();
                Greenfoot.playSound("dano.mp3");
                getWorld().removeObject(this);
            }
        }
    }
}
