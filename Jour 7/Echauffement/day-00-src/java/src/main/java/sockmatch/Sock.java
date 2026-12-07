package sockmatch;

public record Sock(int size, String color, String material, String pattern, int warmth) {
    public boolean haseSamePattern(Sock other) {
        return pattern.equals(other.pattern());
    }

    public boolean haseSameColor(Sock other) {
        return color.equals(other.color());
    }

    public boolean haseSameMaterial(Sock other) {
        return material.equals(other.material());
    }

    public boolean haseSameSize(Sock other) {
        return size == other.size();
    }

    public boolean haseSameWarmth(Sock other) {
        return warmth == other.warmth();
    }

    public boolean seemsIdentical(Sock other) {
        return this.haseSamePattern(other) && this.haseSameColor(other) && this.haseSameMaterial(other) && this.haseSameSize(other) && this.haseSameWarmth(other);
    }
}
