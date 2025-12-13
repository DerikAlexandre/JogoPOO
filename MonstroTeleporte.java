import java.awt.Image;
import java.util.HashSet;
import java.util.Random;

public class MonstroTeleporte extends Inimigo {
    private int teleportCooldown = 0;
    private int teleportInterval = 180; // ~3 segundos
    private Random random = new Random();
    private Personagem jogador; // Referência ao jogador
    
    public MonstroTeleporte(Image image, int x, int y, int width, int height,
                          HashSet<Block> walls, int tileSize, int boardWidth, int boardHeight) {
        super(image, x, y, width, height, walls, tileSize, boardWidth, boardHeight);
        
        // Velocidade normal
        this.velocidade = tileSize / 8;
        
        // Recalcula velocityX e velocityY
        switch (this.direction) {
            case 'U':
                this.velocityX = 0;
                this.velocityY = -this.velocidade;
                break;
            case 'D':
                this.velocityX = 0;
                this.velocityY = this.velocidade;
                break;
            case 'L':
                this.velocityX = -this.velocidade;
                this.velocityY = 0;
                break;
            case 'R':
                this.velocityX = this.velocidade;
                this.velocityY = 0;
                break;
        }
    }
    
    public void setJogador(Personagem jogador) {
        this.jogador = jogador;
    }
    
    @Override
    public void mover() {
        if (jogador != null) {
            // Calcula distância do jogador
            int dx = jogador.x - this.x;
            int dy = jogador.y - this.y;
            double distancia = Math.sqrt(dx * dx + dy * dy);
            
            // Se estiver longe, prepara para teleportar
            teleportCooldown++;
            if (distancia > 200 && teleportCooldown >= teleportInterval) {
                teleportarPertoJogador();
                teleportCooldown = 0;
            }
        }
        
        // Movimento normal
        super.mover();
    }
    
    private void teleportarPertoJogador() {
        if (jogador == null) return;
        
        // Tenta até 10 vezes encontrar uma posição válida
        for (int tentativa = 0; tentativa < 10; tentativa++) {
            // Teleporta em um raio de 50-150 pixels do jogador
            double angulo = random.nextDouble() * Math.PI * 2;
            int distancia = 50 + random.nextInt(100);
            
            int novoX = jogador.x + (int)(Math.cos(angulo) * distancia);
            int novoY = jogador.y + (int)(Math.sin(angulo) * distancia);
            
            // Arredonda para o grid
            novoX = (novoX / tileSize) * tileSize;
            novoY = (novoY / tileSize) * tileSize;
            
            // Mantém dentro dos limites
            if (novoX < tileSize) novoX = tileSize;
            if (novoX > boardWidth - width - tileSize) novoX = boardWidth - width - tileSize;
            if (novoY < tileSize) novoY = tileSize;
            if (novoY > boardHeight - height - tileSize) novoY = boardHeight - height - tileSize;
            
            // Verifica se a posição é válida (não tem parede)
            if (posicaoValida(novoX, novoY)) {
                this.x = novoX;
                this.y = novoY;
                return; // Conseguiu teleportar, sai do método
            }
        }
        
        // Se não achou posição válida em 10 tentativas, não teleporta
    }
    
    private boolean posicaoValida(int testX, int testY) {
        // Verifica se não está colidindo com nenhuma parede
        for (Block wall : walls) {
            if (testX < wall.x + wall.width &&
                testX + this.width > wall.x &&
                testY < wall.y + wall.height &&
                testY + this.height > wall.y) {
                return false; // Está em cima de uma parede
            }
        }
        return true; // Posição válida
    }
}