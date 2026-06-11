import greenfoot.*; 

/**
 * Classe que gerencia as vidas dos personagens.
 */
public class Vida extends Actor {
    private int vidas;
    private GreenfootImage[] vidaImages;

    public Vida() {
        this.vidas = 3;
        vidaImages = new GreenfootImage[3];
        for (int i = 0; i < vidaImages.length; i++) {
            vidaImages[i] = new GreenfootImage("vida.png");
            vidaImages[i].scale(25, 25);
        }
        atualizarImagem();
    }

    public void perderVida() {
        if (vidas > 0) {
            vidas--;
            atualizarImagem();
        }
    }

    private void atualizarImagem() {
        GreenfootImage image = new GreenfootImage(100, 50);
        for (int i = 0; i < vidas; i++) {
            image.drawImage(vidaImages[i], 100 - (i + 1) * 30, 0);
        }
        setImage(image);
    }
    
    public int getVidas() {
        return vidas;
    }
}
