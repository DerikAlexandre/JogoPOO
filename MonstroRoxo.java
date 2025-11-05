import java.awt.Image;
import java.util.HashSet;
import java.util.ArrayList;

// 🟣 MONSTRO ROXO - PERSEGUE O JOGADOR
public class MonstroRoxo extends Inimigo {
    private Personagem jogador;
    
    public MonstroRoxo(Image image, int x, int y, int width, int height,
                       HashSet<Block> walls, int tileSize, int boardWidth, int boardHeight) {
        super(image, x, y, width, height, walls, tileSize, boardWidth, boardHeight);
        
        // Velocidade normal
        this.velocidade = tileSize / 8;
    }
    
    // Método para definir o jogador que será perseguido
    public void setJogador(Personagem jogador) {
        this.jogador = jogador;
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
        
        for (Block wall : walls) {
            if (collision(this, wall)) {
                temColisao = true;
                break;
            }
        }
        
        if (x <= 0 || x + width >= boardWidth || 
            y <= 0 || y + height >= boardHeight) {
            temColisao = true;
        }
        
        if (temColisao) {
            x = prevX;
            y = prevY;
            
            // COMPORTAMENTO ESPECIAL: Tenta ir na direção do jogador
            if (jogador != null) {
                char melhorDirecao = calcularDirecaoParaJogador();
                ArrayList<Character> direcoesValidas = getDirecoesValidas();
                
                // Se a melhor direção é válida, usa ela
                if (direcoesValidas.contains(melhorDirecao)) {
                    updateDirection(melhorDirecao);
                } 
                // Senão, escolhe a direção válida mais próxima do jogador
                else if (!direcoesValidas.isEmpty()) {
                    char direcaoEscolhida = escolherMelhorDirecaoValida(direcoesValidas);
                    updateDirection(direcaoEscolhida);
                }
                // Última opção: direção aleatória
                else {
                    char novaDirecao = directions[random.nextInt(4)];
                    updateDirection(novaDirecao);
                }
            } else {
                // Se não tem jogador definido, comporta-se como inimigo normal
                ArrayList<Character> direcoesValidas = getDirecoesValidas();
                if (!direcoesValidas.isEmpty()) {
                    char novaDirecao = direcoesValidas.get(random.nextInt(direcoesValidas.size()));
                    updateDirection(novaDirecao);
                }
            }
        } else {
            // A cada 15% das vezes, tenta ajustar direção para perseguir melhor
            if (jogador != null && random.nextInt(100) < 15) {
                char melhorDirecao = calcularDirecaoParaJogador();
                if (isDirecaoValida(melhorDirecao)) {
                    updateDirection(melhorDirecao);
                }
            }
        }
    }
    
    // Calcula qual direção leva mais perto do jogador
    private char calcularDirecaoParaJogador() {
        int deltaX = jogador.x - this.x;
        int deltaY = jogador.y - this.y;
        
        // Decide se movimento horizontal ou vertical é mais importante
        if (Math.abs(deltaX) > Math.abs(deltaY)) {
            return (deltaX > 0) ? 'R' : 'L';
        } else {
            return (deltaY > 0) ? 'D' : 'U';
        }
    }
    
    // Escolhe a direção válida que deixa mais perto do jogador
    private char escolherMelhorDirecaoValida(ArrayList<Character> direcoesValidas) {
        char melhorDirecao = direcoesValidas.get(0);
        double menorDistancia = Double.MAX_VALUE;
        
        for (char dir : direcoesValidas) {
            double distancia = calcularDistanciaSeMovesse(dir);
            if (distancia < menorDistancia) {
                menorDistancia = distancia;
                melhorDirecao = dir;
            }
        }
        
        return melhorDirecao;
    }
    
    // Calcula distância até o jogador se movesse nessa direção
    private double calcularDistanciaSeMovesse(char dir) {
        int testX = x;
        int testY = y;
        
        switch (dir) {
            case 'U': testY -= velocidade; break;
            case 'D': testY += velocidade; break;
            case 'L': testX -= velocidade; break;
            case 'R': testX += velocidade; break;
        }
        
        int deltaX = jogador.x - testX;
        int deltaY = jogador.y - testY;
        
        return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }
}