package br.com.joaocarloslima;

import javafx.scene.image.ImageView;

public class Nave extends Asset {

    public Nave(int x, int y, int velocidade, Direcao direcao) {
        super(x, y, velocidade, direcao, 50);

        String path = "images/ships/playerShip1_blue.png";

        try {
            ImageView img = new ImageView(App.class.getResource(path).toString());
            img.setFitWidth(this.getTamanho());
            img.setPreserveRatio(true);
            setImagem(img);
        } catch (Exception e) {
            System.err.println("Erro: Imagem da NAVE não encontrada em: " + path);
        }
    }

    @Override
    public void mover() {
        if (getDirecao() == Direcao.ESQUERDA) {
            setX(getX() - getVelocidade());
        } else if (getDirecao() == Direcao.DIREITA) {
            setX(getX() + getVelocidade());
        }

        if (getX() < 0) {
            setX(0);
        }
        if (getX() > (640 - this.getTamanho())) {
            setX(640 - this.getTamanho());
        }
    }

    public Tiro atirar(int poder) {
        int xTiro = this.getX() + (this.getTamanho() / 2) - 5;

        return new Tiro(
                xTiro,
                this.getY(),
                10,
                Direcao.CIMA,
                poder
        );
    }
}