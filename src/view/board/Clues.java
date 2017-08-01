package view.board;

import java.util.HashMap;
import java.util.Map;

import javafx.geometry.Pos;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import model.cards.Card;

/**
 * 
 */
public class Clues extends GridPane {

    /**
     * Magic Number for the dimensions of the different columns or the row of
     * the scene.
     */
    public static final int NUM50 = 50;
    private static Map<Card, CheckBox> selections = new HashMap<Card, CheckBox>();

    /**
     * @param height
     *            the height of the pane
     */
    public Clues(final double height) {
        this.setAlignment(Pos.CENTER);
        this.setHgap(NUM50);
        this.setMinHeight(height);
        this.setMaxHeight(height);
        int i = 0;
        for (final Card card : Card.getAllCards()) {
            final Label label = (new Label(card.toString()));
            this.add(label, 0, i);
            final CheckBox cb = new CheckBox();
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