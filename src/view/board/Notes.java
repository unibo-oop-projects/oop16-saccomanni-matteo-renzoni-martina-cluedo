package view.board;

import java.util.HashMap;
import java.util.Map;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import model.cards.Card;
import utilities.Pair;

/**
 * 
 * ,dfbkjsd.
 *
 */
public class Notes {

    /**
     * Magic Number for the dimensions of the different columns or the row of
     * the scene.
     */
    public static final int NUM30 = 30;
    /**
     * Magic Number for the dimensions of the different columns or the row of
     * the scene.
     */
    public static final int NUM40 = 40;

    /**
     * dugshfsnx.
     */
    public void notesImpl() {

        final GridPane pane = new GridPane();
        final ColumnConstraints c1 = new ColumnConstraints();
        c1.setPercentWidth(NUM30);
        final ColumnConstraints c2 = new ColumnConstraints();
        c2.setPercentWidth(NUM40);
        final ColumnConstraints c3 = new ColumnConstraints();
        c3.setPercentWidth(NUM30);

        pane.getColumnConstraints().addAll(c1, c2, c3);
        final Map<Card, Pair<CheckBox, TextField>> selections = new HashMap<Card, Pair<CheckBox, TextField>>();

        Label label;
        int i = 0;
        for (final Card card : Card.getAllCards()) {

            label = (new Label(card.toString()));
            final RowConstraints ri = new RowConstraints();
            ri.setPercentHeight(4);
            pane.getRowConstraints().add(ri);
            pane.add(label, 0, i);

            final CheckBox cb = new CheckBox();
            ri.setPercentHeight(4);
            pane.getRowConstraints().add(ri);
            pane.add(cb, 1, i);

            final TextField tf = new TextField();
            ri.setPercentHeight(4);
            pane.getRowConstraints().add(ri);
            pane.add(tf, 2, i);
            i++;

            selections.put(card, new Pair<CheckBox, TextField>(cb, tf));
        }

        // vanno presi i dati dalle checkbox e dalle textfield e vanno aggiunti
        // al player.

        // Controller.getController().getNotes();
        // in questo metodo il controller le passerà al model.

    }
}
