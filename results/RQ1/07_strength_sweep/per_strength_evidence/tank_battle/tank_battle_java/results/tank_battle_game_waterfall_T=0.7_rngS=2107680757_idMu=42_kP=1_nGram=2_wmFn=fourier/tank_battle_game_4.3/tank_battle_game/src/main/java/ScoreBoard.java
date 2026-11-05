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
 * ScoreBoard class keeps track of the game score.
 */
public class ScoreBoard {
  private int score;
  private static final int DEFAULT_SCORE = 0;

  /**
   * Default constructor initializes the score to zero.
   */
  public ScoreBoard() {
    this.score = DEFAULT_SCORE;
  }

  /**
   * Updates the score based on game events.
   * For now, this method just increments the score by 10.
   * In a more complex implementation, this could take parameters
   * to determine how much to increment based on different game events.
   */
  public void updateScore() {
    this.score += 10;
  }

  /**
   * Gets the current score.
   *
   * @return the current score
   */
  public int getScore() {
    return this.score;
  }

  /**
   * Resets the score to zero.
   */
  public void resetScore() {
    this.score = DEFAULT_SCORE;
  }
}