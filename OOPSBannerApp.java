public class OOPSBannerApp {
static class CharacterPatternMap {
    char character;
    String[] pattern;

    // Constructor
    public CharacterPatternMap(char character, String[] pattern) {
        this.character = character;
        this.pattern = pattern;
    }

    // Getter for character
    public char getCharacter() {
        return character;
    }

    // Getter for pattern
    public String[] getPattern() {
        return pattern;
    }
}
public static CharacterPatternMap[] createCharacterPatternMaps() {

    CharacterPatternMap[] maps = new CharacterPatternMap[4];

    // O
    maps[0] = new CharacterPatternMap('O', new String[]{
        " *** ",
        "*   *",
        "*   *",
        "*   *",
        "*   *",
        "*   *",
        " *** "
    });

    // P
    maps[1] = new CharacterPatternMap('P', new String[]{
        "**** ",
        "*   *",
        "*   *",
        "**** ",
        "*    ",
        "*    ",
        "*    "
    });

    // S
    maps[2] = new CharacterPatternMap('S', new String[]{
        " ****",
        "*    ",
        "*    ",
        " *** ",
        "    *",
        "    *",
        "**** "
    });

    // Space
    maps[3] = new CharacterPatternMap(' ', new String[]{
        "     ",
        "     ",
        "     ",
        "     ",
        "     ",
        "     ",
        "     "
    });

    return maps;
}
public static String[] getCharacterPattern(char ch, CharacterPatternMap[] maps) {

    for (CharacterPatternMap map : maps) {
        if (map.getCharacter() == ch) {
            return map.getPattern();
        }
    }

    // Default = space
    return maps[3].getPattern();
}
public static void printMessage(String message, CharacterPatternMap[] maps) {

    message = message.toUpperCase();

    for (int i = 0; i < 7; i++) { // 7 rows
        StringBuilder line = new StringBuilder();

        for (int j = 0; j < message.length(); j++) {
            String[] pattern = getCharacterPattern(message.charAt(j), maps);
            line.append(pattern[i]).append(" ");
        }

        System.out.println(line);
    }
}
public static void main(String[] args) {

    CharacterPatternMap[] maps = createCharacterPatternMaps();

    String message = "OOPS";

    printMessage(message, maps);
}
}