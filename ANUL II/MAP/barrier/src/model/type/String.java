package model.type;

import model.value.IntegerValue;
import model.value.StringValue;
import model.value.Value;

public class String implements Type{
    @Override
    public Type deepCopy() {
        return new String();
    }

    @Override
    public Value getDefaultValue() {
        return new StringValue("");
    }

    @Override
    public boolean equals(Object another) {
        return another instanceof String;
    }

    @Override
    public java.lang.String toString() {
        return "String";
    }
}
