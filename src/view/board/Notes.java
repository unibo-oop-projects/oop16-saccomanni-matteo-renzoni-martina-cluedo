package view.board;

import java.util.HashMap;
import java.util.Map;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import model.cards.Card;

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
    public static final int NUM50 = 50;
    private static Map<Card, CheckBox> selections = new HashMap<Card, CheckBox>();

    /**
     * dugshfsnx.
     */
    public Notes() {

        final ColumnConstraints c1 = new ColumnConstraints();
        c1.setPercentWidth(NUM50);
        final ColumnConstraints c2 = new ColumnConstraints();
        c2.setPercentWidth(NUM50);

        this.getColumnConstraints().addAll(c1, c2);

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
            i++;
            selections.put(card, cb);
        }

    }

    /**
     * Set notes when a player in the turn before writed something.
     * 
     * @param n
     *            notes aved before.
     */
    public void setNotes(final Map<Card, Boolean> n) {

        for (final Card c : selections.keySet()) {
            if (!n.isEmpty()) {
                selections.get(c).setSelected(n.get(c));
            } else {
                selections.get(c).setSelected(false);
            }
        }

    }

    /**
     * Get notes from the view.
     * 
     * @return the new map with data.
     */
    public static Map<Card, Boolean> getNotes() {
        final Map<Card, Boolean> newMap = new HashMap<>();
        for (final Card c : selections.keySet()) {
            newMap.put(c, selections.get(c).isSelected());
        }
        return newMap;

    }
}
