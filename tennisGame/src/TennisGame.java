public class TennisGame {

    public static final String PLAYER_1 = "player1";
    public static final int LOVE = 0;
    public static final int FIFTEEN = 1;
    public static final int THIRTY = 2;
    private static final int FORTY = 3;
    private int player1Score;
    private int player2Score;

    public TennisGame() {
        player1Score = 0;
        player2Score = 0;
    }

    public void wonPoint(String player) {
        if (player.equals(PLAYER_1))
            player1Score++;
        else
            player2Score++;
    }

    public String getScore() {
        return getEqualScore();
    }

    private String getEqualScore() {
        String s;
        if (player1Score == player2Score) {
            s = switch (player1Score) {
                case LOVE -> "Love-All";
                case FIFTEEN -> "Fifteen-All";
                case FORTY -> "Forty-All";
                case THIRTY -> "Thirty-All";
                default -> "Deuce";
            };
        } else {
            boolean isEndGame = player1Score >= 4 || player2Score >= 4;
            if (isEndGame) {
                int minusResult = player1Score - player2Score;
                if (minusResult == 1)
                    s = "Advantage player1";
                else if (minusResult == -1)
                    s = "Advantage player2";
                else if (minusResult >= 2)
                    s = "Win for player1";
                else
                    s = "Win for player2";
            } else {
                s = "";
                for (int i = 1; i < 3; i++) {
                    if (i == 1)
                        s += score(player1Score);
                    else
                        s += score(player2Score);
                    if (i < 2)
                        s += "-";
                }
            }
        }
        return s;
    }

    private String score(int score) {
        return switch (score) {
            case 0 -> "Love";
            case 1 -> "Fifteen";
            case 2 -> "Thirty";
            case 3 -> "Forty";
            default -> "";
        };
    }
}
