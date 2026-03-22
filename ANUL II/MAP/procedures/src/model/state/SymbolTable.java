package model.state;

import model.exceptions.ADTException;
import model.type.Type;
import model.value.Value;

import java.util.Map;

public interface SymbolTable {
    boolean isDefined(String variableName);
    Type getType(String variableName) throws ADTException;
    void declareVariable(String variableName, Type type);
    void update(String variableName, Value value) throws ADTException;
    Value lookup(String variableName) throws ADTException;
    Map<Object, Object> getContent() throws ADTException;
    SymbolTable copy();
    void add(String variableName, Value value) throws ADTException;
}
