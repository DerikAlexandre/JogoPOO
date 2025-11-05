import java.awt.Image;

// ===== CLASSE BLOCK (para paredes e tesouros) =====
public class Block {
    public int x, y, width, height;
    public Image image;
    public String tipo;

    public Block(Image image, int x, int y, int width, int height) {
        this.image = image;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.tipo = "";
    }
    
    public Block(Image image, int x, int y, int width, int height, String tipo) {
        this.image = image;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.tipo = tipo;
    }
}