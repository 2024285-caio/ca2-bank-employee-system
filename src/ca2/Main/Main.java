package ca2.Main;

import ca2.controller.BankController;
import ca2.model.BankRepository;
import ca2.view.ConsoleView;

// entry point of the application, creates Model, View, and Controller and starts the app
public class Main {
    public static void main(String[] args) {
        BankRepository repository = new BankRepository();
        ConsoleView view = new ConsoleView();
        BankController controller = new BankController(repository, view);
        controller.start();
    }
}