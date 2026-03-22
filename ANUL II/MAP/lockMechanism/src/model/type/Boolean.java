package model.type;

import model.value.BooleanValue;

import java.lang.String;

public class Boolean implements Type {
    @Override
    public boolean equals(Object another) {
        return another instanceof Boolean;
    }

    @Override
    public String toString() {
        return "bool";
    }

    @Override
    public Type deepCopy() {
        return new Boolean();
    }

    @Override
    public model.value.Value getDefaultValue() {
        return new BooleanValue(false);
    }
}
