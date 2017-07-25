package application;

/**
 * Class which contains the main method and represents ther start point of the
 * application.
 *
 */
public final class Application {

    private final Controller controller;

    private Application() {
        this.controller = Controller.getController();
    }

    /**
     * Start the application.
     */
    private void startApplication(final String... args) {
        this.controller.init(args);
    }

    /**
     * Main method of the program.
     * 
     * @param args
     *            default.
     */
    public static void main(final String[] args) {
        final Application application = new Application();
        application.startApplication(args);
    }

}