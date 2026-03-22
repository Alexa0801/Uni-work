package model.value;

import model.type.Type;

public interface Value {
    Type getType();
    boolean equals(Object obj);
    String toString();
    Value deepCopy();
}
