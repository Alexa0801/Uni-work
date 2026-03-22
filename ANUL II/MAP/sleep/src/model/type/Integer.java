package model.type;

import model.value.IntegerValue;
import model.value.Value;

import java.lang.String;

public class Integer implements Type {
    @Override
    public boolean equals(Object another) {
        return another instanceof Integer;
    }

    @Override
    public String toString() {
        return "int";
    }

    @Override
    public Type deepCopy() {
        return new Integer();
    }

    @Override
    public Value getDefaultValue() {
        return new IntegerValue(0);
    }
}
