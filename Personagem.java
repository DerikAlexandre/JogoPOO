import java.awt.Image;
import java.util.HashSet;

// ===== CLASSE MÃE: PERSONAGEM =====
public abstract class Personagem implements Atacavel {
    protected int x;
    protected int y;
    protected int width;
    protected int height;
    protected Image image;

    protected int startX;
    protected int startY;
    protected char direction = 'U';
    protected int velocityX = 0;
    protected int velocityY = 0;

    protected int vida;
    protected int velocidade;
    protected int vidasIniciais;
    protected int vidasRestantes;

    // Referências necessárias do jogo
    protected HashSet<Block> walls;
    protected int tileSize;

    public Personagem(Image image, int x, int y, int width, int height,
            HashSet<Block> walls, int tileSize) {
        this.image = image;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.startX = x;
        this.startY = y;
        this.vida = 100;
        this.velocidade = tileSize / 8;
        this.vidasIniciais = 3;
        this.vidasRestantes = this.vidasIniciais;
        this.walls = walls;
        this.tileSize = tileSize;
    }

    public abstract void mover();

    public abstract void atualizarImagem();

    public void updateDirection(char direction) {
        char prevDirection = this.direction;
        this.direction = direction;
        updateVelocity();
        this.x += this.velocityX;
        this.y += this.velocityY;

        for (Block wall : walls) {
            if (collision(this, wall)) {
                this.x -= this.velocityX;
                this.y -= this.velocityY;
                this.direction = prevDirection;
                updateVelocity();
            }
        }
    }

    public void updateVelocity() {
        if (this.direction == 'U') {
            this.velocityX = 0;
            this.velocityY = -velocidade;
        } else if (this.direction == 'D') {
            this.velocityX = 0;
            this.velocityY = velocidade;
        } else if (this.direction == 'L') {
            this.velocityX = -velocidade;
            this.velocityY = 0;
        } else if (this.direction == 'R') {
            this.velocityX = velocidade;
            this.velocityY = 0;
        }
    }

    public void reset() {
        this.x = this.startX;
        this.y = this.startY;
        this.velocityX = 0;
        this.velocityY = 0;
    }

    protected boolean collision(Personagem a, Block b) {
        return a.x < b.x + b.width &&
                a.x + a.width > b.x &&
                a.y < b.y + b.height &&
                a.y + a.height > b.y;
    }

    public boolean collision(Personagem outro) {
        return this.x < outro.x + outro.width &&
                this.x + this.width > outro.x &&
                this.y < outro.y + outro.height &&
                this.y + this.height > outro.y;
    }

    public int getVida() {
        return vida;
    }

    public int getVidasIniciais() {
        return vidasIniciais;
    }

    public void setVelocidade(int velocidade) {
        this.velocidade = velocidade;
    }

    // ========== IMPLEMENTAÇÃO DA INTERFACE ATACAVEL ==========
    @Override
    public void receberAtaque() {
        System.out.println(this.getClass().getSimpleName() + " foi atacado!");
    }

    @Override
    public int getVidasRestantes() {
        return this.vidasRestantes;
    }

    @Override
    public boolean estaVivo() {
        return this.vidasRestantes > 0;
    }
}