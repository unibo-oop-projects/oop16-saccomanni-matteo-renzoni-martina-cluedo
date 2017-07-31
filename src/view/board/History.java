package view.board;

import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Orientation;
import javafx.scene.control.ListView;
import javafx.scene.layout.StackPane;

/**
 * Class to update and refresh history of the players.
 *
 */
public class History extends StackPane {

    private ListView<String> listView = new ListView<String>();
    private final ObservableList<String> items = FXCollections.observableArrayList();

    /**
     * Constructor.
     */
    public History() {
        listView.setOrientation(Orientation.VERTICAL);
        this.getChildren().add(listView);
    }

    /**
     * This method add a piece of history on screen.
     * 
     * @param s
     *            string which contains the piece of history to add on screen.
     */
    public void addHistory(final String s) {
        listView.getItems().add(s);

    }

    /**
     * This method update the history on screen.
     * 
     * @param list
     *            list of string for the history to show on screen.
     */

    public void refreshHistory(final List<String> list) {
        items.setAll(list);
        // aggiorna la storia, ma poi lascia a tutti la stessa.
    }

}
