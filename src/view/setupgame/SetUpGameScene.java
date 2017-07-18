package view.setupgame;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
/**
 * Scene to start a new game where you can choose the Players characteristics.
 * 
 */
public class SetUpGameScene{

    public void start(Stage setUpGameStage) throws Exception {

        GridPane selectedCharacterPane = new GridPane();
        selectedCharacterPane.setAlignment(Pos.CENTER);

        selectedCharacterPane.setHgap(450); //SPAZIO orizzontale
        selectedCharacterPane.setVgap(90); //SPAZIO verticale

        //si può fare un metodo che li generi? al posto del copia incolla? FACTORY pattern??
        //SLIDE 62 PATTERN(20) (a 65 UML)

        //i personaggi si posso prendere dalle enums?? sarebbe carino.. se se ne dovesse aggiungere uno si cambierebbe solo nelle enum....
        // anche l'immagine dovrebbe essere associata alle enum.. creando un enum che la implementa e la @Ovveride???

        //3 colonne, 6 righe.

        selectedCharacterPane.add(new Label("P1"), 0, 0); //immagini
        selectedCharacterPane.add(new Label("P2"), 0, 1);
        selectedCharacterPane.add(new Label("P3"), 0, 2);
        selectedCharacterPane.add(new Label("P4"), 0, 3); 
        selectedCharacterPane.add(new Label("P5"), 0, 4);
        selectedCharacterPane.add(new Label("P6"), 0, 5);

        /*ObservableList<String> options2 = FXCollections.observableArrayList("YES", "NO");
            final ComboBox<String> comboBox2 = new ComboBox<String>(options2);*/

        selectedCharacterPane.add(new Label("YES/NO"), 1, 0); //menù a tendina
        selectedCharacterPane.add(new Label("YES/NO"), 1, 1);
        selectedCharacterPane.add(new Label("YES/NO"), 1, 2);
        selectedCharacterPane.add(new Label("YES/NO"), 1, 3); 
        selectedCharacterPane.add(new Label("YES/NO"), 1, 4);
        selectedCharacterPane.add(new Label("YES/NO"), 1, 5);

        selectedCharacterPane.add(new Label("AI/HUMAN"), 2, 0);
        selectedCharacterPane.add(new Label("AI/HUMAN"), 2, 1);
        selectedCharacterPane.add(new Label("AI/HUMAN"), 2, 2);
        selectedCharacterPane.add(new Label("AI/HUMAN"), 2, 3); 
        selectedCharacterPane.add(new Label("AI/HUMAN"), 2, 4);
        selectedCharacterPane.add(new Label("AI/HUMAN"), 2, 5);

        Scene scene = new Scene(selectedCharacterPane);
        setUpGameStage.setScene(scene);

        setUpGameStage.setFullScreen(true); 
        setUpGameStage.show();
    }

    public static Parent createScene() {
        // TODO Auto-generated method stub
        return null;
    }
}