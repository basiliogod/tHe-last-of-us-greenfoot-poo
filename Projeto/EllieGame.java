import greenfoot.*; 

/**
 * Classe para o personagem Ellie.
 */
public class EllieGame extends PersonagemGame {
    public EllieGame(String baseImage) {
        super(baseImage);
    }
    
    public void act() {
        move("a", "d", "w");
        shoot("s");
        Pedra pedra = (Pedra) getOneIntersectingObject(Pedra.class);
        if (pedra != null && estaTocandoPedra(pedra)) {
            perderVida();
            getWorld().removeObject(pedra);
            Greenfoot.playSound("dano_ellie.mp3");
        }
    }
}
