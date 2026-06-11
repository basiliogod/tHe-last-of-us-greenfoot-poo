import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class MyWorld extends World {
    private int textX = 500;
    private int textY = 70;
    private MouseInfo mouse;
    private Color botaoPlay;
    private boolean somPlayed = false;
    private boolean player1Selected = false;
    private boolean player2Selected = false;
    private Ellie ellie;
    private Joel joel;

    public MyWorld() {    
        super(1000, 500, 1);
        setBackground("background1.png");

        ellie = new Ellie();
        joel = new Joel();

        addObject(ellie, 250, 300);
        addObject(joel, 750, 300);
        showSelection();
    }

    public void act() {
        checkPlay();
        checkPlayerSelection();
    }

    public void checkPlay() {
        mouse = Greenfoot.getMouseInfo();
        if (mouse != null && mouse.getX() >= textX - 50 && mouse.getX() <= textX + 50 && mouse.getY() >= textY - 20 && mouse.getY() <= textY + 20) {
            if (!somPlayed) {
                Greenfoot.playSound("playSelect.mp3");
                somPlayed = true;
            }
            getBackground().setFont(new Font("Arial", true, false, 36));
            botaoPlay = new Color(249, 216, 36);
            getBackground().setColor(botaoPlay);
            getBackground().drawString("PLAY", textX - 50, textY);
            if (Greenfoot.mouseClicked(null) && player1Selected && player2Selected) {
                String selectedEllieImage = ellie.imagensPersonagem[ellie.getIndiceImagemAtual()]; // Nome da imagem
                String selectedJoelImage = joel.imagensPersonagem[joel.getIndiceImagemAtual()]; // Nome da imagem
                Greenfoot.setWorld(new Level1(selectedEllieImage, selectedJoelImage));  // Passa o nome da imagem
            }
        } else {
            getBackground().setFont(new Font("Arial", true, false, 36));
            getBackground().setColor(Color.BLACK);
            getBackground().drawString("PLAY", textX - 50, textY);
            somPlayed = false;
        } 
    }

    public void checkPlayerSelection() {
        player1Selected = ellie.selectPersonagem("A", "D", "S", player1Selected, this, 180, 450);
        player2Selected = joel.selectPersonagem("LEFT", "RIGHT", "DOWN", player2Selected, this, 675, 450);
    }

    public void showSelection() {
        getBackground().setColor(Color.WHITE);
        getBackground().setFont(new Font("Arial", true, false, 12));
        getBackground().drawString("Pressione '←' ou '→' para alternar o personagem, '↓' para selecionar.", 550, 200);
        getBackground().drawString("Pressione 'A' ou 'D' para alternar o personagem, 'S' para selecionar.", 70, 200);
    }
}
