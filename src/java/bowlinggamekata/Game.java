package bowlinggamekata;

public class Game {
  private int[] rolls = new int[21];
  private int currentRoll = 0;

  public void roll(int pins) {
    rolls[currentRoll++] = pins;
  }

  public int score() {
    int score = 0;
    int i = 0;
    for (int frame = 0; frame < 10; frame++) {
      if (rolls[i] == 10) {
        score += rolls[i];
        score += rolls[i + 1];
        score += rolls[i + 2];
        i += 1;
      } else if (rolls[i] + rolls[i + 1] == 10) {
        score += rolls[i];
        score += rolls[i + 1];
        score += rolls[i + 2];
        i += 2;
      } else {
        score += rolls[i];
        score += rolls[i + 1];
        i += 2;
      }

    }
    return score;
  }
}