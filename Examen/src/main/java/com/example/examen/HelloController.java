package com.example.examen;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

public class HelloController {
    @FXML
    private Circle circulo;
    @FXML
    private Rectangle rectangulo;
    @FXML
    private Rectangle cuadrado;
    @FXML
    private TextField txtnum1;
    @FXML
    private TextField txtnum2;
    @FXML
    private Label lblres;
    int figura;

    @FXML
    protected void mostrarCirculo() {
        circulo.setVisible(true);
        rectangulo.setVisible(false);
        cuadrado.setVisible(false);
        figura = 1;
    }
    @FXML
    protected void mostrarRectangulo() {
        circulo.setVisible(false);
        rectangulo.setVisible(true);
        cuadrado.setVisible(false);
        figura = 2;
    }
    @FXML
    protected void mostrarCuadrado() {
        circulo.setVisible(false);
        rectangulo.setVisible(false);
        cuadrado.setVisible(true);
        figura = 3;
    }
    @FXML
    protected void calcular() {
        double area = 0;
        if(txtnum1 == null || txtnum2 == null){
            lblres.setText("ERROR. DATOS INVALIDOS");
            return;
        }
        double num1 = Double.parseDouble(txtnum1.getText());
        double num2 = Double.parseDouble(txtnum2.getText());
        if(figura == 3){
            area = num1*num1;
            lblres.setText("RESULTADO:"+area);
        }else{
            if(num1 == 0 || num2 == 0){
                lblres.setText("ERROR. DATOS INVALIDOS");
                return;
            }
            switch(figura){
                case 1:
                    area = 3.1416 * num1*num1;
                    break;
                case 2:
                    area = num1*num2;
                    break;
            }
            lblres.setText("RESULTADO:"+area);
        }

    }
}
