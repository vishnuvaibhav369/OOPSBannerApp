import java.util.*;

public class BannerAppUC8 {

    static Map<Character, String[]> map = new HashMap<>();

    public static void main(String[] args) {

        initPatterns();
        render("OOPS");
    }

    static void initPatterns() {

        map.put('O', new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        });

        map.put('P', new String[]{
                "**** ",
                "*   *",
                "**** ",
                "*    ",
                "*    "
        });

        map.put('S', new String[]{
                " ****",
                "*    ",
                " *** ",
                "    *",
                "**** "
        });
    }

    static void render(String word) {

        int height = 5;

        for (int i = 0; i < height; i++) {
            for (char c : word.toCharArray()) {
                System.out.print(map.get(c)[i] + " ");
            }
            System.out.println();
        }
    }
}
