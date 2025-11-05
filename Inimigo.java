import java.awt.Image;
import java.util.HashSet;
import java.util.Random;
import java.util.ArrayList;

public class Inimigo extends Personagem {
    protected Random random = new Random();
    protected char[] directions = {'U', 'D', 'L', 'R'};
    protected int boardWidth;
    protected int boardHeight;
    protected int tileSize;
    
    public Inimigo(Image image, int x, int y, int width, int height,
                   HashSet<Block> walls, int tileSize, int boardWidth, int boardHeight) {
        super(image, x, y, width, height, walls, tileSize);
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;
        this.tileSize = tileSize;
        this.velocidade = tileSize / 4;
        
        // Inicia com direção aleatória válida
        char direcaoInicial = directions[random.nextInt(4)];
        updateDirection(direcaoInicial);
    }
    
    @Override
    public void mover() {
        // Regra especial: força movimento para cima em y = tileSize*9
        if (y == tileSize * 9 && direction != 'U' && direction != 'D') {
            updateDirection('U');
        }
        
        // Salva posição anterior
        int prevX = x;
        int prevY = y;
        
        // Move o inimigo
        x += velocityX;
        y += velocityY;
        
        // Verifica colisões
        boolean temColisao = false;
        
        // Verifica colisão com paredes
        for (Block wall : walls) {
            if (collision(this, wall)) {
                temColisao = true;
                break;
            }
        }
        
        // Verifica limites do tabuleiro
        if (x <= 0 || x + width >= boardWidth || 
            y <= 0 || y + height >= boardHeight) {
            temColisao = true;
        }
        
        // Se colidiu, volta à posição anterior e escolhe nova direção
        if (temColisao) {
            x = prevX;
            y = prevY;
            
            // Tenta encontrar uma direção válida
            ArrayList<Character> direcoesValidas = getDirecoesValidas();
            
            if (!direcoesValidas.isEmpty()) {
                // Escolhe aleatoriamente entre as direções válidas
                char novaDirecao = direcoesValidas.get(random.nextInt(direcoesValidas.size()));
                updateDirection(novaDirecao);
            } else {
                // Se não há direção válida, escolhe aleatoriamente
                char novaDirecao = directions[random.nextInt(4)];
                updateDirection(novaDirecao);
            }
        }
    }
    
    protected ArrayList<Character> getDirecoesValidas() {
        ArrayList<Character> validas = new ArrayList<>();
        
        for (char dir : directions) {
            if (isDirecaoValida(dir)) {
                validas.add(dir);
            }
        }
        
        return validas;
    }
    
    protected boolean isDirecaoValida(char dir) {
        int testX = x;
        int testY = y;
        int distancia = tileSize;
        
        // Calcula posição de teste
        switch (dir) {
            case 'U':
                testY -= distancia;
                break;
            case 'D':
                testY += distancia;
                break;
            case 'L':
                testX -= distancia;
                break;
            case 'R':
                testX += distancia;
                break;
        }
        
        // Verifica limites
        if (testX <= 0 || testX + width >= boardWidth || 
            testY <= 0 || testY + height >= boardHeight) {
            return false;
        }
        
        // Verifica paredes
        for (Block wall : walls) {
            if (testX < wall.x + wall.width &&
                testX + width > wall.x &&
                testY < wall.y + wall.height &&
                testY + height > wall.y) {
                return false;
            }
        }
        
        return true;
    }
    
    @Override
    public void atualizarImagem() {
        // Inimigos mantêm a mesma imagem
    }
}