public class BannerAppUC6 {

    public static void main(String[] args) {

        String[] banner = {
                getLine1(),
                getLine2(),
                getLine3(),
                getLine4(),
                getLine5()
        };
        for (String line : banner) {
            System.out.println(line);
        }
    }

    static String getLine1() {
        return " *****   *****   ***** ";
    }

    static String getLine2() {
        return "*     * *     * *     *";
    }

    static String getLine3() {
        return "*     * *     * *     *";
    }

    static String getLine4() {
        return "*     * *     * *     *";
    }

    static String getLine5() {
        return " *****   *****   ***** ";
    }
}
