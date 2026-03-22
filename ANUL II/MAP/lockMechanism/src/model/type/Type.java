package model.type;

import model.value.Value;

import java.lang.String;

public interface Type {
    boolean equals(Object another);
    Type deepCopy();
    String toString();
    Value getDefaultValue();
}
