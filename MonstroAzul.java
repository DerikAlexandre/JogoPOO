import java.awt.Image;
import java.util.HashSet;

public class MonstroAzul extends Inimigo {

    public MonstroAzul(Image image, int x, int y, int width, int height,
            HashSet<Block> walls, int tileSize, int boardWidth, int boardHeight) {
        super(image, x, y, width, height, walls, tileSize, boardWidth, boardHeight);

        this.velocidade = tileSize / 4;

        // Atualiza as velocidades de movimento
        updateVelocity();
    }

    // NÃO sobrescreve o método mover(), então usa o comportamento aleatório do
    // Inimigo
}