package view.board;

import java.util.List;

import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
/**
 * Grafical User Interface in javaFx. Game principal scene.
 *
 */
public class BoardScene{

    
    public void start(Stage boardStage) throws Exception {

        /*Image image = new Image("./res/board");
        // new BackgroundSize(width, height, widthAsPercentage, heightAsPercentage, contain, cover)
        BackgroundSize backgroundSize = new BackgroundSize(100, 100, true, true, true, false);
        // new BackgroundImage(image, repeatX, repeatY, position, size)
        BackgroundImage backgroundImage = new BackgroundImage(image, BackgroundRepeat.REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, backgroundSize);
        // new Background(images...)
        Background background = new Background(backgroundImage);*/

        /*con css
         String image = "board.jpg";

        centerPane.setStyle("-fx-background-image: url('" + image + "'); " +
           "-fx-background-position: center center; " +
           "-fx-background-repeat: stretch;");*/

        BorderPane borderPane = new BorderPane();

        BorderPane leftPane = new BorderPane();
        GridPane centerPane = new GridPane();
        BorderPane rightPane = new BorderPane();

        GridPane rightcenterPane = new GridPane();

        Button guess = new Button("GUESS");
        Button accuse = new Button("ACCUSE");
        Button endturn = new Button("END TURN");
        Button giveup = new Button("GIVE UP");

        rightcenterPane.add(guess, 0, 0);
        rightcenterPane.add(accuse, 0, 1);
        rightcenterPane.add(endturn, 0, 2);
        rightcenterPane.add(giveup, 0, 3); 

        centerPane.add(new Label("center -> GridPane -> TABELLONE"), 0, 0);

        leftPane.setTop(new Label("left -> top -> TACQUINO"));
        leftPane.setBottom(new Label("left -> bottom -> HISTORY"));

        rightPane.setTop(new Label("right -> top -> AVATAR"));
        rightPane.setCenter(rightcenterPane);
        rightPane.setBottom(new Label("right -> bottom -> CARTE"));

        borderPane.setLeft(leftPane);
        borderPane.setCenter(centerPane);
        borderPane.setRight(rightPane);

        Scene scene = new Scene(borderPane);

        boardStage.setScene(scene);

        boardStage.setFullScreen(true);
        boardStage.show();
    }

    public static Parent createScene(List<Object> l) {
        // TODO Auto-generated method stub
        return null;
    }
}
