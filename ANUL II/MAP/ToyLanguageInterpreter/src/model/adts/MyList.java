package model.adts;

import java.util.ArrayList;

public class MyList<T> implements MyIList<T> {
    private final ArrayList<T> list;

    public MyList() {
        this.list = new ArrayList<>();
    }

    @Override
    public void add(T value) {
        list.add(value);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (T item : list) {
            sb.append("  ").append(item).append("\n");
        }
        return sb.toString();
    }
}
