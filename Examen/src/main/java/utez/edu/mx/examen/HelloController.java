package utez.edu.mx.examen;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.shape.Circle;


public class HelloController {
    @FXML
    private Label lblNumero1;
    @FXML
    private Label LblNumero2;
    @FXML
    private TextField txtNumero1;
    @FXML
    private TextField txtNumero2;
    @FXML
    private TextField txtArea;
    @FXML
    private Object Circulo;
    @FXML
    private Object Rectangulo;
    @FXML
    private Object Cuadrado;

    @FXML
    protected void onCirculoClick() {
        double Area;
        if(txtNumero1.equals("o") ||LblNumero2.equals("o")) {
            txtArea.setText("no se aceptan ceros");
            return;

        }




    }
    @FXML
    protected void onRectanguloClick() {
        double numero1 = 0;
        double numero2 = 0;






    }
    @FXML
    protected void onCuadradoClick() {
        double txtnumero1= 0;
        if (lblNumero1.equals("0")||LblNumero2.equals("0")){



    }

}





    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
