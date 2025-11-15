package br.com.joaocarloslima;

import javafx.scene.image.ImageView;

public abstract class Asset {
    private int x;
    private int y;
    private ImageView imagem;
    private int velocidade;
    private Direcao direcao;
    private int tamanho;

    public Asset(int x, int y, int velocidade, Direcao direcao, int tamanho) {
        this.x = x;
        this.y = y;
        this.velocidade = velocidade;
        this.direcao = direcao;
        this.tamanho = tamanho;
    }

    public abstract void mover();

    public boolean colidiuCom(Asset asset) {
        return x < asset.getX() + asset.getTamanho() &&
                x + this.getTamanho() > asset.getX() &&
                y < asset.getY() + asset.getTamanho() &&
                y + this.getTamanho() > asset.getY();
    }

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }

    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    public ImageView getImagem() { return imagem; }
    public void setImagem(ImageView imagem) { this.imagem = imagem; }

    public int getVelocidade() { return velocidade; }
    public void setVelocidade(int velocidade) { this.velocidade = velocidade; }

    public Direcao getDirecao() { return direcao; }
    public void setDirecao(Direcao direcao) { this.direcao = direcao; }

    public int getTamanho() { return tamanho; }
    public void setTamanho(int tamanho) { this.tamanho = tamanho; }
}