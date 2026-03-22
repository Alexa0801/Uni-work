package model.value;

import model.type.Type;

import java.util.Objects;

public final class StringValue implements Value{
    private final String value;

    public StringValue(String value) {
        this.value = value;
    }
    @Override
    public Type getType() {
        return new model.type.String();
    }

    @Override
    public Value deepCopy() {
        return new StringValue(value);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (StringValue) obj;
        return Objects.equals(this.value, that.value);
    }

    @Override
    public String toString() {
        return value;
    }

    public String getValue() {
        return value;
    }

}
