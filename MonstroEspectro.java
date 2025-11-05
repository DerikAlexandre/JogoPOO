import java.awt.*;
import java.util.HashSet;
import java.util.Random;

public class MonstroEspectro extends Inimigo {
    private long ultimaAtivacao = 0;
    private long duracaoFase = 2000; // 2 segundos atravessando
    private long intervaloFase = 5000; // 5 segundos de cooldown
    private boolean atravessandoParede = false;

    public MonstroEspectro(Image image, int x, int y, int width, int height, 
                           HashSet<Block> walls, int tileSize, int boardWidth, int boardHeight) {
        super(image, x, y, width, height, walls, tileSize, boardWidth, boardHeight);
        updateDirection('U');
    }

    @Override
    public void mover() {
        long tempoAtual = System.currentTimeMillis();
        
        // Verifica se pode ativar a fase fantasma
        if (!atravessandoParede && (tempoAtual - ultimaAtivacao) >= intervaloFase) {
            atravessandoParede = true;
            ultimaAtivacao = tempoAtual;
        }
        
        // Desativa a fase fantasma após 2 segundos
        if (atravessandoParede && (tempoAtual - ultimaAtivacao) >= duracaoFase) {
            atravessandoParede = false;
        }

        if (atravessandoParede) {
            // MODO FANTASMA - Atravessa paredes
            x += velocityX;
            y += velocityY;
            
            // Apenas impede de sair do mapa
            if (x < 0 || x + width > boardWidth) {
                velocityX *= -1;
                x += velocityX;
            }
            if (y < 0 || y + height > boardHeight) {
                velocityY *= -1;
                y += velocityY;
            }
        } else {
            // MODO NORMAL - usa o comportamento padrão da classe Inimigo
            super.mover();
        }
    }

    // Método para desenhar efeito fantasma
    public void desenharEfeito(Graphics g, int x, int y, int width, int height) {
        if (atravessandoParede) {
            // Desenha aura branca/azul translúcida
            Graphics2D g2d = (Graphics2D) g;
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));
            g2d.setColor(new Color(150, 200, 255));
            g2d.fillOval(x - 5, y - 5, width + 10, height + 10);
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));
        }
    }

    public boolean isAtravessandoParede() {
        return atravessandoParede;
    }
    
}