package view.dialogs;

import java.awt.Toolkit;

/**
 * Interface of Dialog windows.
 *
 */
public interface Dialog {

    /**
     * Stage width dimension.
     */
    int S_WIDTH = 430;
    /**
     * Stage height dimension.
     */
    int S_HEIGHT = 90;
    /**
     * Stage width dimension.
     */
    int S_WIDTH2 = 500;
    /**
     * Stage height dimension.
     */
    int S_HEIGHT2 = 200;
    /**
     * 
     * Screen Percentage dedicated for each columns.
     */
    int COL_W = 33;
    /**
     * Padding between elements.
     */
    int PADDING = 20;
    /**
     * 
     */
    int COMBO_W = 150;
    /**
     * Screen height dimension.
     */
    double SCREEN_H = Toolkit.getDefaultToolkit().getScreenSize().getHeight();
    /**
     * Screen width dimension.
     */
    double SCREEN_W = Toolkit.getDefaultToolkit().getScreenSize().getWidth();
    /**
     * Heigth for images.
     */
    double IMG_H = SCREEN_H * 0.2;
    /**
     * Stage height dimension.
     */
    double STAGE_H = SCREEN_H * 0.4;

    /**
     * 
     */
    int NUM40 = 40;
    /**
     * 
     */
    int NUM60 = 60;

}
