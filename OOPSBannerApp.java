public class BannerApp {
    public static void main(String[] args) {

        // Array declaration + initialization using String.join()
        String[] banner = {
                String.join("", "*", "*", "*", "*", "*", "*", "*", "*", "*", "*"),
                String.join("", "*", " ", "W", "E", "L", "C", "O", "M", "E", " ", "*"),
                String.join("", "*", " ", "T", "O", " ", "J", "A", "V", "A", " ", "*"),
                String.join("", "*", "*", "*", "*", "*", "*", "*", "*", "*", "*")
        };

        // Display banner using enhanced for loop
        for (String line : banner) {
            System.out.println(line);
        }
    }
}
