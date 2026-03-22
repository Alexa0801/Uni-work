package model.type;

import model.value.ReferenceValue;
import model.value.Value;

import java.lang.String;

public class Reference implements Type {
    private final Type inner;

    public Reference(Type inner) {
        this.inner = inner;
    }

    public Type getInner() {
        return inner;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Reference that)) return false;
        return inner.equals(that.inner);
    }

    @Override
    public Type deepCopy() {
        return new Reference(inner);
    }

    @Override
    public String toString() {
        return "Ref(" + inner.toString() + ")";
    }

    @Override
    public Value getDefaultValue() {
        return new ReferenceValue(0, inner);
    }
}
