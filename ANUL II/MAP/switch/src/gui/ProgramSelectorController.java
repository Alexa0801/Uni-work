package gui;

import controller.Controller;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import model.statement.Statement;
import repository.ListRepository;
import repository.Repository;

import java.util.List;

public class ProgramSelectorController {

    @FXML
    private ListView<String> programListView;

    private Controller controller;
    private List<Statement> programs;

    public void initialize() {
        Repository repo = new ListRepository("log.txt");
        controller = new Controller(repo);

        programs = controller.allExamples();
        programListView.getItems().setAll(
                programs.stream().map(Object::toString).toList()
        );
    }

    @FXML
    private void handleSelect() throws Exception {
        int index = programListView.getSelectionModel().getSelectedIndex();
        if (index < 0) return;

        controller.setProgram(programs.get(index));

        FXMLLoader loader = new FXMLLoader(getClass().getResource("interpreter.fxml"));
        Scene scene = new Scene(loader.load());

        Stage stage = new Stage();
        stage.setTitle("Toy Language Interpreter");
        stage.setScene(scene);

        stage.setWidth(1200);
        stage.setHeight(800);
        stage.setMinWidth(900);
        stage.setMinHeight(650);
        stage.centerOnScreen();

        InterpreterController ctrl = loader.getController();
        ctrl.setController(controller);

        stage.show();
    }

}
