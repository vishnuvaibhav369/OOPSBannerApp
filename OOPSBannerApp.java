import java.util.*;

class CharacterPattern {
    private char ch;
    private String[] pattern;

    CharacterPattern(char ch, String[] pattern) {
        this.ch = ch;
        this.pattern = pattern;
    }

    char getChar() {
        return ch;
    }

    String[] getPattern() {
        return pattern;
    }
}

public class BannerAppUC7 {

    public static void main(String[] args) {

        Map<Character, CharacterPattern> map = new HashMap<>();

        map.put('O', new CharacterPattern('O', new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        }));

        map.put('P', new CharacterPattern('P', new String[]{
                "**** ",
                "*   *",
                "**** ",
                "*    ",
                "*    "
        }));

        map.put('S', new CharacterPattern('S', new String[]{
                " ****",
                "*    ",
                " *** ",
                "    *",
                "**** "
        }));

        String word = "OOPS";
        int height = 5;

        for (int i = 0; i < height; i++) {
            for (char c : word.toCharArray()) {
                System.out.print(map.get(c).getPattern()[i] + " ");
            }
            System.out.println();
        }
    }
}
