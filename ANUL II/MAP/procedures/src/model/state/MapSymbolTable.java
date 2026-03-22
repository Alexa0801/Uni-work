package model.state;

import model.adts.MyDict;
import model.exceptions.ADTException;
import model.type.Type;
import model.value.Value;

import java.util.HashMap;
import java.util.Map;

public class MapSymbolTable implements SymbolTable {

    private final MyDict<String, Value> map = new MyDict<>();

    @Override
    public boolean isDefined(String variableName) {
        return map.isDefined(variableName);
    }

    @Override
    public Type getType(String variableName) throws ADTException {
        return map.lookup(variableName).getType();
    }

    @Override
    public void declareVariable(String variableName, Type type) {
        map.add(variableName, type.getDefaultValue());
    }

    @Override
    public void update(String variableName, Value value) throws ADTException {
        map.update(variableName, value);
    }

    @Override
    public Value lookup(String variableName) throws ADTException {
        return map.lookup(variableName);
    }

    @Override
    public Map<Object, Object> getContent() throws ADTException {
        Map<Object, Object> content = new HashMap<>();
        for (String key : map.getKeys()) {
            content.put(key, map.lookup(key));
        }
        return content;
    }

    @Override
    public SymbolTable copy() {
        var newSymbolTable = new MapSymbolTable();
        newSymbolTable.map.putAll(this.map);
        return newSymbolTable;
    }



    @Override
    public void add(String variableName, Value value) throws ADTException {
        map.add(variableName, value);
    }

    @Override
    public String toString(){
        return map.toString();
    }
}
