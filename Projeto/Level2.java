import greenfoot.*;

public class Level2 extends World {
    private EllieGame ellie;
    private JoelGame joel;
    private Arma armaEllie;
    private Arma armaJoel;
    private Vida vidaEllie;
    private Vida vidaJoel;
    private String ellieImage;
    private String joelImage;
    private boolean somGameOverTocado = false;
    private boolean somWinTocado = false;
    public Level2(String ellieImage, String joelImage) {    
        super(1000, 500, 1);
        setBackground("background4.png");
        this.ellieImage = ellieImage;
        this.joelImage = joelImage; 

        vidaEllie = new Vida();
        vidaJoel = new Vida();
        ellie = new EllieGame(ellieImage);
        joel = new JoelGame(joelImage);
        ellie.setVida(vidaEllie);
        joel.setVida(vidaJoel);

        addObject(vidaEllie, getWidth() - 50, 30);
        addObject(vidaJoel, getWidth() - 50, 50);
        criaGround();

        addObject(ellie, 50, ellie.groundY);
        addObject(joel, 50, joel.groundY);

        armaEllie = new Arma();
        addObject(armaEllie, ellie.getX() + 35, ellie.getY() + 5);
        ellie.setArma(armaEllie);

        armaJoel = new Arma();
        addObject(armaJoel, joel.getX() + 35, joel.getY() + 5);
        joel.setArma(armaJoel); 
        
        adicionarNomes();
        Zombie4 zombie4 = new Zombie4();
        addObject(zombie4, 650, 350);
    }


    private void criaGround() {
        GreenfootImage bloco = new GreenfootImage("block1.png");
        bloco.scale(50, 50);

        GreenfootImage ground = new GreenfootImage(1000, 50); 
        for (int x = 0; x < 1000; x += bloco.getWidth()) {
            ground.drawImage(bloco, x, 0);
        }
        getBackground().drawImage(ground, 0, 450); 
    }

    public void act() {
        if(ellie!=null){
        ellie.act();
        armaEllie.setLocation(ellie.getX() + 35, ellie.getY() + 5);
        }
        if(joel!=null){
        joel.act();
        armaJoel.setLocation(joel.getX() + 35, joel.getY() + 5);
        }
        verificarVidas();
    }
    private void adicionarNomes() {
        GreenfootImage nomeEllie = new GreenfootImage("ELLIE", 20, Color.WHITE, new Color(0, 0, 0, 0));
        getBackground().drawImage(nomeEllie, getWidth() - 130, 12); 
        GreenfootImage nomeJoel = new GreenfootImage("JOEL", 20, Color.WHITE, new Color(0, 0, 0, 0));
        getBackground().drawImage(nomeJoel, getWidth() - 130, 25); 
    }
 
    private void verificarVidas() {
    if (vidaEllie.getVidas() <= 0) {
        this.removeObject(ellie);
        ellie = null;
        this.removeObject(armaEllie);
    }
    
    if (vidaJoel.getVidas() <= 0) {
        this.removeObject(joel);
        joel=null;
        this.removeObject(armaJoel);
    }
    if (ellie == null && joel == null) {
        removeObjects(getObjects(Pedra.class));
        removeObjects(getObjects(Obstaculo.class));
        removeObjects(getObjects(Zombie.class));
        mostrarGameOver();
        if (!somGameOverTocado) {
            Greenfoot.playSound("gameover.mp3");
            somGameOverTocado = true;
        }
    }
}
private void mostrarGameOver() {
     
    GreenfootImage background = new GreenfootImage(getWidth(), getHeight());
    background.setColor(Color.BLACK);
    background.fill();

    GreenfootImage gameOverImage = new GreenfootImage("Game Over", 48, Color.RED, new Color(0, 0, 0, 0));
    background.drawImage(gameOverImage, (getWidth() - gameOverImage.getWidth()) / 2, (getHeight() - gameOverImage.getHeight()) / 2);
    GreenfootImage tryAgainImage = new GreenfootImage("Try Again", 36, Color.WHITE, new Color(0, 0, 0, 0));
    int tryAgainX = (getWidth() - tryAgainImage.getWidth()) / 2;
    int tryAgainY = (getHeight() - tryAgainImage.getHeight()) / 2 + 50;
    background.drawImage(tryAgainImage, tryAgainX, tryAgainY);
    setBackground(background);

    if (Greenfoot.mouseClicked(null)) { 
        MouseInfo mouse = Greenfoot.getMouseInfo();
        if (mouse != null) {
            int mouseX = mouse.getX();
            int mouseY = mouse.getY();

            if (mouseX >= tryAgainX && mouseX <= tryAgainX + tryAgainImage.getWidth() &&
                mouseY >= tryAgainY && mouseY <= tryAgainY + tryAgainImage.getHeight()) {
                Greenfoot.setWorld(new Level2(ellieImage, joelImage));
                somGameOverTocado = false;
            }
        }
    }
}

public void mostrarLevelCompleted() {
        removeObjects(getObjects(Vida.class));
        removeObjects(getObjects(Gosma.class));
        if (!somWinTocado) {
            Greenfoot.playSound("win.mp3");
            somWinTocado = true;
        }
    
    GreenfootImage background = new GreenfootImage(getWidth(), getHeight());
    background.setColor(Color.BLACK);
    background.fill();

    GreenfootImage levelCompletedImage = new GreenfootImage("Level 2 Completed", 48, Color.WHITE, new Color(0, 0, 0, 0));
    background.drawImage(levelCompletedImage, (getWidth() - levelCompletedImage.getWidth()) / 2, (getHeight() - levelCompletedImage.getHeight()) / 2 - 50);

    setBackground(background);
}
}
