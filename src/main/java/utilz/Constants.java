package utilz;

import main.Game;

public class Constants {

    public static class WorldConstants {
        public static final int GRAVITY = 1;
        public static final double FRICTION = 0.5;
        public static final float MAX_HORIZONTAL_SPEED = 6 * Game.SCALE;
        public static final float MAX_VERTICAL_SPEED = 8 * Game.SCALE;
        public static final float JUMP_MAX_SPEED_MULTIPLAYER = 3.5f * Game.SCALE;
    }

    public static class UI {
        public static class MainMenu {
            public static class Buttons {
                public static final int B_WIDTH_DEFAULT = 140;
                public static final int B_HEIGHT_DEFAULT = 56;
                public static final int B_WIDTH = (int) (B_WIDTH_DEFAULT * Game.SCALE);
                public static final int B_HEIGHT = (int) (B_HEIGHT_DEFAULT * Game.SCALE);
            }
        }
    }

    public static class Directions {
        public static final int None = -1;
        public static final int LEFT = 0;
        public static final int UP = 1;
        public static final int RIGHT = 2;
        public static final int DOWN = 3;
    }

    public static class MapConstants {
        public static final int LEFT_BORDER = (int) (0.5 * Game.GAME_WIDTH);
        public static final int RIGHT_BORDER = (int) (0.5 * Game.GAME_WIDTH);
        public static final int TOP_BORDER = (int) (0.5 * Game.GAME_HEIGHT);
        public static final int BOTTOM_BORDER = (int) (0.5 * Game.GAME_HEIGHT);
    }

    public static class PlayerConstants {

        public static final int IDLE = 0;
        public static final int RUN = 1;
        public static final int ATTACK = 2;
        public static final int HIT = 3;
        public static final int DEATH = 4;
        public static final int JUMP = 5;
        public static final int FALL = 6;


        public static final int ATTACK_1 = 0;
        public static final int ATTACK_2 = 1;
        public static final int ATTACK_2_NM = 2;
        public static final int ATTACK_COMBO = 3;
        public static final int ATTACK_COMBO_NM = 4;
        public static final int ATTACK_1_NM = 5;
        public static final int CROUCH = 6;
        public static final int CROUCH_ALL = 7;
        public static final int CROUCH_ATTACK = 8;
        public static final int CROUCH_TRANSITION = 9;
        public static final int CROUCH_WALK = 10;
        public static final int DASH = 11;
//        public static final int DEATH = 12;
        public static final int DEATH_NM = 13;
//        public static final int FALL = 14;
//        public static final int HIT = 15;
//        public static final int IDLE = 16;
//        public static final int JUMP = 17;
        public static final int JUMP_FALL = 18;
        public static final int ROLL = 19;
//        public static final int RUN = 20;
        public static final int SLIDE = 21;
        public static final int SLIDE_ALL = 22;
        public static final int SLIDE_TRANSITION_END = 23;
        public static final int SLIDE_TRANSITION_START = 24;
        public static final int TURN_AROUND = 25;
        public static final int WALL_CLIMB = 26;
        public static final int WALL_CLIMB_NM = 27;
        public static final int WALL_HANG = 28;
        public static final int WALL_SLIDE = 29;

//        public static int getSpriteAmount(int player_action) {
//            switch (player_action) {
//                case ATTACK_1:
//                    return 4;
//                case ATTACK_2:
//                    return 6;
//                case ATTACK_2_NM:
//                    return 6;
//                case ATTACK_COMBO:
//                    return 10;
//                case ATTACK_COMBO_NM:
//                    return 10;
//                case ATTACK_1_NM:
//                    return 4;
//                case CROUCH:
//                    return 1;
//                case CROUCH_ALL:
//                    return 3;
//                case CROUCH_ATTACK:
//                    return 4;
//                case CROUCH_TRANSITION:
//                    return 1;
//                case CROUCH_WALK:
//                    return 8;
//                case DASH:
//                    return 2;
//                case DEATH:
//                    return 10;
//                case DEATH_NM:
//                    return 10;
//                case FALL:
//                    return 3;
//                case HIT:
//                    return 1;
//                case IDLE:
//                    return 10;
//                case JUMP:
//                    return 3;
//                case JUMP_FALL:
//                    return 2;
//                case ROLL:
//                    return 12;
//                case RUN:
//                    return 10;
//                case SLIDE:
//                    return 2;
//                case SLIDE_ALL:
//                    return 4;
//                case SLIDE_TRANSITION_END:
//                    return 1;
//                case SLIDE_TRANSITION_START:
//                    return 1;
//                case TURN_AROUND:
//                    return 3;
//                case WALL_CLIMB:
//                    return 7;
//                case WALL_CLIMB_NM:
//                    return 7;
//                case WALL_HANG:
//                    return 1;
//                case WALL_SLIDE:
//                    return 3;
//                default:
//                    return 1;
//            }
//        }
    }
}
