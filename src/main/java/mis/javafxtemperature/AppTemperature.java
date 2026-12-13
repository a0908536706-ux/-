/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package mis.javafxtemperature;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 *
 * @author Rou
 */
public class AppTemperature extends Application {

    private Temperature temperature = new Temperature();

    @Override
    public void start(Stage stage) {
        GridPane grid = new GridPane();
        grid.setId("mainGrid");
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);
        Label cLabel = new Label("攝氏溫度:");
        cLabel.getStyleClass().add("label-default");
        TextField cField = new TextField();
        cField.getStyleClass().add("text-field-default");
        Button cvsButton = new Button("Temperature conversion");
        cvsButton.setId("cvsButton");
        Label resultLabel = new Label();
        resultLabel.setId("resultLabel");
        Text title = new Text("Temperature 轉換器");
        title.setId("titleText");
        grid.add(title, 0, 0, 2, 1);
        grid.add(cLabel, 0, 2);
        grid.add(cField, 1, 2);
        grid.add(cvsButton, 1, 4);
        grid.add(resultLabel, 1, 3);
       
        cvsButton.setOnAction(e -> {
            resultLabel.getStyleClass().removeAll("result-normal", "result-error");
            try {
             
                int c = Integer.parseInt(cField.getText());
                resultLabel.getStyleClass().add("result-normal");
                temperature.setc(c);
             
                resultLabel.setText(String.format("%.1f°F，%s", temperature.getTemperature(), temperature.feel()));
        
                temperature.info();
            } catch (NumberFormatException ex) {
                resultLabel.setText("請輸入整數！");
                resultLabel.getStyleClass().add("result-error"); 
            }
            

        });
        Image image = new Image(getClass().getResource("/images/temperature.jpeg").toExternalForm());
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(300);
        imageView.setFitHeight(200);
      
        grid.add(imageView, 0, 7, 2, 1);
        
        Scene scene = new Scene(grid, 350, 440);
        scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());

        stage.setTitle("JavaFX Temperature 轉換器");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

}
