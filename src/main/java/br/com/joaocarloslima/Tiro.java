package br.com.joaocarloslima;

import javafx.scene.image.ImageView;

public class Tiro extends Asset {
    private int poder;

    public Tiro(int x, int y, int velocidade, Direcao direcao, int poder) {
        super(x, y, velocidade, direcao, 10);
        this.poder = poder;

        String path = "images/laser/laser" + poder + ".png";

        try {
            ImageView img = new ImageView(App.class.getResource(path).toString());
            img.setFitWidth(this.getTamanho());
            img.setPreserveRatio(true);
            setImagem(img);
        } catch (Exception e) {
            System.err.println("Erro: Imagem do TIRO não encontrada em: " + path);
        }
    }

    @Override
    public void mover() {
        setY(getY() - getVelocidade());
    }

    public int getPoder() {
        return poder;
    }
}