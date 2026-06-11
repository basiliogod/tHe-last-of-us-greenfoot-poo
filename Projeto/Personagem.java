import greenfoot.*;

public class Personagem extends Actor {
    public String[] imagensPersonagem;
    public int indiceImagemAtual = 0;
    private boolean teclaPressionado = false;
    public Personagem(String[] images) {
        this.imagensPersonagem = images;
        updateImage();
    }

    public void updateImage() {
        GreenfootImage image = new GreenfootImage(imagensPersonagem[indiceImagemAtual]);
        image.scale(200, 200);
        setImage(image);
        Greenfoot.playSound("select.mp3");
    }

    public void nextImage() {
        indiceImagemAtual = (indiceImagemAtual + 1) % imagensPersonagem.length;
        updateImage();
    }

    public void previousImage() {
        indiceImagemAtual = (indiceImagemAtual - 1 + imagensPersonagem.length) % imagensPersonagem.length;
        updateImage();
    }
    
    public int getIndiceImagemAtual() {
        return indiceImagemAtual;
    }
    
    public boolean selectPersonagem(String leftKey, String rightKey, String selectKey, boolean playerSelected, World world, int readyX, int readyY) {
        if (!playerSelected) {
            if (Greenfoot.isKeyDown(leftKey)) {
                if (!teclaPressionado) {
                    previousImage();
                    teclaPressionado = true;
                }
            }
            else if (Greenfoot.isKeyDown(rightKey)) {
                if (!teclaPressionado) {
                    nextImage();
                    teclaPressionado = true;
                }
            }
            else {
                teclaPressionado = false;
            }
            if (Greenfoot.isKeyDown(selectKey)) {
                playerSelected = true;
                Greenfoot.playSound("ready.mp3");
                world.getBackground().setFont(new Font("Arial", true, true, 40));
                world.getBackground().setColor(Color.ORANGE);
                world.getBackground().drawString("READY", readyX, readyY);
            }
        }
        return playerSelected;
    }
}
