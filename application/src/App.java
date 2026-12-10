public class App {
    private Controller controller;
    private View view;

    public App() {
        controller = new Controller();
        view = new View(controller);
    }

    public void start() {
        view.showWelcomeMessage();
        controller.processInput();
    }
}
