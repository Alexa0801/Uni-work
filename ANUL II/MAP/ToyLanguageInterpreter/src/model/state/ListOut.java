package model.state;


import model.adts.MyList;

import java.util.ArrayList;
import java.util.List;

public class ListOut implements Out {
    private final MyList<Object> outputList;

    public ListOut() {
        outputList = new MyList<>();
    }

    @Override
    public void add(Object value) {
        outputList.add(value);
    }

    @Override
    public String toString() {
        return outputList.toString();
    }
}
