package model.state;

import javafx.util.Pair;
import model.statement.Statement;

import java.util.List;
import java.util.Map;

public interface ProcedureTable {
    void put(String name, Pair<List<String>, Statement> value);
    Pair<List<String>, Statement> get(String name);
    Map<String, Pair<List<String>, Statement>> getProcedureTable();
    boolean containsKey(String name);
}
