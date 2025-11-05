import java.awt.Image;
import java.util.HashSet;

// ===== SUBCLASSE: GUERREIRO (Mais lento mas mais resistente) =====
public class Guerreiro extends Personagem {
    private Image imagemCima, imagemBaixo, imagemEsquerda, imagemDireita;
    
    public Guerreiro(Image imagemDireita, Image imagemCima, Image imagemBaixo, 
                     Image imagemEsquerda, int x, int y, int width, int height,
                     HashSet<Block> walls, int tileSize) {
        super(imagemDireita, x, y, width, height, walls, tileSize);
        this.imagemCima = imagemCima;
        this.imagemBaixo = imagemBaixo;
        this.imagemEsquerda = imagemEsquerda;
        this.imagemDireita = imagemDireita;
        
        this.velocidade = tileSize/12;
        this.vida = 150;
        this.vidasIniciais = 3;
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