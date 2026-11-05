/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

/**
 * ScoreBoard keeps track of the game score.
 */
public class ScoreBoard {
  // Current score of the game
  private int score;

  /**
   * Constructor initializes the score to zero.
   */
  public ScoreBoard() {
    this.score = 0;
  }

  /**
   * Updates the score by adding the specified amount.
   *
   * @param points the points to add (can be negative)
   */
  public void updateScore(int points) {
    this.score += points;
  }

  /**
   * Gets the current score.
   *
   * @return current score
   */
  public int getScore() {
    return score;
  }
}