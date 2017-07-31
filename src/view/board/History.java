package view.board;

import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Orientation;
import javafx.scene.control.ListView;
import javafx.scene.layout.StackPane;



public class History extends StackPane {
    
    private ListView<String> listView = new ListView<String>();
    private final  ObservableList<String> items = FXCollections.observableArrayList();

    public History(){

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
        //in teoria funziona
        listView.getItems().add(s);

    }

    /**
     * This method update the history on screen.
     * 
     * @param list
     *            list of string for the history to show on screen.
     */

    public void refreshHistory(final List<String> list) {
        //settare tutta la lista all'inizio del turno.
        //item.setAll(list);

        ObservableList<String> item = FXCollections.observableArrayList(list);
        listView = new ListView<String>(item);
        //listView.setPrefSize(200, 250);
        listView.setItems(item);


        //listView.setEditable(true);

        /*ObservableList<String> items = FXCollections.observableArrayList(list);
        listView.setItems(items);*/

        /*history.setText("");
        final StringBuilder h = new StringBuilder();
        for (final String s : list) {
            h.append(s + "\n");
        }
        history.setText(h.toString());*/
    }

}
