import java.awt.*;
import java.awt.event.*;
import java.util.HashSet;
import java.util.Random;
import javax.swing.*;

public class PacMan extends JPanel implements ActionListener, KeyListener {

    private int rowCount = 21;
    private int columnCount = 19;
    private int tileSize = 32;
    private int boardWidth = columnCount * tileSize;
    private int boardHeight = rowCount * tileSize;

    private Image muralhaimagem;
    private Image muralha2imagem;
    private Image muralha3imagem;
    private Image mobAzul;
    private Image mobRoxo;
    private Image mobRobo;
    private Image mobVerde;
    private Image mobEspectro;
    private Image mobSentinela;
    private Image mobfuracao;
    private Image mobteleporte;

    private Image soldadoimagem;
    private Image soldadoBimagem;
    private Image soldadoCimagem;
    private Image soldadoDimagem;

    private Image guerreiroimagem;
    private Image guerreiroBimagem;
    private Image guerreiroCimagem;
    private Image guerreiroDimagem;

    private Image ninjaimagem;
    private Image ninjaBimagem;
    private Image ninjaCimagem;
    private Image ninjaDimagem;

    private Image elfaimagem;
    private Image elfaBimagem;
    private Image elfaCimagem;
    private Image elfaDimagem;

    // IMAGENS DOS TESOUROS
    private Image ouroImg;
    private Image diamanteImg;
    private Image dinheiroImg;
    private Image trofeuImg;
    private Image bauImg;
    private Image colarImg;

    // TESOUROS DA MASMORRA (FASE 2)
    private Image pocaoImg;
    private Image pergaminhoImg;
    private Image cristalImg;
    private Image chaveImg;
    private Image grimorioImg;
    private Image espadaImg;

    // FASE 1 - MAPA ORIGINAL
    private String[] fase1Map = {
            "XXXXXXXXXXXXXXXXXXX",
            "X                 X",
            "X XXXXXX   XXXXXX X",
            "X  X           X  X",
            "X XXX  XXXXX  XXX X",
            "X                 X",
            "X XX XXXX XXXX XX X",
            "X  X X   r     X  X",
            "X XX X XX XX X XX X",
            "X       bpo       X",
            "XXXX X XXXXX X XXXX",
            "OOOX X       X XOOO",
            "XXXX X XXXXX X XXXX",
            "X                 X",
            "X  XXXXX P XXXXX  X",
            "X        X        X",
            "XXXXX XXXXXXX XXXXX",
            "X        X        X",
            "X XXXXXX 6 XXXXXX X",
            "X  12345 X        X",
            "XXXXXXXXXXXXXXXXXXX"
    };

    // FASE 2
    private String[] fase2Map = {
            "XXXXXXXXXXXXXXXXXXX",
            "X                 X",
            "X XX XXX XX XXX X X",
            "X        XX       X",
            "X XXXX XXXXXX XXX X",
            "X    123456       X",
            "X XXX X XXXXX XXX X",
            "X     X   X   X   X",
            "XX  XXXXX X XXXX  X",
            "X    s    P       X",
            "X XXX XXX X XXX XXX",
            "X   X   X   X     X",
            "X   X XXXXXXXXX   X",
            "X          u      X",
            "X XXXX  XXX  XXXX X",
            "X         t       X",
            "X XXXXX XXX XXXXX X",
            "X                 X",
            "X XXXXX XXX XXXXX X",
            "X      e X        X",
            "XXXXXXXXXXXXXXXXXXX"

    };
    // FASE 3 - NOVO MAPA COM TODOS OS MONSTROS
    private String[] fase3Map = {
            "XXXXXXXXXXXXXXXXXXX",
            "X  1              X",
            "X XXX XXXXX XXX X X",
            "X   X  b o  X   X X",
            "X X X XXXXX X X X X",
            "X X     2     X   X",
            "X XXXXX XXX XXXXX X",
            "X     X  p  X  e  X",
            "XX  XXXXX XXXXX  XX",
            "X    s    P       X",
            "X XXX XXX XXX XXX X",
            "X   X   u   X   3 X",
            "X   XXXXXXXXXXX   X",
            "X        t        X",
            "X XXXX  XXX  XXXX X",
            "X       4         X",
            "X XXXXX XXX XXXXX X",
            "X    b     o   5  X",
            "X XXXXX XXX XXXXX X",
            "X  r    X    6 t  X",
            "XXXXXXXXXXXXXXXXXXX"
    };

    // MAPA ATUAL EM USO
    private String[] tileMap;

    HashSet<Block> walls;
    HashSet<Block> treasures;
    HashSet<Inimigo> ghosts;
    Personagem pacman;

    Timer gameLoop;
    int score = 0;
    int lives = 3;
    boolean gameOver = false;
    boolean menuAtivo = true;
    String personagemSelecionado = "";
    int faseAtual = 1;

    int pacmanStartX = 0;
    int pacmanStartY = 0;
    int tesourosTotais = 6;

    PacMan() {
        setPreferredSize(new Dimension(boardWidth, boardHeight));
        setBackground(Color.DARK_GRAY);
        addKeyListener(this);
        setFocusable(true);

        //muralhas
        muralhaimagem = new ImageIcon(getClass().getResource("./Imagens/muralha.png")).getImage();
        muralha2imagem = new ImageIcon(getClass().getResource("./Imagens/muralha2.png")).getImage();
        muralha3imagem = new ImageIcon(getClass().getResource("./Imagens/muralha3.png")).getImage();

        //Inimigos
        mobAzul = new ImageIcon(getClass().getResource("./Imagens/monstroAzul.png")).getImage();
        mobRoxo = new ImageIcon(getClass().getResource("./Imagens/monstroRoxo.png")).getImage();
        mobRobo = new ImageIcon(getClass().getResource("./Imagens/monstroRobo.png")).getImage();
        mobVerde = new ImageIcon(getClass().getResource("./Imagens/monstroVerde.png")).getImage();
        mobEspectro = new ImageIcon(getClass().getResource("/Imagens/espectro.png")).getImage();
        mobSentinela = new ImageIcon(getClass().getResource("/Imagens/sentinela.png")).getImage();
        mobfuracao = new ImageIcon(getClass().getResource("/Imagens/furacao.png")).getImage();
        mobteleporte = new ImageIcon(getClass().getResource("/Imagens/mobsaltador.png")).getImage();

        // classe 1 - SOLDADO
        soldadoimagem = new ImageIcon(getClass().getResource("./Imagens/soldadoCima.png")).getImage();
        soldadoBimagem = new ImageIcon(getClass().getResource("./Imagens/soldadoBaixo.png")).getImage();
        soldadoCimagem = new ImageIcon(getClass().getResource("./Imagens/soldadoEsquerda.png")).getImage();
        soldadoDimagem = new ImageIcon(getClass().getResource("./Imagens/soldadoDireita.png")).getImage();

        // classe 2 - GUERREIRO
        guerreiroimagem = new ImageIcon(getClass().getResource("./Imagens/loboCima.png")).getImage();
        guerreiroBimagem = new ImageIcon(getClass().getResource("./Imagens/loboBaixo.png")).getImage();
        guerreiroCimagem = new ImageIcon(getClass().getResource("./Imagens/loboEsquerda.png")).getImage();
        guerreiroDimagem = new ImageIcon(getClass().getResource("./Imagens/loboDireita.png")).getImage();

        // classe 3 - NINJA
        ninjaimagem = new ImageIcon(getClass().getResource("./Imagens/NinjaCima.png")).getImage();
        ninjaBimagem = new ImageIcon(getClass().getResource("./Imagens/NinjaBaixo.png")).getImage();
        ninjaCimagem = new ImageIcon(getClass().getResource("./Imagens/NinjaEsquerda.png")).getImage();
        ninjaDimagem = new ImageIcon(getClass().getResource("./Imagens/NinjaDireita.png")).getImage();

        // classe 4 - ELFA
        elfaimagem = new ImageIcon(getClass().getResource("./Imagens/elfaCima.png")).getImage();
        elfaBimagem = new ImageIcon(getClass().getResource("./Imagens/elfaBaixo.png")).getImage();
        elfaCimagem = new ImageIcon(getClass().getResource("./Imagens/elfaEsquerda.png")).getImage();
        elfaDimagem = new ImageIcon(getClass().getResource("./Imagens/elfaDireita.png")).getImage();

        // CARREGAR IMAGENS DOS TESOUROS
        ouroImg = new ImageIcon(getClass().getResource("./Imagens/ouro.png")).getImage();
        diamanteImg = new ImageIcon(getClass().getResource("./Imagens/diamante.png")).getImage();
        dinheiroImg = new ImageIcon(getClass().getResource("./Imagens/dinheiro.png")).getImage();
        trofeuImg = new ImageIcon(getClass().getResource("./Imagens/trofeu.png")).getImage();
        bauImg = new ImageIcon(getClass().getResource("./Imagens/bau.png")).getImage();
        colarImg = new ImageIcon(getClass().getResource("./Imagens/colar.png")).getImage();

        // CARREGAR IMAGENS DOS TESOUROS DA MASMORRA
        pocaoImg = new ImageIcon(getClass().getResource("./Imagens/pocao.png")).getImage();
        pergaminhoImg = new ImageIcon(getClass().getResource("./Imagens/pergaminho.png")).getImage();
        cristalImg = new ImageIcon(getClass().getResource("./Imagens/cristal.png")).getImage();
        chaveImg = new ImageIcon(getClass().getResource("./Imagens/chave.png")).getImage();
        grimorioImg = new ImageIcon(getClass().getResource("./Imagens/grimorio.png")).getImage();
        espadaImg = new ImageIcon(getClass().getResource("./Imagens/espada.png")).getImage();

        // INICIA COM FASE 1
        tileMap = fase1Map;
        loadMap();

        gameLoop = new Timer(50, this);
    }

    public void iniciarJogo(String tipoPersonagem) {
        personagemSelecionado = tipoPersonagem;
        menuAtivo = false;

        // SEMPRE COMEÇA NA FASE 1
        faseAtual = 1;
        tileMap = fase1Map;
        loadMap();

        if (tipoPersonagem.equals("Soldado")) {
            pacman = new Soldado(soldadoDimagem, soldadoimagem, soldadoBimagem,
                    soldadoCimagem, pacmanStartX, pacmanStartY, tileSize, tileSize, walls, tileSize);

        } else if (tipoPersonagem.equals("Guerreiro")) {
            pacman = new Guerreiro(guerreiroDimagem, guerreiroimagem, guerreiroBimagem,
                    guerreiroCimagem, pacmanStartX, pacmanStartY, tileSize, tileSize, walls, tileSize);

        } else if (tipoPersonagem.equals("Ninja")) {
            pacman = new Ninja(ninjaDimagem, ninjaimagem, ninjaBimagem,
                    ninjaCimagem, pacmanStartX, pacmanStartY, tileSize, tileSize, walls, tileSize);
        } else if (tipoPersonagem.equals("Elfa")) {
            pacman = new Elfa(elfaDimagem, elfaimagem, elfaBimagem,
                    elfaCimagem, pacmanStartX, pacmanStartY, tileSize, tileSize, walls, tileSize);
        }

        lives = pacman.getVidasIniciais();
        for (Inimigo ghost : ghosts) {
            if (ghost instanceof MonstroSentinela) {
                ((MonstroSentinela) ghost).setJogador(pacman);
            }
            if (ghost instanceof MonstroRoxo) {
                ((MonstroRoxo) ghost).setJogador(pacman);
            }
        }

        for (Inimigo ghost : ghosts) {
            char[] directions = { 'U', 'D', 'L', 'R' };
            Random random = new Random();
            char newDirection = directions[random.nextInt(4)];
            ghost.updateDirection(newDirection);
        }

        gameLoop.start();
        repaint();
    }

    public void loadMap() {
        walls = new HashSet<Block>();
        treasures = new HashSet<Block>();
        ghosts = new HashSet<Inimigo>();

        for (int r = 0; r < rowCount; r++) {
            for (int c = 0; c < columnCount; c++) {
                String row = tileMap[r];
                char tileMapChar = row.charAt(c);

                int x = c * tileSize;
                int y = r * tileSize;

                if (tileMapChar == 'X') {
                    Image imagemParede;

                    if (faseAtual == 1) {
                        imagemParede = muralhaimagem;      // Fase 1
                    } else if (faseAtual == 2) {
                        imagemParede = muralha2imagem;     // Fase 2
                    } else { 
                        imagemParede = muralha3imagem;     // Fase 3
                    }

                    Block wall = new Block(imagemParede, x, y, tileSize, tileSize);
                    walls.add(wall);
                }
                else if (tileMapChar == 'b') {
                    MonstroAzul ghost = new MonstroAzul(mobAzul, x, y, tileSize, tileSize, walls, tileSize, boardWidth,
                            boardHeight);
                    ghosts.add(ghost);
                } else if (tileMapChar == 'o') {
                    MonstroRoxo ghost = new MonstroRoxo(mobRoxo, x, y, tileSize, tileSize, walls, tileSize, boardWidth,
                            boardHeight);
                    ghosts.add(ghost);
                } else if (tileMapChar == 'p') {
                    MonstroRobo ghost = new MonstroRobo(mobRobo, x, y, tileSize, tileSize, walls, tileSize, boardWidth,
                            boardHeight);
                    ghosts.add(ghost);
                } else if (tileMapChar == 'r') {
                    MonstroVerde ghost = new MonstroVerde(mobVerde, x, y, tileSize, tileSize, walls, tileSize,
                            boardWidth, boardHeight);
                    ghosts.add(ghost);
                } else if (tileMapChar == 'e') { // ADICIONE ESTA PARTE
                    MonstroEspectro ghost = new MonstroEspectro(mobEspectro, x, y, tileSize, tileSize, walls, tileSize,
                            boardWidth, boardHeight);
                    ghosts.add(ghost);

                } else if (tileMapChar == 's') { // ADICIONE ESTA PARTE
                    MonstroSentinela ghost = new MonstroSentinela(mobSentinela, x, y, tileSize, tileSize, walls,
                            tileSize,
                            boardWidth, boardHeight);
                    ghosts.add(ghost);
                } else if (tileMapChar == 't') { // ADICIONE ESTA PARTE
                    MonstroFuracao ghost = new MonstroFuracao(mobfuracao, x, y, tileSize, tileSize, walls, tileSize,
                            boardWidth, boardHeight);
                    ghosts.add(ghost);
                } else if (tileMapChar == 'u') { // ADICIONE ESTA PARTE
                    MonstroTeleporte ghost = new MonstroTeleporte(mobteleporte, x, y, tileSize, tileSize, walls,
                            tileSize,
                            boardWidth, boardHeight);
                    ghosts.add(ghost);
                } else if (tileMapChar == 'P') {
                    pacmanStartX = x;
                    pacmanStartY = y;
                }
                // CARREGAR OS 6 TESOUROS
                // CARREGAR OS 6 TESOUROS (muda conforme a fase)
                else if (tileMapChar == '1') {
                    Image img = (faseAtual == 1) ? ouroImg : (faseAtual == 2) ? pocaoImg : pocaoImg;
                    String tipo = (faseAtual == 1) ? "ouro" : (faseAtual == 2) ? "pocao" : "pocao";
                    Block treasure = new Block(img, x, y, tileSize, tileSize, tipo);
                    treasures.add(treasure);
                } else if (tileMapChar == '2') {
                    Image img = (faseAtual == 1) ? diamanteImg : pergaminhoImg;
                    String tipo = (faseAtual == 1) ? "diamante" : "pergaminho";
                    Block treasure = new Block(img, x, y, tileSize, tileSize, tipo);
                    treasures.add(treasure);
                } else if (tileMapChar == '3') {
                    Image img = (faseAtual == 1) ? dinheiroImg : cristalImg;
                    String tipo = (faseAtual == 1) ? "dinheiro" : "cristal";
                    Block treasure = new Block(img, x, y, tileSize, tileSize, tipo);
                    treasures.add(treasure);
                } else if (tileMapChar == '4') {
                    Image img = (faseAtual == 1) ? trofeuImg : chaveImg;
                    String tipo = (faseAtual == 1) ? "trofeu" : "chave";
                    Block treasure = new Block(img, x, y, tileSize, tileSize, tipo);
                    treasures.add(treasure);
                } else if (tileMapChar == '5') {
                    Image img = (faseAtual == 1) ? bauImg : grimorioImg;
                    String tipo = (faseAtual == 1) ? "bau" : "grimorio";
                    Block treasure = new Block(img, x, y, tileSize, tileSize, tipo);
                    treasures.add(treasure);
                } else if (tileMapChar == '6') {
                    Image img = (faseAtual == 1) ? colarImg : espadaImg;
                    String tipo = (faseAtual == 1) ? "colar" : "espada";
                    Block treasure = new Block(img, x, y, tileSize, tileSize, tipo);
                    treasures.add(treasure);
                }
            }
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (menuAtivo) {
            drawMenu(g);
        } else {
            draw(g);
        }
    }

    public void drawMenu(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Fundo gradiente mais escuro e dramático
        GradientPaint gradient = new GradientPaint(0, 0, new Color(10, 10, 30),
                0, boardHeight, new Color(30, 10, 50));
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, boardWidth, boardHeight);

        // Efeito de brilho no fundo
        g2d.setColor(new Color(100, 50, 200, 20));
        for (int i = 0; i < 5; i++) {
            g2d.fillOval(-100 + i * 20, -100 + i * 20, 300, 300);
            g2d.fillOval(boardWidth - 200 - i * 20, boardHeight - 200 - i * 20, 300, 300);
        }

        // Título principal com efeito neon
        g.setFont(new Font("Impact", Font.BOLD, 52));
        String titulo = "ESCOLHA SEU HERÓI";

        // Sombra do título (múltiplas camadas)
        g.setColor(new Color(0, 0, 0, 150));
        g.drawString(titulo, boardWidth / 2 - 255, 83);
        g.drawString(titulo, boardWidth / 2 - 253, 85);

        // Brilho externo amarelo
        g.setColor(new Color(255, 200, 0, 100));
        g.drawString(titulo, boardWidth / 2 - 262, 78);
        g.drawString(titulo, boardWidth / 2 - 258, 82);

        // Título principal dourado
        g.setColor(new Color(255, 215, 0));
        g.drawString(titulo, boardWidth / 2 - 260, 80);

        // Subtítulo com efeito
        g.setFont(new Font("Arial", Font.ITALIC, 18));
        g.setColor(new Color(150, 150, 200));
        g.drawString("Pressione o número para selecionar", boardWidth / 2 - 145, 125);

        // ====== CARD DO SOLDADO ======
        int cardY1 = 160;

        // Sombra do card
        g.setColor(new Color(0, 0, 0, 80));
        g.fillRoundRect(boardWidth / 2 - 218, cardY1 + 4, 440, 90, 20, 20);

        // Fundo do card com gradiente
        GradientPaint cardGrad1 = new GradientPaint(0, cardY1, new Color(0, 150, 255, 40),
                0, cardY1 + 90, new Color(0, 100, 200, 60));
        g2d.setPaint(cardGrad1);
        g2d.fillRoundRect(boardWidth / 2 - 220, cardY1, 440, 90, 20, 20);

        // Borda brilhante
        g2d.setStroke(new BasicStroke(3));
        g2d.setColor(new Color(0, 200, 255));
        g2d.drawRoundRect(boardWidth / 2 - 220, cardY1, 440, 90, 20, 20);

        // Brilho interno
        g2d.setStroke(new BasicStroke(1));
        g2d.setColor(new Color(100, 220, 255, 80));
        g2d.drawRoundRect(boardWidth / 2 - 218, cardY1 + 2, 436, 86, 18, 18);

        // Círculo do número com gradiente
        GradientPaint numGrad1 = new GradientPaint(boardWidth / 2 - 200, cardY1 + 20, new Color(0, 150, 255),
                boardWidth / 2 - 200, cardY1 + 70, new Color(0, 100, 200));
        g2d.setPaint(numGrad1);
        g2d.fillOval(boardWidth / 2 - 210, cardY1 + 20, 50, 50);

        g2d.setStroke(new BasicStroke(2));
        g2d.setColor(new Color(0, 220, 255));
        g2d.drawOval(boardWidth / 2 - 210, cardY1 + 20, 50, 50);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Impact", Font.BOLD, 36));
        g.drawString("1", boardWidth / 2 - 197, cardY1 + 55);

        // Nome do personagem
        g.setColor(new Color(200, 240, 255));
        g.setFont(new Font("Impact", Font.BOLD, 34));
        g.drawString("SOLDADO", boardWidth / 2 - 100, cardY1 + 38);

        // Atributos
        g.setFont(new Font("Arial", Font.BOLD, 15));
        g.setColor(new Color(180, 220, 255));
        g.drawString("Velocidade: NORMAL", boardWidth / 2 - 100, cardY1 + 58);
        g.setColor(new Color(255, 150, 150));
        g.drawString(" Vida: 100", boardWidth / 2 - 100, cardY1 + 75);
        g.setColor(new Color(255, 215, 0));
        g.drawString("Vidas: 2", boardWidth / 2 + 20, cardY1 + 75);

        // ====== CARD DO GUERREIRO ======
        int cardY2 = 270;

        g.setColor(new Color(0, 0, 0, 80));
        g.fillRoundRect(boardWidth / 2 - 218, cardY2 + 4, 440, 90, 20, 20);

        GradientPaint cardGrad2 = new GradientPaint(0, cardY2, new Color(0, 200, 100, 40),
                0, cardY2 + 90, new Color(0, 150, 80, 60));
        g2d.setPaint(cardGrad2);
        g2d.fillRoundRect(boardWidth / 2 - 220, cardY2, 440, 90, 20, 20);

        g2d.setStroke(new BasicStroke(3));
        g2d.setColor(new Color(0, 255, 100));
        g2d.drawRoundRect(boardWidth / 2 - 220, cardY2, 440, 90, 20, 20);

        g2d.setStroke(new BasicStroke(1));
        g2d.setColor(new Color(100, 255, 150, 80));
        g2d.drawRoundRect(boardWidth / 2 - 218, cardY2 + 2, 436, 86, 18, 18);

        GradientPaint numGrad2 = new GradientPaint(boardWidth / 2 - 200, cardY2 + 20, new Color(0, 200, 100),
                boardWidth / 2 - 200, cardY2 + 70, new Color(0, 150, 80));
        g2d.setPaint(numGrad2);
        g2d.fillOval(boardWidth / 2 - 210, cardY2 + 20, 50, 50);

        g2d.setStroke(new BasicStroke(2));
        g2d.setColor(new Color(0, 255, 150));
        g2d.drawOval(boardWidth / 2 - 210, cardY2 + 20, 50, 50);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Impact", Font.BOLD, 36));
        g.drawString("2", boardWidth / 2 - 197, cardY2 + 55);

        g.setColor(new Color(200, 255, 200));
        g.setFont(new Font("Impact", Font.BOLD, 34));
        g.drawString("GUERREIRO", boardWidth / 2 - 100, cardY2 + 38);

        g.setFont(new Font("Arial", Font.BOLD, 15));
        g.setColor(new Color(180, 255, 200));
        g.drawString("Velocidade: LENTA", boardWidth / 2 - 100, cardY2 + 58);
        g.setColor(new Color(255, 150, 150));
        g.drawString("Vida: 150", boardWidth / 2 - 100, cardY2 + 75);
        g.setColor(new Color(255, 215, 0));
        g.drawString("Vidas: 3", boardWidth / 2 + 20, cardY2 + 75);

        // ====== CARD DO NINJA ======
        int cardY3 = 380;

        g.setColor(new Color(0, 0, 0, 80));
        g.fillRoundRect(boardWidth / 2 - 218, cardY3 + 4, 440, 90, 20, 20);

        GradientPaint cardGrad3 = new GradientPaint(0, cardY3, new Color(200, 0, 200, 40),
                0, cardY3 + 90, new Color(150, 0, 150, 60));
        g2d.setPaint(cardGrad3);
        g2d.fillRoundRect(boardWidth / 2 - 220, cardY3, 440, 90, 20, 20);

        g2d.setStroke(new BasicStroke(3));
        g2d.setColor(new Color(255, 0, 255));
        g2d.drawRoundRect(boardWidth / 2 - 220, cardY3, 440, 90, 20, 20);

        g2d.setStroke(new BasicStroke(1));
        g2d.setColor(new Color(255, 100, 255, 80));
        g2d.drawRoundRect(boardWidth / 2 - 218, cardY3 + 2, 436, 86, 18, 18);

        GradientPaint numGrad3 = new GradientPaint(boardWidth / 2 - 200, cardY3 + 20, new Color(200, 0, 200),
                boardWidth / 2 - 200, cardY3 + 70, new Color(150, 0, 150));
        g2d.setPaint(numGrad3);
        g2d.fillOval(boardWidth / 2 - 210, cardY3 + 20, 50, 50);

        g2d.setStroke(new BasicStroke(2));
        g2d.setColor(new Color(255, 100, 255));
        g2d.drawOval(boardWidth / 2 - 210, cardY3 + 20, 50, 50);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Impact", Font.BOLD, 36));
        g.drawString("3", boardWidth / 2 - 197, cardY3 + 55);

        g.setColor(new Color(255, 200, 255));
        g.setFont(new Font("Impact", Font.BOLD, 34));
        g.drawString("NINJA", boardWidth / 2 - 100, cardY3 + 38);

        g.setFont(new Font("Arial", Font.BOLD, 15));
        g.setColor(new Color(255, 180, 255));
        g.drawString("Velocidade: RAPIDA", boardWidth / 2 - 100, cardY3 + 58);
        g.setColor(new Color(255, 150, 150));
        g.drawString(" Vida: 70", boardWidth / 2 - 100, cardY3 + 75);
        g.setColor(new Color(255, 215, 0));
        g.drawString("Vidas: 1", boardWidth / 2 + 20, cardY3 + 75);

        // Rodapé com efeito
        g.setColor(new Color(100, 100, 150));
        g.setFont(new Font("Arial", Font.BOLD, 13));
        g.drawString("Use as setas do teclado | Complete 2 fases!", boardWidth / 2 - 180, 630);

        // Versão com brilho
        g.setColor(new Color(80, 80, 120));
        g.setFont(new Font("Arial", Font.BOLD, 11));
        g.drawString("v2.0", 10, boardHeight - 10);

        // ====== CARD DA ELFA ======
        int cardY4 = 490;

        g.setColor(new Color(0, 0, 0, 80));
        g.fillRoundRect(boardWidth / 2 - 218, cardY4 + 4, 440, 90, 20, 20);

        GradientPaint cardGrad4 = new GradientPaint(0, cardY4, new Color(200, 100, 200, 40),
                0, cardY4 + 90, new Color(150, 50, 150, 60));
        g2d.setPaint(cardGrad4);
        g2d.fillRoundRect(boardWidth / 2 - 220, cardY4, 440, 90, 20, 20);

        g2d.setStroke(new BasicStroke(3));
        g2d.setColor(new Color(255, 150, 255));
        g2d.drawRoundRect(boardWidth / 2 - 220, cardY4, 440, 90, 20, 20);

        g2d.setStroke(new BasicStroke(1));
        g2d.setColor(new Color(255, 180, 255, 80));
        g2d.drawRoundRect(boardWidth / 2 - 218, cardY4 + 2, 436, 86, 18, 18);

        GradientPaint numGrad4 = new GradientPaint(boardWidth / 2 - 200, cardY4 + 20, new Color(200, 100, 200),
                boardWidth / 2 - 200, cardY4 + 70, new Color(150, 50, 150));
        g2d.setPaint(numGrad4);
        g2d.fillOval(boardWidth / 2 - 210, cardY4 + 20, 50, 50);

        g2d.setStroke(new BasicStroke(2));
        g2d.setColor(new Color(255, 150, 255));
        g2d.drawOval(boardWidth / 2 - 210, cardY4 + 20, 50, 50);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Impact", Font.BOLD, 36));
        g.drawString("4", boardWidth / 2 - 197, cardY4 + 55);

        g.setColor(new Color(255, 200, 255));
        g.setFont(new Font("Impact", Font.BOLD, 34));
        g.drawString("ELFA", boardWidth / 2 - 100, cardY4 + 38);

        g.setFont(new Font("Arial", Font.BOLD, 15));
        g.setColor(new Color(255, 180, 255));
        g.drawString("Velocidade: RAPIDA", boardWidth / 2 - 100, cardY4 + 58);
        g.setColor(new Color(255, 150, 150));
        g.drawString(" Vida: 80", boardWidth / 2 - 100, cardY4 + 75);
        g.setColor(new Color(255, 215, 0));
        g.drawString("Vidas: 1", boardWidth / 2 + 20, cardY4 + 75);
    }

    public void draw(Graphics g) {
        if (faseAtual == 1) {
            g.setColor(Color.DARK_GRAY); // cor mapa 01
        } else if (faseAtual == 2) {
            g.setColor(new Color(54, 54, 54)); // cor mapa 02
        } else if (faseAtual == 3) {
            g.setColor(new Color(139, 69, 1)); // cor mapa 03
        }
        g.fillRect(0, 0, boardWidth, boardHeight);

        if (pacman != null) {
            g.drawImage(pacman.image, pacman.x, pacman.y, pacman.width, pacman.height, null);
        }

        for (Inimigo ghost : ghosts) {
            g.drawImage(ghost.image, ghost.x, ghost.y, ghost.width, ghost.height, null);
        }

        for (Block wall : walls) {
            g.drawImage(wall.image, wall.x, wall.y, wall.width, wall.height, null);
        }

        // DESENHAR OS TESOUROS
        for (Block treasure : treasures) {
            g.drawImage(treasure.image, treasure.x, treasure.y, treasure.width, treasure.height, null);
        }

        g.setFont(new Font("Arial", Font.PLAIN, 18));
        if (gameOver) {
            g.setColor(Color.WHITE);
            g.drawString("Game Over: " + String.valueOf(score), tileSize / 2, tileSize / 2);
        } else {
            g.setColor(Color.WHITE);
            String info = "x" + lives + " | " + personagemSelecionado +
                    " | Fase: " + faseAtual +
                    " | Tesouros: " + treasures.size() + "/" + tesourosTotais +
                    " | Score: " + score;
            g.drawString(info, tileSize / 2, tileSize / 2);
        }
    }

    public void movePacman() {
        pacman.mover();

        // COLETAR TESOUROS

        Block treasureCollected = null;
        for (Block treasure : treasures) {
            if (collision(pacman, treasure)) {
                treasureCollected = treasure;
                score += treasure.getValor();
            }
        }
        treasures.remove(treasureCollected);

        // QUANDO PEGAR TODOS OS 6 TESOUROS
        if (treasures.isEmpty()) {
            faseAtual++; // Passa para próxima fase

            if (faseAtual == 2) {
                // VAI PARA FASE 2
                tileMap = fase2Map;
                loadMap();

                // RECRIA O PERSONAGEM COM O NOVO MAPA
                if (personagemSelecionado.equals("Soldado")) {
                    pacman = new Soldado(soldadoDimagem, soldadoimagem, soldadoBimagem,
                            soldadoCimagem, pacmanStartX, pacmanStartY, tileSize, tileSize, walls, tileSize);
                } else if (personagemSelecionado.equals("Guerreiro")) {
                    pacman = new Guerreiro(guerreiroDimagem, guerreiroimagem, guerreiroBimagem,
                            guerreiroCimagem, pacmanStartX, pacmanStartY, tileSize, tileSize, walls, tileSize);
                } else if (personagemSelecionado.equals("Ninja")) {
                    pacman = new Ninja(ninjaDimagem, ninjaimagem, ninjaBimagem,
                            ninjaCimagem, pacmanStartX, pacmanStartY, tileSize, tileSize, walls, tileSize);
                } else if (personagemSelecionado.equals("Elfa")) {
                    pacman = new Elfa(elfaDimagem, elfaimagem, elfaBimagem,
                            elfaCimagem, pacmanStartX, pacmanStartY, tileSize, tileSize, walls, tileSize);
                }

                // ADICIONE ESTE BLOCO AQUI
                for (Inimigo ghost : ghosts) {
                    if (ghost instanceof MonstroSentinela) {
                        ((MonstroSentinela) ghost).setJogador(pacman);
                    }
                    if (ghost instanceof MonstroRoxo) {
                        ((MonstroRoxo) ghost).setJogador(pacman);
                    }
                    if (ghost instanceof MonstroTeleporte) {
                        ((MonstroTeleporte) ghost).setJogador(pacman);
                    }

                }
                // FIM DA CORREÇÃO

                resetPositions();
            } else if (faseAtual == 3) {
                // VAI PARA FASE 3
                tileMap = fase3Map;
                loadMap();

                if (personagemSelecionado.equals("Soldado")) {
                    pacman = new Soldado(soldadoDimagem, soldadoimagem, soldadoBimagem,
                            soldadoCimagem, pacmanStartX, pacmanStartY, tileSize, tileSize, walls, tileSize);
                } else if (personagemSelecionado.equals("Guerreiro")) {
                    pacman = new Guerreiro(guerreiroDimagem, guerreiroimagem, guerreiroBimagem,
                            guerreiroCimagem, pacmanStartX, pacmanStartY, tileSize, tileSize, walls, tileSize);
                } else if (personagemSelecionado.equals("Ninja")) {
                    pacman = new Ninja(ninjaDimagem, ninjaimagem, ninjaBimagem,
                            ninjaCimagem, pacmanStartX, pacmanStartY, tileSize, tileSize, walls, tileSize);
                } else if (personagemSelecionado.equals("Elfa")) {
                    pacman = new Elfa(elfaDimagem, elfaimagem, elfaBimagem,
                            elfaCimagem, pacmanStartX, pacmanStartY, tileSize, tileSize, walls, tileSize);
                }

                for (Inimigo ghost : ghosts) {
                    if (ghost instanceof MonstroSentinela) {
                        ((MonstroSentinela) ghost).setJogador(pacman);
                    }
                    if (ghost instanceof MonstroRoxo) {
                        ((MonstroRoxo) ghost).setJogador(pacman);
                    }
                    if (ghost instanceof MonstroTeleporte) {
                        ((MonstroTeleporte) ghost).setJogador(pacman);
                    }
                }

                resetPositions();

            } else if (faseAtual == 4) {
                // TERMINOU A FASE 3, VOLTA PRO MENU
                gameLoop.stop();
                menuAtivo = true;
                gameOver = false;
                personagemSelecionado = "";
                pacman = null;
                faseAtual = 1;
                score = 0;
                repaint();
            }
        }
        for (Inimigo ghost : ghosts) {
            if (ghost instanceof MonstroRoxo) {
                ((MonstroRoxo) ghost).setJogador(pacman);
            }
        }
    }

    public boolean collision(Personagem a, Block b) {
        return a.x < b.x + b.width &&
                a.x + a.width > b.x &&
                a.y < b.y + b.height &&
                a.y + a.height > b.y;
    }

    public void move() {
        for (Inimigo ghost : ghosts) {
            if (pacman.collision(ghost)) {
                // ✅ CHAMA O MÉTODO DA INTERFACE
                pacman.receberAtaque();

                lives -= 1;
                if (lives == 0) {
                    gameOver = true;
                    return;
                }
                resetPositions();
            }

            ghost.mover();
        }
    }

    public void resetPositions() {
        pacman.reset();
        for (Inimigo ghost : ghosts) {
            ghost.reset();
            char[] directions = { 'U', 'D', 'L', 'R' };
            Random random = new Random();
            char newDirection = directions[random.nextInt(4)];
            ghost.updateDirection(newDirection);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!menuAtivo) {
            move();
            repaint();
            if (gameOver) {
                gameLoop.stop();
            }
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (menuAtivo) {
            if (e.getKeyCode() == KeyEvent.VK_1) {
                iniciarJogo("Soldado");
            } else if (e.getKeyCode() == KeyEvent.VK_2) {
                iniciarJogo("Guerreiro");
            } else if (e.getKeyCode() == KeyEvent.VK_3) {
                iniciarJogo("Ninja");
            } else if (e.getKeyCode() == KeyEvent.VK_4) {
                iniciarJogo("Elfa");
            }
            return;
        }

        if (gameOver) {
            loadMap();
            resetPositions();
            lives = 3;
            score = 0;
            gameOver = false;
            menuAtivo = true;
            personagemSelecionado = "";
            pacman = null;
            repaint();
            return;
        }
        // ✅ DASH DA ELFA - ADICIONE ESTE BLOCO ANTES DOS CONTROLES
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            if (pacman instanceof Elfa) {
                ((Elfa) pacman).usarDash();
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_UP) {
            pacman.updateDirection('U');
            pacman.atualizarImagem();
            movePacman();
        } else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
            pacman.updateDirection('D');
            pacman.atualizarImagem();
            movePacman();
        } else if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            pacman.updateDirection('L');
            pacman.atualizarImagem();
            movePacman();
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            pacman.updateDirection('R');
            pacman.atualizarImagem();
            movePacman();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}