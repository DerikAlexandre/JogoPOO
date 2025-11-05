import java.awt.*;
import java.util.HashSet;

public class MonstroSentinela extends Inimigo {
    private Personagem jogador;
    private int distanciaAtivacao = 8; // tiles de distância para ativar
    private boolean ativado = false;
    private int xInicial;
    private int yInicial;
    private int velocidadeLenta = 2; // Muito lento

    public MonstroSentinela(Image image, int x, int y, int width, int height, 
                            HashSet<Block> walls, int tileSize, int boardWidth, int boardHeight) {
        super(image, x, y, width, height, walls, tileSize, boardWidth, boardHeight);
        this.xInicial = x;
        this.yInicial = y;
        this.velocityX = 0;
        this.velocityY = 0;
    }

    public void setJogador(Personagem jogador) {
        this.jogador = jogador;
    }

    @Override
    public void mover() {
        if (jogador == null) {
            return; // Fica parado se não há jogador
        }

        // Calcula distância até o jogador
        double distancia = calcularDistancia(jogador);
        double distanciaEmTiles = distancia / tileSize;

        // Ativa se o jogador está perto
        if (!ativado && distanciaEmTiles <= distanciaAtivacao) {
            ativado = true;
        }

        // Se não está ativado, fica parado
        if (!ativado) {
            return;
        }

        // PERSEGUE O JOGADOR LENTAMENTE
        perseguirJogador();
    }

    private void perseguirJogador() {
        // Salva posição anterior
        int prevX = x;
        int prevY = y;

        // Calcula direção para o jogador
        int dx = jogador.x - this.x;
        int dy = jogador.y - this.y;

        // Move MUITO lentamente
        if (Math.abs(dx) > Math.abs(dy)) {
            // Move horizontalmente
            if (dx > 0) {
                updateDirection('R');
            } else {
                updateDirection('L');
            }
        } else {
            // Move verticalmente
            if (dy > 0) {
                updateDirection('D');
            } else {
                updateDirection('U');
            }
        }

        // Tenta mover
        x += velocityX;
        y += velocityY;

        // Verifica colisão com paredes
        boolean colidiu = false;
        for (Block wall : walls) {
            if (collision(this, wall)) {
                colidiu = true;
                break;
            }
        }

        // Se colidiu, volta para posição anterior
        if (colidiu) {
            x = prevX;
            y = prevY;
        }
    }

    private double calcularDistancia(Personagem jogador) {
        int dx = jogador.x - this.x;
        int dy = jogador.y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public void updateDirection(char direction) {
        this.direction = direction;
        
        switch (direction) {
            case 'U':
                velocityX = 0;
                velocityY = -velocidadeLenta;
                break;
            case 'D':
                velocityX = 0;
                velocityY = velocidadeLenta;
                break;
            case 'L':
                velocityX = -velocidadeLenta;
                velocityY = 0;
                break;
            case 'R':
                velocityX = velocidadeLenta;
                velocityY = 0;
                break;
        }
    }

    @Override
    public void reset() {
        super.reset();
        this.x = xInicial;
        this.y = yInicial;
        this.ativado = false; // Volta a ficar parado
        this.velocityX = 0;
        this.velocityY = 0;
    }

    // Método para desenhar efeito visual
    public void desenharEfeito(Graphics g, int x, int y, int width, int height) {
        if (ativado) {
            // Desenha aura marrom/laranja quando ativado
            Graphics2D g2d = (Graphics2D) g;
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.4f));
            g2d.setColor(new Color(139, 69, 19)); // Marrom
            g2d.fillOval(x - 6, y - 6, width + 12, height + 12);
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));
        } else {
            // Desenha círculo de "dormindo" quando não ativado
            Graphics2D g2d = (Graphics2D) g;
            g2d.setColor(new Color(100, 100, 100, 100));
            g2d.fillOval(x + width/4, y - 10, 8, 8);
            g2d.fillOval(x + width/2, y - 10, 8, 8);
            g2d.fillOval(x + 3*width/4, y - 10, 8, 8);
        }
    }

    public boolean isAtivado() {
        return ativado;
    }

    // Este monstro causa DANO DOBRADO
    public int getDano() {
        return 2; // Causa 2 vidas de dano em vez de 1
    }
}