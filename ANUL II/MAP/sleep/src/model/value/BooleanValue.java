package model.value;

import model.type.Boolean;
import model.type.Type;

import java.util.Objects;

public final class BooleanValue implements Value {
    private final boolean value;

    public BooleanValue(boolean value) {
        this.value = value;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (BooleanValue) obj;
        return this.value == that.value;
    }

    @Override
    public Type getType() {
        return new Boolean();
    }

    @Override
    public String toString() {
        return value ? "true" : "false";
    }

    @Override
    public Value deepCopy() {
        return new BooleanValue(value);
    }

    public boolean getValue() {
        return value;
    }

}
