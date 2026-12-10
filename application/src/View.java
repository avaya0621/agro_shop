public class View {
    private Controller controller;

    public View(Controller controller) {
        this.controller = controller;
    }

    public void showWelcomeMessage() {
        System.out.println("Welcome to the Basic Java Framework App!");
    }
}
