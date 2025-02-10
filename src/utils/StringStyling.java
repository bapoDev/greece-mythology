package utils;

/**
 * class for StringStyling
 */
public class StringStyling {

    /**
     * constructor for StringStyling, used to suppress the javadoc warning
     */
    public StringStyling() {}

    /**
     * makes a string fancy looking by adding ANSI escape codes in order to color/change the styling
     * @param str the string to make fancier
     * @param code the ANSI codes separated by commas
     * @return a nice looking string
     */
    public static String stringify (String str, int... code) {
        StringBuilder ansi = new StringBuilder();
        for (int j : code) {
            ansi.append(";").append(j);
        }
        return "\u001B["+ansi+"m" + str + "\u001B[0m";
    }

}
