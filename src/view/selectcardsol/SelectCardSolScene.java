package view.selectcardsol;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
/**
 * Scene where you can try to guess or accuse selecting the three cards.
 * 
 */
public class SelectCardSolScene extends Application {

    @Override
    public void start(Stage selectcardStage) throws Exception {

        BorderPane borderPane = new BorderPane();

        BorderPane bottomPane = new BorderPane();

        Button addchar = new Button("ADD CHARACTER CARD");
        Button addwep = new Button("ADD WEAPON CARD");
        Button addroom = new Button("ADD ROOM CARD");
        Button back = new Button("BACK"); //se questa finestra si apre sopra il gioco, basta far chiudere la finestra senza dare la conferma e torna al tabellone.
        Button goahead = new Button("GO AHEAD");

        Text t = new Text("Choose the solution you want to try!!");
        t.setFont(Font.font("Calibri", FontWeight.NORMAL, 25));

        borderPane.setTop(t);
        borderPane.setLeft(addchar);
        borderPane.setCenter(addwep);
        borderPane.setRight(addroom);

        borderPane.setBottom(bottomPane);

        bottomPane.setLeft(back);
        bottomPane.setRight(goahead);

        Scene scene = new Scene(borderPane);
        selectcardStage.setScene(scene);

        selectcardStage.setFullScreen(true); 
        selectcardStage.show();

    }

}
