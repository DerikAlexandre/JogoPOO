import java.awt.Image;
import java.util.HashSet;

// 🤖 MONSTRO ROBÔ - NORMAL E ALEATÓRIO
public class MonstroRobo extends Inimigo {
    
    public MonstroRobo(Image image, int x, int y, int width, int height,
                       HashSet<Block> walls, int tileSize, int boardWidth, int boardHeight) {
        super(image, x, y, width, height, walls, tileSize, boardWidth, boardHeight);
        
        // Mantém velocidade normal (já definida na classe Inimigo)
        // this.velocidade = tileSize / 4; <- Já vem do super
    }
    
    // NÃO sobrescreve o método mover(), então usa o comportamento aleatório do Inimigo
}