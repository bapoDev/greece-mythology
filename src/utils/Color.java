package utils;

/**
 * enum for color, contains ANSI codes
 */
public enum Color {
    BLUE(34, 44),
    GREEN(32, 42),
    WHITE(37, 47),
    YELLOW(33,43),
    MAGENTA(35, 45);

    // the foreground color code
    public final int normal;
    // the background color code
    public final int bg;

    /**
     * constructor for Color
     * @param normal the normal color code
     * @param bg the background color code
     */
    Color(int normal, int bg) {
        this.normal = normal;
        this.bg = bg;
    }
}
