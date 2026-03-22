package model.state;

import javafx.util.Pair;
import model.statement.Statement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapProcedureTable implements ProcedureTable{

    private Map<String, Pair<List<String>, Statement>> procedureTable;

    public MapProcedureTable(){
        this.procedureTable = new HashMap<>();
    }

    @Override
    public void put(String name, Pair<List<String>, Statement> value) {
        this.procedureTable.put(name, value);
    }

    @Override
    public Pair<List<String>, Statement> get(String name) {
        return this.procedureTable.get(name);
    }

    @Override
    public Map<String, Pair<List<String>, Statement>> getProcedureTable() {
        return this.procedureTable;
    }

    @Override
    public boolean containsKey(String name) {
        return this.procedureTable.containsKey(name);
    }
}
