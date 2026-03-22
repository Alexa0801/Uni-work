package gui;

import controller.Controller;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.Pair;
import model.state.Out;
import model.state.ProgramState;
import model.value.Value;
import model.exceptions.ADTException;

import model.statement.Statement;
import java.util.AbstractMap;
import java.util.List;
import java.util.Map;

public class InterpreterController {

    @FXML
    private TextField nrPrgStatesField;
    @FXML
    private ListView<Integer> prgIdListView;
    @FXML
    private ListView<String> exeStackView;
    @FXML
    private ListView<Value> outView;
    @FXML
    private ListView<String> fileTableView;

    @FXML
    private TableView<Map.Entry<Integer, Value>> heapTable;
    @FXML
    private TableColumn<Map.Entry<Integer, Value>, Integer> heapAddressCol;
    @FXML
    private TableColumn<Map.Entry<Integer, Value>, Value> heapValueCol;

    @FXML
    private TableView<Map.Entry<String, Value>> symTable;
    @FXML
    private TableColumn<Map.Entry<String, Value>, String> symVarCol;
    @FXML
    private TableColumn<Map.Entry<String, Value>, Value> symValCol;

    @FXML
    private TableView<Map.Entry<String, Pair<List<String>, Statement>>> procTable;
    @FXML
    private TableColumn<Map.Entry<String, Pair<List<String>, Statement>>, String> procNameCol;
    @FXML
    private TableColumn<Map.Entry<String, Pair<List<String>, Statement>>, String> procVarCol;
    @FXML
    private TableColumn<Map.Entry<String, Pair<List<String>, Statement>>, String> procStateCol;

    @FXML
    private TextArea stateOutput;

    private Controller controller;

    private Out sharedOutRef = null;

    public void setController(Controller controller) throws ADTException {
        this.controller = controller;
        initTableColumns();

        prgIdListView.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldVal, newVal) -> {
                    try {
                        showPrgState(newVal);
                    } catch (ADTException e) {
                        throw new RuntimeException(e);
                    }
                });
        sharedOutRef = controller.getPrograms().get(0).out();

        refresh();
    }

    private void initTableColumns() {
        heapAddressCol.setCellValueFactory(p -> new SimpleObjectProperty<>(p.getValue().getKey()));
        heapValueCol.setCellValueFactory(p -> new SimpleObjectProperty<>(p.getValue().getValue()));

        symVarCol.setCellValueFactory(p -> new SimpleObjectProperty<>(p.getValue().getKey()));
        symValCol.setCellValueFactory(p -> new SimpleObjectProperty<>(p.getValue().getValue()));

        procNameCol.setCellValueFactory(p -> new SimpleObjectProperty<>(p.getValue().getKey()));
        procVarCol.setCellValueFactory(p -> new SimpleObjectProperty<>(p.getValue().getValue().getKey().toString()));
        procStateCol.setCellValueFactory(p -> new SimpleObjectProperty<>(p.getValue().getValue().getValue().toString()));
    }

    @FXML
    private void handleOneStep() {
        try {
            var prgsBefore = controller.getPrograms();
            if (!prgsBefore.isEmpty() && sharedOutRef == null) {
                sharedOutRef = prgsBefore.get(0).out();
            }
            controller.oneStep();
            refresh();

            var prgs = controller.getPrograms();
            for (var prg : prgs) {
                stateOutput.appendText(prg.toString());
            }
            if (prgs.isEmpty()) {
                stateOutput.appendText("Final Out: " +
                        (sharedOutRef == null ? "[]" : sharedOutRef.getList().toString())
                        + "\n");
                stateOutput.appendText("DONE.\n");
            }

        } catch (Exception e) {
            stateOutput.appendText("ERROR " + e.getClass().getSimpleName() + ": " + e.getMessage() + "\n");
        }
    }

    private void refresh() throws ADTException {
        var prgs = controller.getPrograms();
        nrPrgStatesField.setText(String.valueOf(prgs.size()));

        if (prgs.isEmpty()) {
            prgIdListView.getItems().clear();
            exeStackView.getItems().clear();
            symTable.getItems().clear();
            heapTable.getItems().clear();
            fileTableView.getItems().clear();
            outView.getItems().setAll(sharedOutRef.getList());
            return;
        }

        Integer selectedId = prgIdListView.getSelectionModel().getSelectedItem();

        prgIdListView.getItems().setAll(
                prgs.stream().map(ProgramState::getId).toList()
        );

        if (selectedId != null && prgIdListView.getItems().contains(selectedId)) {
            prgIdListView.getSelectionModel().select(selectedId);
        } else {
            prgIdListView.getSelectionModel().selectFirst();
            selectedId = prgIdListView.getSelectionModel().getSelectedItem();
        }

        ProgramState any = prgs.get(0);

        heapTable.getItems().setAll(any.heap().getHeap().entrySet());
        fileTableView.getItems().setAll(any.fileTable().getKeys());
        procTable.getItems().setAll(any.procedureTable().getProcedureTable().entrySet());

        outView.getItems().setAll(sharedOutRef.getList());

        showPrgState(selectedId);
    }

    private void showPrgState(Integer id) throws ADTException {
        if (id == null) return;

        ProgramState prg = controller.getPrograms().stream()
                .filter(p -> Integer.valueOf(p.getId()).equals(id))
                .findFirst()
                .orElse(null);

        if (prg == null) return;

        var symMap = prg.symbolTable().getContent();
        List<AbstractMap.SimpleEntry<String, Value>> symEntries =
                symMap.entrySet().stream()
                        .map(e -> new AbstractMap.SimpleEntry<>(
                                (String) e.getKey(),
                                (Value) e.getValue()
                        ))
                        .toList();
        symTable.getItems().setAll(symEntries);

        exeStackView.getItems().setAll(
                prg.executionStack().getStack().stream()
                        .map(Object::toString)
                        .toList()
        );
    }

}
