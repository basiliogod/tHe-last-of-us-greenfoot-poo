import greenfoot.*; 

/**
 * Level 1 of the game.
 */
public class Level1 extends World {
    private EllieGame ellie;
    private JoelGame joel;
    private Arma armaEllie;
    private Arma armaJoel;
    private Vida vidaEllie;
    private Vida vidaJoel;
    private int score;
    private int faseAtual;
    private String ellieImage;
    private String joelImage;
    private int zombieTimer;
    private int numZumbisGerados; 
    private int zombie2Timer;
    private int zombie3Timer;
    private int numZumbisGerados2; 
    private int numZumbisFase;
    private int numZumbisGerados3;
    private int totalZombiesFase3;
    private int totalPedrasFase3;
    private boolean somGameOverTocado = false;
    private boolean somWinTocado = false;
    public Level1(String ellieImage, String joelImage) {    
        super(1000, 500, 1);  

        this.ellieImage = ellieImage;
        this.joelImage = joelImage; 
        faseAtual=1;   
        vidaEllie = new Vida();
        vidaJoel = new Vida();
        ellie = new EllieGame(ellieImage);
        joel = new JoelGame(joelImage);
        ellie.setVida(vidaEllie);
        joel.setVida(vidaJoel);
        addObject(vidaEllie, getWidth() - 50, 30);
        addObject(vidaJoel, getWidth() - 50, 50);
        configurarFase(faseAtual);
        score = 0;
        zombieTimer = 0;
        numZumbisGerados = 0;
        Greenfoot.playSound("start.mp3");
    }
    private void configurarFase(int fase) {
        if (fase == 1) {
            setBackground("background.png");
            numZumbisFase = Greenfoot.getRandomNumber(6) + 5;
        } else if (fase == 2) {
            setBackground("background2.png");
            numZumbisFase = Greenfoot.getRandomNumber(5) + 3;
        } else if (fase == 3) {
            setBackground("background3.png");
            totalZombiesFase3 = 7;
            totalPedrasFase3 = 3;
        }

        criaGround();
        if(ellie!=null){
        if (!getObjects(EllieGame.class).contains(ellie)) {
            addObject(ellie, 50, ellie.groundY); 
        }
        }
        if(joel!=null){
        if (!getObjects(JoelGame.class).contains(joel)) {
            addObject(joel, 50, joel.groundY);
        }
        }
        if (armaEllie == null) {
            armaEllie = new Arma();
            addObject(armaEllie, ellie.getX() + 35, ellie.getY() + 5);
            ellie.setArma(armaEllie);
        }

        if (armaJoel == null) {
            armaJoel = new Arma();
            addObject(armaJoel, joel.getX() + 35, joel.getY() + 5);
            joel.setArma(armaJoel);
        }
        adicionarNomes();
        addElementos(fase); 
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
        verificarProximaFase();
        verificarVidas();
        if (faseAtual == 1 && numZumbisGerados < numZumbisFase) {
            zombieTimer++;
            if (zombieTimer >= 90) {
                addZombie();
                zombieTimer = 0;
                numZumbisGerados++;
            }
        }else if (faseAtual == 2 && numZumbisGerados2 < numZumbisFase) {
            zombie2Timer++;
            if (zombie2Timer >= 180) { 
                addZombie2(); 
                zombie2Timer = 0;
                numZumbisGerados2++;
            }
        }else if (faseAtual==3 && numZumbisGerados3 < totalZombiesFase3){
            zombie3Timer++;
            if (zombie3Timer >= 120) {
                addZombieAleatorio();
                zombie3Timer = 0;
                numZumbisGerados3++;
            }
        }
    }
    
    private void verificarProximaFase() {
        
        if (ellie != null && ellie.getX() >= getWidth() - 10 || joel !=null && joel.getX() >= getWidth() - 10) {
            faseAtual++;
            if (faseAtual > 3) {
                removeObjects(getObjects(Pedra.class));
                removeObjects(getObjects(Obstaculo.class));
                removeObjects(getObjects(Zombie.class));
            
                removeObjects(getObjects(Vida.class));
                if (!somWinTocado) {
                Greenfoot.playSound("win.mp3");
                somWinTocado = true;
            }
            mostrarLevelCompleted();
            } else {    
                resetarFase();
                Greenfoot.playSound("nextFase.mp3");
            }
        }
    }
    private void resetarFase() {
        if(ellie!=null){
    ellie.setLocation(50, ellie.groundY);
    armaEllie.setLocation(ellie.getX() + 35, ellie.getY() + 5);
    }
    if(joel!=null){
    joel.setLocation(50, joel.groundY);
    armaJoel.setLocation(joel.getX() + 35, joel.getY() + 5);
    }
     removeObjects(getObjects(Pedra.class));
     removeObjects(getObjects(Obstaculo.class));
     configurarFase(faseAtual);
    }

    public void updateScore() {
        getBackground().setColor(Color.BLACK);
        getBackground().fillRect(20, 10, 100, 30);
        GreenfootImage scoreImage = new GreenfootImage("Score: " + score, 24, Color.ORANGE, new Color(0, 0, 0, 0));
        getBackground().drawImage(scoreImage, 20, 10);
    }

    public void addScore(int points) {
        score =score + points;
    }
    /**
     * Cria o chão no mundo.
     */
    private void criaGround() {
        GreenfootImage bloco = new GreenfootImage("bloco.png");
        bloco.scale(50, 50);
        GreenfootImage ground = new GreenfootImage(1000, 50);
        for (int x = 0; x < 1000; x += bloco.getWidth()) {
            ground.drawImage(bloco, x, 0);
        }
        getBackground().drawImage(ground, 0, 450);
    }
    
private void addElementos(int fase) {
    if (fase == 1) {
        Pedra pedra1 = new Pedra();
        int x1 = 300 + Greenfoot.getRandomNumber(501);
        int y1 = 430; 
        addObject(pedra1, x1, y1);

        Pedra pedra2 = new Pedra();
        int x2;
    do {
            x2 = 300 + Greenfoot.getRandomNumber(501);
        } while (Math.abs(x2 - x1) < 100);

        int y2 = 430; 
        addObject(pedra2, x2, y2);
    }else if (fase == 2) {
        Obstaculo obstaculo = new Obstaculo();
        addObject(obstaculo, 200, 370);
        Zombie3 morcego = new Zombie3();
        addObject(morcego, 1000, 300);
    }else if (fase == 3) {
        int[] posicoesPedras = new int[totalPedrasFase3];
        for (int i = 0; i < totalPedrasFase3; i++) {
            Pedra pedra = new Pedra();
            int x;
            boolean posicaoValida;
            do {
                posicaoValida = true;
                x = 300 + Greenfoot.getRandomNumber(501);

                for (int j = 0; j < i; j++) {
                    if (Math.abs(x - posicoesPedras[j]) < 100) {
                        posicaoValida = false;
                        break;
                    }
                }
            } while (!posicaoValida);

            posicoesPedras[i] = x;
            int y = 430;
            addObject(pedra, x, y);
        }
    }
}
    
    private void adicionarNomes() {
        GreenfootImage nomeEllie = new GreenfootImage("ELLIE", 20, Color.WHITE, new Color(0, 0, 0, 0));
        getBackground().drawImage(nomeEllie, getWidth() - 130, 12); 
        GreenfootImage nomeJoel = new GreenfootImage("JOEL", 20, Color.WHITE, new Color(0, 0, 0, 0));
        getBackground().drawImage(nomeJoel, getWidth() - 130, 25); 
    }
    public void addZombie() {
        Zombie1 zombie = new Zombie1();
        int x = 800 + Greenfoot.getRandomNumber(201);
        int y = 400;
        
        addObject(zombie, x, y);
    }
    
    public void addZombie2() {
        Zombie2 zombie = new Zombie2();
        int x = 800 + Greenfoot.getRandomNumber(201);
        int y = 420;
        addObject(zombie, x, y);
    }
     public void addZombieAleatorio() {
        if (Greenfoot.getRandomNumber(2) == 0) {
            Zombie1 zombie = new Zombie1();
            int x = 800 + Greenfoot.getRandomNumber(201);
            int y = 400;
            addObject(zombie, x, y);
        } else {
            Zombie2 zombie = new Zombie2();
            int x = 800 + Greenfoot.getRandomNumber(201);
            int y = 420;
            addObject(zombie, x, y);
        }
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
                Greenfoot.setWorld(new Level1(ellieImage, joelImage));
                somGameOverTocado = false;
            }
        }
    }
}

private void mostrarLevelCompleted() {
    GreenfootImage background = new GreenfootImage(getWidth(), getHeight());
    background.setColor(Color.BLACK);
    background.fill();

    GreenfootImage levelCompletedImage = new GreenfootImage("Level 1 Completed", 48, Color.WHITE, new Color(0, 0, 0, 0));
    background.drawImage(levelCompletedImage, (getWidth() - levelCompletedImage.getWidth()) / 2, (getHeight() - levelCompletedImage.getHeight()) / 2 - 50);

    GreenfootImage nextLevelImage = new GreenfootImage("Next Level", 36, Color.WHITE, new Color(0, 0, 0, 0));
    int nextLevelX = (getWidth() - nextLevelImage.getWidth()) / 2;
    int nextLevelY = (getHeight() - nextLevelImage.getHeight()) / 2 + 50;
    background.drawImage(nextLevelImage, nextLevelX, nextLevelY);
    
    setBackground(background);

    if (Greenfoot.mouseClicked(null)) { 
        MouseInfo mouse = Greenfoot.getMouseInfo();
        if (mouse != null) {
            int mouseX = mouse.getX();
            int mouseY = mouse.getY();

            if (mouseX >= nextLevelX && mouseX <= nextLevelX + nextLevelImage.getWidth() &&
                mouseY >= nextLevelY && mouseY <= nextLevelY + nextLevelImage.getHeight()) {

                Greenfoot.setWorld(new Level2(ellieImage, joelImage));
            }
        }
    }
}

}