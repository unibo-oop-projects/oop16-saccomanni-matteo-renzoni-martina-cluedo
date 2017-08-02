package view.drawwindow;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Side;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import utilities.enumerations.IconType;

/**
 * Class to open window information during the game.
 */
public final class Notification {
    /**
     * Magic number for the dimension of the stage of the dialog box (width
     * dim).
     */
    private static final int NUM500 = 500;
    /**
     * Magic number for the dimension of the stage of the dialog box (height
     * dim).
     */
    private static final int NUM200 = 200;
    /**
     * Magic number for the dimension of row or column in percent for the grid
     * pane.
     */
    private static final int NUM33 = 33;
    /**
     * Magic number for the dimension of row or column in percent for the grid
     * pane.
     */
    private static final int NUM40 = 40;
    /**
     * Magic number for the dimension of row or column in percent for the grid
     * pane.
     */
    private static final int NUM60 = 60;

    private static final double PERCENT20 = 0.2;

    /**
     * Constructor.
     */
    private Notification() {

    }

    /**
     * Draw notification of an information.
     * 
     * @param stage
     *            stage over the notification appear.
     * @param content
     *            notification background.
     * @param icon
     *            notification icon.
     */
    public static void drawNotification(final Stage stage, final String content, final IconType icon) {

        final GridPane homePane = new GridPane();
        homePane.setAlignment(Pos.CENTER);
        homePane.setMinSize(NUM500, NUM200);
        homePane.setPadding(new Insets(10, 10, 10, 10));
        final Button ok = new Button("OK");
        final Label label = new Label(content);

        homePane.add(label, 0, 0);
        homePane.add(ok, 0, 1);

        final Stage dialog = new Stage();
        dialog.initStyle(StageStyle.UNDECORATED);

        final BackgroundPosition pos = new BackgroundPosition(Side.LEFT, 0, false, Side.TOP, 0, false);
        final BackgroundSize size = new BackgroundSize(10, 10, false, false, false, false);

        homePane.setBackground(new Background(new BackgroundImage(new Image(icon.getBackgound()),
                BackgroundRepeat.REPEAT, BackgroundRepeat.REPEAT, pos, size)));

        final ImageView imageIcon = new ImageView(icon.getIconPath());
        imageIcon.setFitHeight(100);
        imageIcon.setPreserveRatio(true);
        homePane.add(imageIcon, 1, 0);

        final Scene scene = new Scene(homePane);
        dialog.initOwner(stage);
        dialog.setResizable(false);
        dialog.setScene(scene);
        dialog.initModality(Modality.APPLICATION_MODAL);
        ok.setOnAction(e -> {
            dialog.close();
        });

        dialog.centerOnScreen();
        dialog.showAndWait();
    }

    /**
     * Dialog which create the body to upload the game.
     * 
     * @param l
     *            list of game saved.
     */

    /*
     * public static void drawUploadDialog(final List<?> l) { final BorderPane
     * pane = new BorderPane(); final ComboBox<String> comboBox = new
     * ComboBox<String>();
     * 
     * pane.setCenter(comboBox); for (final Object l2 : l) {
     * comboBox.getItems().add((String) l2); } comboBox.setValue("");
     * 
     * final List<ComboBox<String>> input = new ArrayList<>();
     * input.add(comboBox); drawDialog("upload", pane, input);
     * 
     * }
     */

    /**
     * Dialog which create the body to show the combo box and the card to guess
     * or accuse.
     * 
     * @param type
     *            type of the dialog box.
     */
<<<<<<< HEAD
/*<<<<<<< HEAD
    public static void drawDialogType(final String type) {
        String typeCopy = type;
        if (typeCopy.equals("close")) {
            drawDialog(typeCopy, new Pane(), new ArrayList<Object>());
        } else {

            final GridPane pane = new GridPane();
            pane.setAlignment(Pos.CENTER);

            final ColumnConstraints c1 = new ColumnConstraints();
            c1.setPercentWidth(NUM33);
            final ColumnConstraints c2 = new ColumnConstraints();
            c2.setPercentWidth(NUM33);
            final ColumnConstraints c3 = new ColumnConstraints();
            c3.setPercentWidth(NUM33);
            pane.getColumnConstraints().addAll(c1, c2, c3);
            final RowConstraints r1 = new RowConstraints();
            r1.setPercentHeight(NUM40);
            final RowConstraints r2 = new RowConstraints();
            r2.setPercentHeight(NUM60);
            pane.getRowConstraints().addAll(r1, r2);
            final ComboBox<Card> comboBoxRoom = new ComboBox<>();
            if (typeCopy.equals("choose")) {
                // final ComboBox<Card> comboBoxRoom = new ComboBox<>();

                for (final RoomCard room : RoomCard.getRoomCards()) {
                    comboBoxRoom.getItems().add(room);
                }

                comboBoxRoom.setValue(RoomCard.BILLIARDS);
                comboBoxRoom.getValue();
            }
            if (typeCopy.toLowerCase(new Locale("en")).contains("guess")
                    || (typeCopy.toLowerCase(new Locale("en")).contains("accuse"))) {
                final String[] res = (typeCopy.split("#"));
                typeCopy = res[0];
                comboBoxRoom.setValue(RoomCard.getCardFromString(res[1]));
                comboBoxRoom.getValue();
            }
            final ImageView ivroo = new ImageView(new Image(
                    MenuScene.class.getResourceAsStream(((RoomCard) comboBoxRoom.getValue()).getImagePath())));
            // null pointer exception ^^
            ivroo.setPreserveRatio(true);
            ivroo.setFitHeight(100);

            comboBoxRoom.getSelectionModel().selectedItemProperty()
                    .addListener((ObservableValue<? extends Card> arg0, Card arg1, Card arg2) -> {
                        ivroo.setImage(
                                new Image(MenuScene.class.getResourceAsStream(((RoomCard) arg2).getImagePath())));

                    });

            final List<ComboBox<Card>> input = new ArrayList<>();

            input.add(comboBoxRoom);

            if (!typeCopy.equals("choose")) {
                final ComboBox<Card> comboBoxChar = new ComboBox<>();
                final ComboBox<Card> comboBoxWea = new ComboBox<>();

                for (final CharacterCard pers : CharacterCard.getCharacterCards()) {
                    comboBoxChar.getItems().add(pers);
                }
                for (final WeaponCard wea : WeaponCard.getWeaponCards()) {
                    comboBoxWea.getItems().add(wea);
                }

                comboBoxChar.setValue(CharacterCard.SCARLETT);
                comboBoxWea.setValue(WeaponCard.REVOLVER);
                comboBoxChar.getValue();
                comboBoxWea.getValue();

                final ImageView ivcha = new ImageView(new Image(
                        MenuScene.class.getResourceAsStream(((CharacterCard) comboBoxChar.getValue()).getImagePath())));
                ivcha.setPreserveRatio(true);
                ivcha.setFitHeight(100);
                GridPane.setHalignment(ivcha, HPos.CENTER);

                final ImageView ivwea = new ImageView(new Image(
                        MenuScene.class.getResourceAsStream(((WeaponCard) comboBoxWea.getValue()).getImagePath())));
                ivwea.setPreserveRatio(true);
                ivwea.setFitHeight(100);
                GridPane.setHalignment(ivwea, HPos.CENTER);

                comboBoxChar.getSelectionModel().selectedItemProperty()
                        .addListener((ObservableValue<? extends Card> arg0, Card arg1, Card arg2) -> {
                            ivcha.setImage(new Image(
                                    MenuScene.class.getResourceAsStream(((CharacterCard) arg2).getImagePath())));

                        });
                comboBoxWea.getSelectionModel().selectedItemProperty()
                        .addListener((ObservableValue<? extends Card> arg0, Card arg1, Card arg2) -> {
                            ivwea.setImage(
                                    new Image(MenuScene.class.getResourceAsStream(((WeaponCard) arg2).getImagePath())));

                        });

                pane.add(comboBoxChar, 0, 0);
                pane.add(ivcha, 0, 1);
                pane.add(comboBoxWea, 1, 0);
                pane.add(ivwea, 1, 1);
                input.add(comboBoxChar);
                input.add(comboBoxWea);
            }

            pane.add(comboBoxRoom, 2, 0);
            pane.add(ivroo, 2, 1);

            drawDialog(typeCopy, pane, input);
        }
    }
=======
    
     public static void drawDialogType(String type) { if
     (type.equals("close")) { drawDialog(type, new Pane(), new
      ArrayList<Object>()); } else {
      
      final GridPane pane = new GridPane(); pane.setAlignment(Pos.CENTER);
     
      final ColumnConstraints c1 = new ColumnConstraints();
      c1.setPercentWidth(NUM33); final ColumnConstraints c2 = new
      ColumnConstraints(); c2.setPercentWidth(NUM33); final ColumnConstraints
      c3 = new ColumnConstraints(); c3.setPercentWidth(NUM33);
      pane.getColumnConstraints().addAll(c1, c2, c3); final RowConstraints r1 =
      new RowConstraints(); r1.setPercentHeight(NUM40); final RowConstraints r2
      = new RowConstraints(); r2.setPercentHeight(NUM60);
      pane.getRowConstraints().addAll(r1, r2); final ComboBox<Card>
      comboBoxRoom = new ComboBox<>(); if (type.equals("choose")) { // final
      ComboBox<Card> comboBoxRoom = new ComboBox<>();
     
     for (final RoomCard room : RoomCard.getRoomCards()) {
     comboBoxRoom.getItems().add(room); }
      
      comboBoxRoom.setValue(RoomCard.BILLIARDS); comboBoxRoom.getValue(); }
      //System.out.println("\ntype ? " + type); if
     (type.toLowerCase().contains("guess") ||
      (type.toLowerCase().contains("accuse"))) { String[] res =
      (type.split("#")); type = res[0];
     comboBoxRoom.setValue(RoomCard.getCardFromString(res[1]));
     comboBoxRoom.getValue(); } final ImageView ivroo = new ImageView(new
      Image( MenuScene.class.getResourceAsStream(((RoomCard)
      comboBoxRoom.getValue()).getImagePath()))); ivroo.setPreserveRatio(true);
      ivroo.setFitHeight(100);
      
      comboBoxRoom.getSelectionModel().selectedItemProperty()
      .addListener((ObservableValue<? extends Card> arg0, Card arg1, Card arg2)
      -> { ivroo.setImage( new
      Image(MenuScene.class.getResourceAsStream(((RoomCard)
      arg2).getImagePath())));
     
      });
      
      final List<ComboBox<Card>> input = new ArrayList<>();
      
      input.add(comboBoxRoom);
      
      if (!type.equals("choose")) { final ComboBox<Card> comboBoxChar = new
      ComboBox<>(); final ComboBox<Card> comboBoxWea = new ComboBox<>();
      
      for (final CharacterCard pers : CharacterCard.getCharacterCards()) {
      comboBoxChar.getItems().add(pers); } for (final WeaponCard wea :
      WeaponCard.getWeaponCards()) { comboBoxWea.getItems().add(wea); }
      
      comboBoxChar.setValue(CharacterCard.SCARLETT);
      comboBoxWea.setValue(WeaponCard.REVOLVER); comboBoxChar.getValue();
      comboBoxWea.getValue();
      
      final ImageView ivcha = new ImageView(new Image(
      MenuScene.class.getResourceAsStream(((CharacterCard)
      comboBoxChar.getValue()).getImagePath()))); ivcha.setPreserveRatio(true);
      ivcha.setFitHeight(100); GridPane.setHalignment(ivcha, HPos.CENTER);
      
      final ImageView ivwea = new ImageView(new Image(
      MenuScene.class.getResourceAsStream(((WeaponCard)
      comboBoxWea.getValue()).getImagePath()))); ivwea.setPreserveRatio(true);
      ivwea.setFitHeight(100); GridPane.setHalignment(ivwea, HPos.CENTER);
      
      comboBoxChar.getSelectionModel().selectedItemProperty()
      .addListener((ObservableValue<? extends Card> arg0, Card arg1, Card arg2)
      -> { ivcha.setImage(new Image(
      MenuScene.class.getResourceAsStream(((CharacterCard)
      arg2).getImagePath())));
      
      }); comboBoxWea.getSelectionModel().selectedItemProperty()
      .addListener((ObservableValue<? extends Card> arg0, Card arg1, Card arg2)
      -> { ivwea.setImage( new
      Image(MenuScene.class.getResourceAsStream(((WeaponCard)
      arg2).getImagePath())));
      
      });
      
      pane.add(comboBoxChar, 0, 0); pane.add(ivcha, 0, 1);
      pane.add(comboBoxWea, 1, 0); pane.add(ivwea, 1, 1);
      input.add(comboBoxChar); input.add(comboBoxWea); }
      
      pane.add(comboBoxRoom, 2, 0); pane.add(ivroo, 2, 1);
      
      drawDialog(type, pane, input); } }
>>>>>>> feature-alpha*/
=======

    /*
     * public static void drawDialogType(String type) { if
     * (type.equals("close")) { drawDialog(type, new Pane(), new
     * ArrayList<Object>()); } else {
     * 
     * final GridPane pane = new GridPane(); pane.setAlignment(Pos.CENTER);
     * 
     * final ColumnConstraints c1 = new ColumnConstraints();
     * c1.setPercentWidth(NUM33); final ColumnConstraints c2 = new
     * ColumnConstraints(); c2.setPercentWidth(NUM33); final ColumnConstraints
     * c3 = new ColumnConstraints(); c3.setPercentWidth(NUM33);
     * pane.getColumnConstraints().addAll(c1, c2, c3); final RowConstraints r1 =
     * new RowConstraints(); r1.setPercentHeight(NUM40); final RowConstraints r2
     * = new RowConstraints(); r2.setPercentHeight(NUM60);
     * pane.getRowConstraints().addAll(r1, r2); final ComboBox<Card>
     * comboBoxRoom = new ComboBox<>(); if (type.equals("choose")) { // final
     * ComboBox<Card> comboBoxRoom = new ComboBox<>();
     * 
     * for (final RoomCard room : RoomCard.getRoomCards()) {
     * comboBoxRoom.getItems().add(room); }
     * 
     * comboBoxRoom.setValue(RoomCard.BILLIARDS); comboBoxRoom.getValue(); }
     * //System.out.println("\ntype ? " + type); if
     * (type.toLowerCase().contains("guess") ||
     * (type.toLowerCase().contains("accuse"))) { String[] res =
     * (type.split("#")); type = res[0];
     * comboBoxRoom.setValue(RoomCard.getCardFromString(res[1]));
     * comboBoxRoom.getValue(); } final ImageView ivroo = new ImageView(new
     * Image( MenuScene.class.getResourceAsStream(((RoomCard)
     * comboBoxRoom.getValue()).getImagePath()))); ivroo.setPreserveRatio(true);
     * ivroo.setFitHeight(100);
     * 
     * comboBoxRoom.getSelectionModel().selectedItemProperty()
     * .addListener((ObservableValue<? extends Card> arg0, Card arg1, Card arg2)
     * -> { ivroo.setImage( new
     * Image(MenuScene.class.getResourceAsStream(((RoomCard)
     * arg2).getImagePath())));
     * 
     * });
     * 
     * final List<ComboBox<Card>> input = new ArrayList<>();
     * 
     * input.add(comboBoxRoom);
     * 
     * if (!type.equals("choose")) { final ComboBox<Card> comboBoxChar = new
     * ComboBox<>(); final ComboBox<Card> comboBoxWea = new ComboBox<>();
     * 
     * for (final CharacterCard pers : CharacterCard.getCharacterCards()) {
     * comboBoxChar.getItems().add(pers); } for (final WeaponCard wea :
     * WeaponCard.getWeaponCards()) { comboBoxWea.getItems().add(wea); }
     * 
     * comboBoxChar.setValue(CharacterCard.SCARLETT);
     * comboBoxWea.setValue(WeaponCard.REVOLVER); comboBoxChar.getValue();
     * comboBoxWea.getValue();
     * 
     * final ImageView ivcha = new ImageView(new Image(
     * MenuScene.class.getResourceAsStream(((CharacterCard)
     * comboBoxChar.getValue()).getImagePath()))); ivcha.setPreserveRatio(true);
     * ivcha.setFitHeight(100); GridPane.setHalignment(ivcha, HPos.CENTER);
     * 
     * final ImageView ivwea = new ImageView(new Image(
     * MenuScene.class.getResourceAsStream(((WeaponCard)
     * comboBoxWea.getValue()).getImagePath()))); ivwea.setPreserveRatio(true);
     * ivwea.setFitHeight(100); GridPane.setHalignment(ivwea, HPos.CENTER);
     * 
     * comboBoxChar.getSelectionModel().selectedItemProperty()
     * .addListener((ObservableValue<? extends Card> arg0, Card arg1, Card arg2)
     * -> { ivcha.setImage(new Image(
     * MenuScene.class.getResourceAsStream(((CharacterCard)
     * arg2).getImagePath())));
     * 
     * }); comboBoxWea.getSelectionModel().selectedItemProperty()
     * .addListener((ObservableValue<? extends Card> arg0, Card arg1, Card arg2)
     * -> { ivwea.setImage( new
     * Image(MenuScene.class.getResourceAsStream(((WeaponCard)
     * arg2).getImagePath())));
     * 
     * });
     * 
     * pane.add(comboBoxChar, 0, 0); pane.add(ivcha, 0, 1);
     * pane.add(comboBoxWea, 1, 0); pane.add(ivwea, 1, 1);
     * input.add(comboBoxChar); input.add(comboBoxWea); }
     * 
     * pane.add(comboBoxRoom, 2, 0); pane.add(ivroo, 2, 1);
     * 
     * drawDialog(type, pane, input); } }
     */
>>>>>>> feature-alpha

    /**
     * Method to create a Dialog.
     * 
     * @param type
     *            to create different type of dialog.
     * @param body
     *            to change the body of the dialog which are different based on
     *            the type.
     * @param input
     *            list in input which it refers to the combobox imput or string
     *            input. It change according to the method which call this one.
     */

<<<<<<< HEAD
    private static void drawDialog(final String type, final Pane body, final List<?> input) {
        final GridPane pane = new GridPane();
        final Button ok = new Button("OK");
        final Button annulla = new Button("CANCEL");
        final Button exit = new Button("EXIT");

        pane.setAlignment(Pos.CENTER);
        pane.setMinSize(NUM500, NUM200);
        String title = "";
        switch (type.toLowerCase(new Locale("en"))) {
        case "showCards":
            title = "showCards tue";
            break;
        case "close":
            title = "Do you really want to exit?";
            break;
        case "save":
            title = "what do you want to do?";
            ok.setText("save and exit");
            annulla.setText("back to game");
            exit.setText("exit without save");
            break;
        case "upload":
            title = "Choose which game you want to resume.";
            break;
        case "guess":
            title = "Choose the character, the weapon and the room for your hypothesis.";
            break;
        case "accuse":
            title = "Choose the character, the weapon and the room for your formal accuse.";
            break;
        case "choose":
            annulla.setText("Rimani dove sei");
            title = "Choose the room where you want to go or the room you want to approach.";
            break;
        default:
            break;
        }

        pane.add(new Label(title), 0, 0);
        pane.add(body, 0, 1);
        pane.setAlignment(Pos.BOTTOM_RIGHT);
        pane.add(ok, 0, 2);
        pane.add(annulla, 1, 2);

        final Stage dialog = new Stage();
        dialog.initStyle(StageStyle.UNDECORATED);

        final BackgroundPosition pos = new BackgroundPosition(Side.LEFT, 0, false, Side.TOP, 0, false);
        final BackgroundSize size = new BackgroundSize(10, 10, false, false, false, false);

        pane.setBackground(new Background(new BackgroundImage(new Image(IconType.WINNER.getBackgound()),
                BackgroundRepeat.REPEAT, BackgroundRepeat.REPEAT, pos, size)));

        if (type.equals("save")) {
            pane.add(exit, 2, 2);
            exit.setOnAction(e -> {
                dialog.close();
                Controller.getController().backToMenu();
            });
        }

        ok.setOnAction(e -> {
            dialog.close();
            switch (type.toLowerCase(new Locale("en"))) {
            case "choose":
                final RoomCard r = ((RoomCard) ((ComboBox<?>) input.get(0)).getValue());
                Controller.getController().chooseRoom(r);
                dialog.setWidth(Toolkit.getDefaultToolkit().getScreenSize().getWidth() * PERCENT20);
                break;
            case "close":
                System.exit(0);
                break;
            case "save":
                Controller.getController().saveClick();
                Controller.getController().backToMenu();
                drawNotification(ViewImpl.getPrimaryStage(), "File saved.", IconType.INFO);
                break;
            case "upload":
                Controller.getController().resumeSelectedClick(((ComboBox<?>) (input.get(0))).getValue().toString());
                break;
            case "guess":
                final CharacterCard ch = ((CharacterCard) ((ComboBox<?>) input.get(1)).getValue());
                final RoomCard room = ((RoomCard) ((ComboBox<?>) input.get(0)).getValue());
                final WeaponCard we = ((WeaponCard) ((ComboBox<?>) input.get(2)).getValue());
                Controller.getController().guess(room, we, ch);
                break;
            case "accuse":
                final CharacterCard c = ((CharacterCard) ((ComboBox<?>) input.get(1)).getValue());
                final RoomCard ro = ((RoomCard) ((ComboBox<?>) input.get(0)).getValue());
                final WeaponCard w = ((WeaponCard) ((ComboBox<?>) input.get(2)).getValue());
                Controller.getController().accuse(ro, w, c);
                break;
            default:
                break;

            }
        });
        annulla.setOnAction(e -> {
            dialog.close();
        });

        if (!type.equals("choose")) {
            dialog.centerOnScreen();
        } else {
            dialog.setX(0);
            dialog.setY(0);
        }

        final Scene scene = new Scene(pane);
        dialog.initOwner(ViewImpl.getPrimaryStage());
        dialog.setResizable(false);
        dialog.setScene(scene);
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.show();
    }
=======
    /*
     * private static void drawDialog(final String type, final Pane body, final
     * List<?> input) { final GridPane pane = new GridPane(); final Button ok =
     * new Button("OK"); final Button annulla = new Button("CANCEL"); final
     * Button exit = new Button("EXIT");
     * 
     * pane.setAlignment(Pos.CENTER); pane.setMinSize(NUM500, NUM200); String
     * title = ""; switch (type.toLowerCase()) { case "showCards": title =
     * "showCards tue"; break; case "close": title =
     * "Do you really want to exit?"; break; case "save": title =
     * "what do you want to do?"; ok.setText("save and exit");
     * annulla.setText("back to game"); exit.setText("exit without save");
     * break; case "upload": title = "Choose which game you want to resume.";
     * break; case "guess": title =
     * "Choose the character, the weapon and the room for your hypothesis.";
     * break; case "accuse": title =
     * "Choose the character, the weapon and the room for your formal accuse.";
     * break; case "choose": annulla.setText("Rimani dove sei"); title =
     * "Choose the room where you want to go or the room you want to approach.";
     * break; default: break; }
     * 
     * pane.add(new Label(title), 0, 0);
     * 
     * pane.add(body, 0, 1);
     * 
     * pane.setAlignment(Pos.BOTTOM_RIGHT);
     * 
     * pane.add(ok, 0, 2); pane.add(annulla, 1, 2);
     * 
     * final Stage dialog = new Stage();
     * dialog.initStyle(StageStyle.UNDECORATED);
     * 
     * final BackgroundPosition pos = new BackgroundPosition(Side.LEFT, 0,
     * false, Side.TOP, 0, false); final BackgroundSize size = new
     * BackgroundSize(10, 10, false, false, false, false);
     * 
     * pane.setBackground(new Background(new BackgroundImage(new
     * Image(IconType.WINNER.getBackgound()), BackgroundRepeat.REPEAT,
     * BackgroundRepeat.REPEAT, pos, size)));
     * 
     * if (type.equals("save")) { pane.add(exit, 2, 2); exit.setOnAction(e -> {
     * dialog.close(); Controller.getController().backToMenu();
     * 
     * }); }
     * 
     * ok.setOnAction(e -> { dialog.close(); switch (type.toLowerCase()) { case
     * "choose": RoomCard r = ((RoomCard) ((ComboBox<?>)
     * input.get(0)).getValue()); Controller.getController().chooseRoom(r);
     * dialog.setWidth(Toolkit.getDefaultToolkit().getScreenSize().getWidth() *
     * 0.2); break; case "close": System.exit(0); break; case "save":
     * Controller.getController().saveClick();
     * Controller.getController().backToMenu();
     * drawNotification(ViewImpl.getPrimaryStage(), "File saved.",
     * IconType.INFO); break; case "upload":
     * Controller.getController().resumeSelectedClick(((ComboBox<?>)
     * (input.get(0))).getValue().toString()); break; case "guess":
     * 
     * final CharacterCard ch = ((CharacterCard) ((ComboBox<?>)
     * input.get(1)).getValue()); final RoomCard room = ((RoomCard)
     * ((ComboBox<?>) input.get(0)).getValue()); final WeaponCard we =
     * ((WeaponCard) ((ComboBox<?>) input.get(2)).getValue());
     * Controller.getController().guess(room, we, ch);
     * 
     * break;
     * 
     * case "accuse": final CharacterCard c = ((CharacterCard) ((ComboBox<?>)
     * input.get(1)).getValue()); final RoomCard ro = ((RoomCard) ((ComboBox<?>)
     * input.get(0)).getValue()); final WeaponCard w = ((WeaponCard)
     * ((ComboBox<?>) input.get(2)).getValue());
     * Controller.getController().accuse(ro, w, c); break; default: break;
     * 
     * } }); annulla.setOnAction(e -> { dialog.close(); });
     * 
     * if (!type.equals("choose")) { dialog.centerOnScreen(); } else {
     * dialog.setX(0); dialog.setY(0); } final Scene scene = new Scene(pane);
     * dialog.initOwner(ViewImpl.getPrimaryStage()); dialog.setResizable(false);
     * dialog.setScene(scene); dialog.initModality(Modality.APPLICATION_MODAL);
     * 
     * dialog.showAndWait();
     * 
     * }
     */
>>>>>>> feature-alpha

    /**
     * Dialog window to ask if you want to save.
     * 
     * @param ob
     *            observer.
     */

<<<<<<< HEAD
    public static void showExitOption(final ViewObserver ob) {
        drawDialog("save", new Pane(), new ArrayList<Object>());
    }
=======
    /*
     * public static void showExitOption(final ViewObserver ob) {
     * 
     * drawDialog("save", new Pane(), new ArrayList<Object>()); }
     */
>>>>>>> feature-alpha

    /**
     * Create a Pane to show the cards of a player in a dialog box after click
     * button.
     * 
     * @param set
     *            cards of the current player.
     */

<<<<<<< HEAD
    public static void createCardsDialog(final Set<Card> set) {
        final FlowPane pane = new FlowPane();
        ImageView ivwea = null;
        final List<ComboBox<String>> input = new ArrayList<>();
        for (final Card c : set) {
            ivwea = new ImageView();
            ivwea.setPreserveRatio(true);
            ivwea.setFitHeight(100);
            ivwea.setImage(new Image(c.getImagePath()));
            pane.getChildren().add(ivwea);
        }
        drawDialog("showCards", pane, input);
    }
<<<<<<< HEAD
}
=======
=======
    /*
     * public static void createCardsDialog(final Set<Card> set) {
     * 
     * final FlowPane pane = new FlowPane();
     * 
     * ImageView ivwea = null;
     * 
     * final List<ComboBox<String>> input = new ArrayList<>(); for (final Card c
     * : set) { ivwea = new ImageView(); ivwea.setPreserveRatio(true);
     * ivwea.setFitHeight(100); ivwea.setImage(new Image(c.getImagePath()));
     * pane.getChildren().add(ivwea);
     * 
     * } drawDialog("showCards", pane, input);
     * 
     * }
     */
>>>>>>> feature-alpha

}
>>>>>>> feature-alpha
