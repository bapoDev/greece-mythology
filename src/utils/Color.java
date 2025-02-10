package utils;

public enum Color {
    BLUE(34, 44),
    GREEN(32, 42),
    WHITE(37, 47),
    YELLOW(33,43),
    MAGENTA(35, 45);

    public int normal;
    public int bg;

    Color(int normal, int bg) {
        this.normal = normal;
        this.bg = bg;
    }
}
