package br.com.joaocarloslima;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Jogo {

    private List<Asset> assets = new ArrayList<>();
    private Nave nave;
    private int pontos;
    private int nivel;

    public Jogo() {
        this.nave = new Nave(280, 400, 10, null);
        this.pontos = 0;
        this.nivel = 1;

        this.assets.add(nave);
    }

    public void atirar(int poder) {
        Tiro tiro = nave.atirar(poder);
        assets.add(tiro);
    }

    public void criarMeteoro() {
        Random random = new Random();
        int x = random.nextInt(590);
        int velocidade = random.nextInt(3) + 1;

        Meteoro meteoro = new Meteoro(x, 0, velocidade, Direcao.BAIXO);
        assets.add(meteoro);
    }

    public void pontuar() {
        pontos++;
        if (pontos % 10 == 0 && nivel < 4) {
            nivel++;
        }
    }

    public List<Asset> getAssets() { return assets; }
    public Nave getNave() { return nave; }
    public int getPontos() { return pontos; }
    public int getNivel() { return nivel; }
}