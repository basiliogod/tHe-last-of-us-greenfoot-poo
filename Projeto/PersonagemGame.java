import greenfoot.*; 

/**
 * Classe base para personagens do jogo.
 */
public class PersonagemGame extends Actor {
    private int speedY = 0;
    private int speedX = 0;
    private int speedArX = 0;
    private final int GRAVIDADE = 1;
    private final int FORCA_PULO = -20;
    private final int DISTANCIA_PULO_HORIZONTAL = 5;
    public final int groundY = 390;
    public String baseImageNome;
    private int imagemAnimacao = 0;
    private int frameContador = 0;
    private Arma arma;
    private boolean podePular = true;
    private long lastShot = 0;
    private final long SHOOTCOOLDOWN = 1000;
    private Vida vida;
    
    public PersonagemGame(String baseImageNome) {
        this.baseImageNome = baseImageNome;
        setImage(new GreenfootImage(baseImageNome));
    }

    /**
     * Verifica se o personagem está no chão.
     */
    public boolean isOnGround() {
        if (getWorld() == null) {
        return false;
        }
        if (this != null) {
        return getY() >= groundY || estaSobreObstaculo();
        }
        return false;
    }

    /**
     * Lida com o movimento vertical do personagem, aplicando gravidade e pulo.
     */
    public void movimentoVertical() {
        speedY += GRAVIDADE;
        setLocation(getX(), getY() + speedY);

        if (isOnGround()) {
            speedY = 0;
            if (getY() > groundY) {
                setLocation(getX(), groundY);
            }
            podePular = true;
        }
    }

    public void move(String esquerda, String direita, String pula) {
        boolean isMoving = false;
        if (Greenfoot.isKeyDown(esquerda)) {
            if (!estaTocandoLateralObstaculo(-1)) {
            speedX = -1;
            speedArX = -4;
        }else{
            speedX=0;
            speedArX=0;
        }
            isMoving = true;
        } else if (Greenfoot.isKeyDown(direita)) {
            if (!estaTocandoLateralObstaculo(1)) {
            speedX = 1;
            speedArX = 4;
        }else{
            speedX=0;
            speedArX=0;
        }
            isMoving = true;
        } else {
            speedX = 0;
            speedArX=0;
        }
        if (Greenfoot.isKeyDown(pula) && isOnGround()) {
            speedY = FORCA_PULO;
            if (Greenfoot.isKeyDown(direita)) {
                setLocation(getX() + DISTANCIA_PULO_HORIZONTAL, getY());
            } else if (Greenfoot.isKeyDown(esquerda)) {
                setLocation(getX() - DISTANCIA_PULO_HORIZONTAL, getY());
            }
            podePular = false;
        }

        if (!isOnGround()) {
            setLocation(getX() + speedArX, getY());
        }else {
            setLocation(getX() + speedX, getY());
        }
        
        movimentoVertical();
        if (isMoving) {
            atualizaAnimacao();
        }
    }

    private void atualizaAnimacao() {
        frameContador++;
        if (frameContador % 10 == 0) {
            imagemAnimacao = (imagemAnimacao + 1) % 3;
            updateImage(imagemAnimacao);
        }
    }

    private void updateImage(int imagemAnimacao) {
        String imageName;
        switch (imagemAnimacao) {
            case 1:
                imageName = "mov1_" + baseImageNome;
                break;
            case 2:
                imageName = "mov2_" + baseImageNome;
                break;
            default:
                imageName = baseImageNome;
                break;
        }

        GreenfootImage image = new GreenfootImage(imageName);
        image.scale(150, 150);
        setImage(image);
    }
    
    public void shoot(String key) {
        long currentTime = System.currentTimeMillis();
        if (Greenfoot.isKeyDown(key) && (currentTime - lastShot >= SHOOTCOOLDOWN)) {
            Fumaca fumaca = new Fumaca();
            getWorld().addObject(fumaca, arma.getX() + 30, arma.getY());
            Bala bala = new Bala();
            getWorld().addObject(bala, arma.getX() + 30, arma.getY());
            Greenfoot.playSound("shoot.mp3");
            lastShot = currentTime;
        }
    }
    public void setArma(Arma arma){
        this.arma=arma;
    }
    public void setVida(Vida vida) {
        this.vida = vida;
    }

    public void perderVida() {
        if (vida != null) {
            vida.perderVida();
        }
    }
    public boolean estaTocandoPedra(Pedra pedra) {
        int ellieX = getX();
        int ellieY = getY();
        int pedraX = pedra.getX();
        int pedraY = pedra.getY();
 
        double distancia = Math.hypot(ellieX - pedraX, ellieY - pedraY);
        return distancia <= 50; 
    }
    public boolean estaSobreObstaculo() {
        for (Obstaculo obstaculo : getWorld().getObjects(Obstaculo.class)) {
            int personagemX = getX();
            int personagemY = getY();
            int obstaculoX = obstaculo.getX();
            int obstaculoY = obstaculo.getY();

            double distanciaHorizontal = Math.abs(personagemX - obstaculoX);
            double distanciaVertical = Math.abs(personagemY - obstaculoY);

            if (distanciaHorizontal <= 50 && distanciaVertical <= 65 && getY() < obstaculoY) {
                setLocation(getX(), obstaculoY - 65);
                return true;
            }
        }
        return false;
    }
        public boolean estaTocandoLateralObstaculo(int direcao) {
        if (getWorld() == null) {
        return false;
        }
         for (Obstaculo obstaculo : getWorld().getObjects(Obstaculo.class)) {
            int personagemX = getX();
            int personagemY = getY();
            int obstaculoX = obstaculo.getX();
            int obstaculoY = obstaculo.getY();
            
            double distanciaHorizontal = Math.abs(personagemX - obstaculoX);
            double distanciaVertical = Math.abs(personagemY - obstaculoY);
            if (distanciaHorizontal <= 50 && distanciaVertical <= 50) {
                if (direcao == -1 && personagemX > obstaculoX) {
                    return true;
                } else if (direcao == 1 && personagemX < obstaculoX) {
                    return true;
                }
            }
        }
        return false;
    }

}
