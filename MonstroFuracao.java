import java.awt.Image;
import java.util.HashSet;
import java.util.Random;

public class MonstroFuracao extends Inimigo {
    private int jumpCooldown = 0;
    private int jumpInterval = 2; // Pula rápido (a cada 15 frames)
    private int jumpDistance;
    private Random random = new Random();
    
    public MonstroFuracao(Image image, int x, int y, int width, int height,
                           HashSet<Block> walls, int tileSize, int boardWidth, int boardHeight) {
        super(image, x, y, width, height, walls, tileSize, boardWidth, boardHeight);
        
        this.velocidade = 0; // SEM movimento normal, só pula
        this.jumpDistance = tileSize; // Pula 1 tile por vez
        this.velocityX = 0;
        this.velocityY = 0;
    }
    
    @Override
    public void mover() {
        jumpCooldown++;
        
        // Pula constantemente
        if (jumpCooldown >= jumpInterval) {
            darPulinhoAleatorio();
            jumpCooldown = 0;
        }
        
        // NÃO chama super.mover() - não queremos movimento normal
    }
    
    private void darPulinhoAleatorio() {
        // Escolhe direção aleatória
        int direcao = random.nextInt(4);
        
        // Salva posição anterior para verificar colisão
        int oldX = this.x;
        int oldY = this.y;
        
        switch (direcao) {
            case 0: // Cima
                this.y -= jumpDistance;
                this.direction = 'U';
                break;
            case 1: // Baixo
                this.y += jumpDistance;
                this.direction = 'D';
                break;
            case 2: // Esquerda
                this.x -= jumpDistance;
                this.direction = 'L';
                break;
            case 3: // Direita
                this.x += jumpDistance;
                this.direction = 'R';
                break;
        }
        
        // Verifica se bateu em parede
        boolean bateu = false;
        for (Block wall : walls) {
            if (this.x < wall.x + wall.width &&
                this.x + this.width > wall.x &&
                this.y < wall.y + wall.height &&
                this.y + this.height > wall.y) {
                bateu = true;
                break;
            }
        }
        
        // Verifica limites do tabuleiro
        if (this.x <= 0 || this.x + width >= boardWidth || 
            this.y <= 0 || this.y + height >= boardHeight) {
            bateu = true;
        }
        
        // Se bateu, volta pra posição anterior e tenta outra direção
        if (bateu) {
            this.x = oldX;
            this.y = oldY;
        }
    }
}