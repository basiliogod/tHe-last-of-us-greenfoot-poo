import greenfoot.*; 

/**
 * Classe para o personagem Joel.
 */
public class JoelGame extends PersonagemGame {
    public JoelGame(String baseImage) {
        super(baseImage);
    }

    public void act() {
        move("left", "right", "up");
        shoot("down");

        Pedra pedra = (Pedra) getOneIntersectingObject(Pedra.class);
        if (pedra != null && estaTocandoPedra(pedra)) {
        perderVida();
        getWorld().removeObject(pedra); 
        Greenfoot.playSound("dano.mp3");
        }
    }
}
