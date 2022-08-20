package gamestates;

public enum GameState {
    //  Possible Game states.
    PLAYING,
    MENU,
    OPTIONS,
    QUIT,
    BUILDER;

    public static GameState state = MENU;

    public static int getMenuTextureContextIndex(GameState state) {
        switch (state) {
            case PLAYING:
                return 0;
            case OPTIONS:
                return 1;
            case BUILDER:
                return 3;
            case QUIT:
                return 2;
            default:
                return 4;
        }
    }
}
