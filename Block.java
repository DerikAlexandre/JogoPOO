import java.awt.Image;

public class Block implements Coletavel {
    public int x, y, width, height;
    public Image image;
    public String tipo;
    private int valor;

    public Block(Image image, int x, int y, int width, int height) {
        this.image = image;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.tipo = "";
        this.valor = 0;
    }

    public Block(Image image, int x, int y, int width, int height, String tipo) {
        this.image = image;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.tipo = tipo;
        this.valor = calcularValorPorTipo(tipo); // Define o valor baseado no tipo
    }

    private int calcularValorPorTipo(String tipo) {
        switch (tipo) {

            case "ouro":
                return 100;
            case "diamante":
                return 200;
            case "dinheiro":
                return 50;
            case "trofeu":
                return 300;
            case "bau":
                return 250;
            case "colar":
                return 150;

            case "pocao":
                return 100;
            case "pergaminho":
                return 200;
            case "cristal":
                return 150;
            case "chave":
                return 300;
            case "grimorio":
                return 250;
            case "espada":
                return 300;

            default:
                return 100; // Valor padrão
        }
    }

    // interface Coletavel
    @Override
    public int getValor() {
        return this.valor;
    }

    @Override
    public String getTipo() {
        return this.tipo;
    }
}