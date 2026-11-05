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
   * For now, this method just prints a message indicating the score update.
   * In a more complex implementation, this could update the score based on
   * collisions or other game events.
   */
  public void updateScore() {
    // This is a placeholder implementation
    // In a real implementation, this method would contain logic
    // to update the score based on game events
    System.out.println("Score updated to: " + this.score);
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
   * Sets the score to a new value.
   *
   * @param score the new score value
   */
  public void setScore(int score) {
    this.score = score;
  }
}