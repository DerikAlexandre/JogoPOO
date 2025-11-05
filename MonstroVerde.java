import java.awt.Image;
import java.util.HashSet;

public class MonstroVerde extends Inimigo {
    
    public MonstroVerde(Image image, int x, int y, int width, int height,
                        HashSet<Block> walls, int tileSize, int boardWidth, int boardHeight) {
        super(image, x, y, width, height, walls, tileSize, boardWidth, boardHeight);
        
        // Define velocidade MUITO LENTA
        this.velocidade = tileSize / 12;
        
        // IMPORTANTE: Recalcula velocityX e velocityY com a nova velocidade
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
}