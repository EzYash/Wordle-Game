import java.util.*;

class WordleGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        String[] words = {
        "APPLE","GRAPE","MANGO","BERRY","PEACH","LEMON","OLIVE","GUAVA","CHILI","LYCHE",
        "BANJO","BRICK","CANDY","DANCE","EAGER","FAITH","GIANT","HAPPY","IDEAL","JELLY",
        "KNOCK","LIGHT","MAGIC","NURSE","OCEAN","PAINT","QUIET","RIVER","SMILE","TABLE",
        "UNION","VOICE","WATER","YEAST","ZEBRA","ABOVE","ACORN","ALERT","ANGEL","ARROW",
        "BEACH","BLEND","BRAIN","BREAD","BROWN","CHAIN","CHAIR","CLOUD","COVER","CRISP",
        "DEPTH","DOUBT","DREAM","DRINK","EARTH","ENJOY","ENTRY","FIELD","FLAME","FLOOD",
        "FRESH","FRUIT","GHOST","GLASS","GLOVE","GRASS","GREEN","GROUP","HEART","HONEY",
        "HOUSE","HUMAN","JUICE","KNIFE","LAUGH","LEARN","LEVEL","MATCH","METAL","MONEY",
        "MOUSE","MUSIC","NIGHT","NOISE","NOVEL","ORDER","PAPER","PARTY","PHONE","PLANE",
        "PLANT","POWER","PRIDE","QUEEN","RADIO","RAISE","REACH","RIGHT","ROUND","ROYAL",
        "SCALE","SHAPE","SHARE","SHIFT","SHINE","SHOCK","SHORT","SIGHT","SKILL","SLEEP",
        "SOUND","SPACE","SPEED","SPORT","STONE","STORM","STYLE","SUGAR","SWEET","THING",
        "THINK","THREE","TIMES","TRAIN","TRUST","TRUTH","UNDER","VALUE","VISIT","WHEEL",
        "WHITE","WORLD","WRITE","YOUNG","ABOUT","ACTOR","ADULT","AGENT","ANGER","APART",
        "AWARE","BADGE","BASIC","BATCH","BEGIN","BLACK","BOARD","BOOST","BOUND","BRAVE",
        "BREAD","BUILD","BUYER","CARRY","CATCH","CAUSE","CHECK","CHESS","CIVIL","CLASS",
        "CLEAN","CLEAR","CLICK","COACH","COAST","COMBO","CRASH","CREAM","CROSS","CROWD",
        "DAILY","DELAY","DEVIL","DIRTY","DOZEN","DRAMA","DRESS","DRIVE","EMPTY","ERROR",
        "EVENT","EXACT","EXIST","EXTRA","FAINT","FALSE","FAULT","FIBER","FINAL","FIXED",
        "FOCUS","FORCE","FRAME","FUNNY","GAMER","GRADE","GRANT","GREET","GUARD","GUIDE",
        "HABIT","HARDY","HEAVY","HUMOR","IMAGE","IMPLY","INDEX","INNER","INPUT","ISSUE",
        "JOINT","JUDGE","KNOWN","LABEL","LARGE","LASER","LATER","LEAST","LOCAL","LOGIC",
        "LOOSE","LUCKY","MAJOR","MAKER","MAPLE","MEDIA","MINOR","MODEL","MOTOR","MOUNT",
        "MOVIE","NAKED","NERVE","NEVER","NOBLE","NORTH","OFFER","OPERA","ORBIT","ORGAN",
        "OTHER","OUGHT","OWNER","PANEL","PAUSE","PHASE","PIECE","PILOT","PITCH","PRIME",
        "PRINT","PROOF","PROUD","QUICK","RANGE","RAPID","RATIO","READY","REFER","RELAX",
        "REPLY","RISKY","ROUGH","ROUTE","RURAL","SAFER","SAUCE","SCENE","SCOPE","SENSE",
        "SERVE","SEVEN","SHADE","SHARP","SHEEP","SHEET","SHELF","SHIFT","SHOOT","SILLY",
        "SINCE","SIXTH","SMALL","SMART","SOLID","SORRY","SPEND","SPITE","SPLIT","SPOKE",
        "STACK","STAFF","STAGE","STAND","STEEL","STICK","STILL","STOCK","STRIP","STUCK",
        "SUDDEN","SUPER","TAKEN","TASTE","TEACH","THANK","THEIR","THEME","THICK","THROW",
        "TIGHT","TIMER","TITLE","TODAY","TOPIC","TOTAL","TOUCH","TOUGH","TRACE","TRADE",
        "TREAT","TREND","TRIAL","TRUCK","TRULY","TWICE","UNCLE","UNLIK","UNTIL","UPPER",
        "URBAN","USAGE","USUAL","VALID","VIDEO","VIRUS","VITAL","WASTE","WATCH","WEIRD",
        "WOMAN","WORRY","WORTH","WRONG","YIELD","YOURS","ZONED"
        };

        System.out.println("🎮 Welcome to Wordle!");

        while (true) {
            String secret = words[r.nextInt(words.length)];
            System.out.println("\nGuess the 5-letter word. You have 6 tries.");

            boolean guessed = false;

            for (int attempt = 1; attempt <= 6; attempt++) {
                System.out.print("\nAttempt " + attempt + ": ");
                String guess = sc.next().toUpperCase();

                // ✅ Change 1: Input validation
                if (guess.length() != 5) {
                    System.out.println("❌ Enter exactly 5 letters!");
                    attempt--;
                    continue;
                }

                // Emoji feedback
                for (int i = 0; i < 5; i++) {
                    if (guess.charAt(i) == secret.charAt(i)) {
                        System.out.print("🟩 ");
                    } else if (secret.contains("" + guess.charAt(i))) {
                        System.out.print("🟨 ");
                    } else {
                        System.out.print("⬜ ");
                    }
                }

                if (guess.equals(secret)) {
                    System.out.println("\n🎉 You guessed the word!");
                    guessed = true;
                    break;
                }
            }

            if (!guessed) {
                System.out.println("\n😢 Game Over! The word was: " + secret);
            }

            // ✅ Change 3: Play again option
            System.out.print("\nPlay again? (yes/no): ");
            String again = sc.next();
            if (!again.equalsIgnoreCase("yes")) {
                System.out.println("👋 Thanks for playing!");
                break;
            }
        }

        sc.close();
    }
}
