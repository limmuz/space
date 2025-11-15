package br.com.joaocarloslima;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;

public class PrimaryController {

    @FXML private AnchorPane cena;
    @FXML private Text txtPontos;
    @FXML private Text txtNivel;

    @FXML private ImageView imgNivel;
    @FXML private ImageView imgIcon;
    @FXML private ImageView imgStar;

    private Jogo jogo = new Jogo();
    private Random random = new Random();
    private boolean goLeft = false;
    private boolean goRight = false;

    private Image shieldBronze;
    private Image shieldSilver;
    private Image shieldGold;

    private AnimationTimer gameLoop = new AnimationTimer() {
        @Override
        public void handle(long now) {
            if (goLeft) jogo.getNave().setDirecao(Direcao.ESQUERDA);
            else if (goRight) jogo.getNave().setDirecao(Direcao.DIREITA);
            else jogo.getNave().setDirecao(null);

            if (random.nextInt(100) > 97) jogo.criarMeteoro();

            jogo.getAssets().forEach(asset -> {
                if (asset.getImagem() != null) asset.mover();
            });

            verificarColisoes();
            atualizarTela();
            removerAssetsMortos();
        }
    };

    @FXML
    public void initialize() {
        try {
            String pathBronze = "images/badge/shield_bronze.png";
            String pathSilver = "images/badge/shield_silver.png";
            String pathGold   = "images/badge/shield_gold.png";

            shieldBronze = new Image(App.class.getResource(pathBronze).toString());
            shieldSilver = new Image(App.class.getResource(pathSilver).toString());
            shieldGold   = new Image(App.class.getResource(pathGold).toString());

            imgNivel.setImage(shieldBronze);

        } catch (Exception e) {
            System.err.println("Erro ao carregar escudos: " + e.getMessage());
        }

        if (jogo.getNave().getImagem() != null) {
            cena.getChildren().add(jogo.getNave().getImagem());
        }

        setupControles();
        gameLoop.start();
    }

    private void setupControles() {
        cena.setFocusTraversable(true);
        cena.setOnMouseClicked(e -> cena.requestFocus());

        cena.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case LEFT:  goLeft = true; break;
                case RIGHT: goRight = true; break;
                case SPACE: jogo.atirar(jogo.getNivel()); break;
                default: break;
            }
        });

        cena.setOnKeyReleased(e -> {
            switch (e.getCode()) {
                case LEFT:  goLeft = false; break;
                case RIGHT: goRight = false; break;
                default: break;
            }
        });

        javafx.application.Platform.runLater(() -> cena.requestFocus());
    }

    private void verificarColisoes() {
        List<Asset> assetsParaRemover = new ArrayList<>();

        for (Asset asset : new ArrayList<>(jogo.getAssets())) {
            if (asset instanceof Tiro) {
                Tiro tiro = (Tiro) asset;
                for (Asset outro : new ArrayList<>(jogo.getAssets())) {
                    if (outro instanceof Meteoro) {
                        Meteoro meteoro = (Meteoro) outro;
                        if (tiro.colidiuCom(meteoro)) {
                            meteoro.tomarTiro(tiro);
                            assetsParaRemover.add(tiro);
                            if (meteoro.getPoder() <= 0) {
                                assetsParaRemover.add(meteoro);
                                jogo.pontuar();
                            }
                        }
                    }
                }
            }
            if (asset instanceof Meteoro) {
                if (asset.colidiuCom(jogo.getNave())) {
                    gameLoop.stop();
                    System.out.println("GAME OVER!");
                }
            }
        }
        jogo.getAssets().removeAll(assetsParaRemover);
    }

    private void atualizarTela() {
        for(Asset asset : jogo.getAssets()) {
            if (asset.getImagem() != null && !cena.getChildren().contains(asset.getImagem())) {
                cena.getChildren().add(asset.getImagem());
            }
        }

        cena.getChildren().forEach(node -> {
            jogo.getAssets().stream()
                    .filter(asset -> asset.getImagem() == node)
                    .findFirst()
                    .ifPresent(asset -> {
                        node.setLayoutX(asset.getX());
                        node.setLayoutY(asset.getY());
                    });
        });


        txtPontos.setText(String.valueOf(jogo.getPontos()));
        txtNivel.setText(String.valueOf(jogo.getNivel()));

        int forcaTiro = jogo.getNivel();
        if (forcaTiro == 1) imgNivel.setImage(shieldBronze);
        else if (forcaTiro == 2) imgNivel.setImage(shieldSilver);
        else imgNivel.setImage(shieldGold);
    }

    private void removerAssetsMortos() {
        List<javafx.scene.Node> paraRemover = new ArrayList<>();

        for (javafx.scene.Node node : cena.getChildren()) {
            if (node instanceof ImageView) {
                if (node == imgNivel || node == imgIcon || node == imgStar) {
                    continue;
                }

                boolean assetExiste = jogo.getAssets().stream()
                        .anyMatch(asset -> asset.getImagem() == node);

                if (!assetExiste) {
                    paraRemover.add(node);
                }
            }
        }
        cena.getChildren().removeAll(paraRemover);
    }
}