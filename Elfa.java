import java.awt.*;
import java.util.HashSet;

public class Elfa extends Personagem {
    private Image imagemCima, imagemBaixo, imagemEsquerda, imagemDireita;
    private long ultimoDash = 0;
    private long cooldownDash = 4000; // 4 segundos

    public Elfa(Image imagemDireita, Image imagemCima, Image imagemBaixo, 
                Image imagemEsquerda, int x, int y, int width, int height,
                HashSet<Block> walls, int tileSize) {
        super(imagemDireita, x, y, width, height, walls, tileSize);
        this.imagemCima = imagemCima;
        this.imagemBaixo = imagemBaixo;
        this.imagemEsquerda = imagemEsquerda;
        this.imagemDireita = imagemDireita;
        
        this.velocidade = tileSize / 8; // mais rápida
        this.vida = 80;                // menos resistente
        this.vidasIniciais = 1;
    }

    @Override
    public void mover() {
        // Movimento normal com colisões
        x += velocityX;
        y += velocityY;

        for (Block wall : walls) {
            if (collision(this, wall)) {
                x -= velocityX;
                y -= velocityY;
                break;
            }
        }
    }
    
    // === HABILIDADE 1: DASH (TELEPORTE DE 2 BLOCOS) ===
    public void usarDash() {
        long tempoAtual = System.currentTimeMillis();
        
        // Verifica cooldown
        if (tempoAtual - ultimoDash < cooldownDash) {
            return; // Ainda em cooldown
        }
        
        // Distância do dash em pixels (2 blocos)
        int dashDistancia = tileSize * 2;
        
        // Calcula nova posição baseada na direção
        int novoX = x;
        int novoY = y;
        
        switch(direction) {
            case 'U': 
                novoY = y - dashDistancia; 
                break;
            case 'D': 
                novoY = y + dashDistancia; 
                break;
            case 'L': 
                novoX = x - dashDistancia; 
                break;
            case 'R': 
                novoX = x + dashDistancia; 
                break;
        }
        
        // Verifica quantas paredes ÚNICAS existem no caminho
        int blocosNoCaminho = contarBlocosUnicos(x, y, novoX, novoY);
        
        // Se tiver mais de 1 bloco no caminho, cancela o dash
        if (blocosNoCaminho > 1) {
            return; // Não pode dar dash
        }
        
        // Move para nova posição
        x = novoX;
        y = novoY;
        
        // Atualiza o tempo do último dash
        ultimoDash = tempoAtual;
    }
    
    // Conta quantos blocos ÚNICOS existem no caminho do dash
    private int contarBlocosUnicos(int x1, int y1, int x2, int y2) {
        HashSet<Block> blocosEncontrados = new HashSet<>();
        
        // Verifica cada tile no caminho (baseado em tileSize)
        int distanciaX = Math.abs(x2 - x1);
        int distanciaY = Math.abs(y2 - y1);
        int distanciaTotal = Math.max(distanciaX, distanciaY);
        int numVerificacoes = distanciaTotal / (tileSize / 4); // Verifica a cada 1/4 de tile
        
        for (int i = 0; i <= numVerificacoes; i++) {
            float progresso = (float) i / numVerificacoes;
            int checkX = (int) (x1 + (x2 - x1) * progresso);
            int checkY = (int) (y1 + (y2 - y1) * progresso);
            
            // Verifica qual parede está nessa posição
            for (Block wall : walls) {
                if (checkX < wall.x + wall.width &&
                    checkX + width > wall.x &&
                    checkY < wall.y + wall.height &&
                    checkY + height > wall.y) {
                    blocosEncontrados.add(wall); // HashSet não adiciona duplicatas
                }
            }
        }
        
        return blocosEncontrados.size();
    }

    @Override
    public void atualizarImagem() {
        if (direction == 'U') image = imagemCima;
        else if (direction == 'D') image = imagemBaixo;
        else if (direction == 'L') image = imagemEsquerda;
        else if (direction == 'R') image = imagemDireita;
    }

    // Métodos para verificar cooldown (útil para UI)
    public long getCooldownRestante() {
        long tempoAtual = System.currentTimeMillis();
        long tempoPassado = tempoAtual - ultimoDash;
        if (tempoPassado >= cooldownDash) {
            return 0;
        }
        return cooldownDash - tempoPassado;
    }
    
    public boolean dashDisponivel() {
        return System.currentTimeMillis() - ultimoDash >= cooldownDash;
    }
}