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

  /**
   * Default constructor initializes the score to zero.
   */
  public ScoreBoard() {
    this.score = 0;
  }

  /**
   * Updates the score based on game events.
   * In this simplified implementation, score increases when a tank is hit.
   */
  public void updateScore() {
    // This method could be enhanced to handle different scoring rules
    // For now, we'll just increment the score when a tank is hit
    // This is a placeholder for more complex scoring logic
  }

  /**
   * Gets the current score.
   *
   * @return The current score
   */
  public int getScore() {
    return this.score;
  }

  /**
   * Sets the score to a specific value.
   *
   * @param score The new score value
   */
  public void setScore(int score) {
    this.score = score;
  }

  /**
   * Increases the score by a given amount.
   *
   * @param points The points to add to the score
   */
  public void addPoints(int points) {
    this.score += points;
  }
}