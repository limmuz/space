package br.com.joaocarloslima;

import java.util.Random;
import javafx.scene.image.ImageView;

public class Meteoro extends Asset {
    private int tamanho; // Tamanho lógico (1-8)
    private int poder;

    public Meteoro(int x, int y, int velocidade, Direcao direcao) {

        super(x, y, velocidade, direcao, 0);

        this.tamanho = new Random().nextInt(8) + 1;
        this.poder = this.tamanho;

        int tamanhoHitbox = 20 + (this.tamanho * 10);


        this.setTamanho(tamanhoHitbox);

        String path = "images/meteoro/meteoro" + this.tamanho + ".png";

        try {
            ImageView img = new ImageView(App.class.getResource(path).toString());

            img.setFitWidth(tamanhoHitbox);
            img.setPreserveRatio(true);
            setImagem(img);
        } catch (Exception e) {
            System.err.println("Erro: Imagem do METEORO " + this.tamanho + " não encontrada em: " + path);
        }
    }

    @Override
    public void mover() {
        setY(getY() + getVelocidade());
    }

    public void tomarTiro(Tiro tiro) {
        this.poder -= tiro.getPoder();
    }

    public int getPoder() {
        return poder;
    }
}