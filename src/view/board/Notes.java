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
public class Notes extends GridPane {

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
//controlla private
    private final Map<Card, Pair<CheckBox, TextField>> selections;

    /**
     * dugshfsnx.
     */
    public Notes() {

        final ColumnConstraints c1 = new ColumnConstraints();
        c1.setPercentWidth(NUM30);
        final ColumnConstraints c2 = new ColumnConstraints();
        c2.setPercentWidth(NUM40);
        final ColumnConstraints c3 = new ColumnConstraints();
        c3.setPercentWidth(NUM30);

        this.getColumnConstraints().addAll(c1, c2, c3);
        selections = new HashMap<Card, Pair<CheckBox, TextField>>();

        Label label;
        int i = 0;
        for (final Card card : Card.getAllCards()) {

            label = (new Label(card.toString()));
            final RowConstraints ri = new RowConstraints();
            ri.setPercentHeight(4);
            this.getRowConstraints().add(ri);
            this.add(label, 0, i);

            final CheckBox cb = new CheckBox();
            ri.setPercentHeight(4);
            this.getRowConstraints().add(ri);
            this.add(cb, 1, i);

            final TextField tf = new TextField();
            ri.setPercentHeight(4);
            this.getRowConstraints().add(ri);
            this.add(tf, 2, i);
            i++;

            selections.put(card, new Pair<CheckBox, TextField>(cb, tf));
        }

    }
    /**
     * Set notes when a player in the turn before writed something.
     * @param n
     *          notes aved before.
     */
    public void setNotes(final Map<Card, Pair<Boolean, String>> n) {

        for (final Card c : selections.keySet()) {
            if (!n.isEmpty()) {
                selections.get(c).getX().setSelected(n.get(c).getX());

                selections.get(c).getY().setText(n.get(c).getY());

            } else {
                selections.get(c).getX().setSelected(false);

                selections.get(c).getY().setText("");

            }
        }

    }
    /**
     * Get notes from the view.
     * @return the new map with data.
     */
    public Map<Card, Pair<Boolean, String>> getNotes() {
        final Map<Card, Pair<Boolean, String>> newMap = new HashMap<>();
        for (final Card c : selections.keySet()) {
            newMap.put(c, new Pair<>(selections.get(c).getX().isSelected(), selections.get(c).getY().getText()));
        }
        return newMap;

    }
}
