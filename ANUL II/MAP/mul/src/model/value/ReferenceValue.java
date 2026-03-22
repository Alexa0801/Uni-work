package model.value;

import model.type.Reference;
import model.type.Type;

public class ReferenceValue implements Value{
    private final int address;
    private final Type locationType;

    public ReferenceValue(int address, Type locationType) {
        this.address = address;
        this.locationType = locationType;
    }

    public int getAddress() {
        return address;
    }

    public Type getLocationType() {
        return locationType;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (ReferenceValue) obj;
        return this.address == that.address && this.locationType.equals(that.locationType);
    }

    @Override
    public Type getType() {
        return new Reference(locationType);
    }

    @Override
    public Value deepCopy() {
        return new ReferenceValue(address, locationType);
    }

    @Override
    public String toString() {
        return "(" + address + ", " + locationType.toString() + ")";
    }
}
