package model.state;

import model.adts.MyList;
import model.value.Value;

import java.util.ArrayList;
import java.util.Collection;

public class ListOut implements Out {
    private final MyList<Value> outputList;

    public ListOut() {
        outputList = new MyList<>();
    }

    @Override
    public void add(Object value) {
        outputList.add((Value) value);
    }

    @Override
    public String toString() {
        return outputList.toString();
    }

    @Override
    public Collection<? extends Value> getList() {
        return new ArrayList<>(outputList.getList());
    }
}
