import java.awt.Image;
import java.util.HashSet;

// ===== SUBCLASSE: SOLDADO (Personagem padrão) =====
public class Soldado extends Personagem {
    private Image imagemCima, imagemBaixo, imagemEsquerda, imagemDireita;
    
    public Soldado(Image imagemDireita, Image imagemCima, Image imagemBaixo, 
                   Image imagemEsquerda, int x, int y, int width, int height,
                   HashSet<Block> walls, int tileSize) {
        super(imagemDireita, x, y, width, height, walls, tileSize);
        this.imagemCima = imagemCima;
        this.imagemBaixo = imagemBaixo;
        this.imagemEsquerda = imagemEsquerda;
        this.imagemDireita = imagemDireita;
        
        this.velocidade = tileSize/8;
        this.vida = 100;
        this.vidasIniciais = 2;
    }
    
    @Override
    public void mover() {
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
    
    @Override
    public void atualizarImagem() {
        if (direction == 'U') image = imagemCima;
        else if (direction == 'D') image = imagemBaixo;
        else if (direction == 'L') image = imagemEsquerda;
        else if (direction == 'R') image = imagemDireita;
    }
}