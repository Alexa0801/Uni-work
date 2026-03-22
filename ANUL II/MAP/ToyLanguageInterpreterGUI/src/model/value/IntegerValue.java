package model.value;

import model.type.Integer;
import model.type.Type;


public final class IntegerValue implements Value {
    private final int value;

    public IntegerValue(int value) {
        this.value = value;
    }

    @Override
    public Type getType() {
        return new Integer();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (IntegerValue) obj;
        return this.value == that.value;
    }

    @Override
    public String toString() {
        return value + "";
    }

    @Override
    public Value deepCopy() {
        return new IntegerValue(value);
    }

    public int getValue() {
        return value;
    }
    @Override
    public int hashCode() {
        return value;
    }
}
