package gui;

import application.Main;
import javafx.fxml.FXML;
import javafx.scene.shape.Circle;

public class CenaController {

    @FXML
    private Circle bolinha;

    private double passo = 10;

    @FXML
    private void moverCima() {
        bolinha.setLayoutY(bolinha.getLayoutY() - passo);
    }

    @FXML
    private void moverBaixo() {
        bolinha.setLayoutY(bolinha.getLayoutY() + passo);
    }

    @FXML
    private void moverEsquerda() {
        bolinha.setLayoutX(bolinha.getLayoutX() - passo);
    }

    @FXML
    private void moverDireita() {
        bolinha.setLayoutX(bolinha.getLayoutX() + passo);
    }

    @FXML
    private void irParaCena1() {
        Main.mudarCena("/gui/Cena1.fxml");
    }

    @FXML
    private void irParaCena2() {
        Main.mudarCena("/gui/Cena2.fxml");
    }

    @FXML
    private void irParaCena3() {
        Main.mudarCena("/gui/Cena3.fxml");
    }

    @FXML
    private void irParaCena4() {
        Main.mudarCena("/gui/Cena4.fxml");
    }

    @FXML
    private void initialize() {
    }
}
