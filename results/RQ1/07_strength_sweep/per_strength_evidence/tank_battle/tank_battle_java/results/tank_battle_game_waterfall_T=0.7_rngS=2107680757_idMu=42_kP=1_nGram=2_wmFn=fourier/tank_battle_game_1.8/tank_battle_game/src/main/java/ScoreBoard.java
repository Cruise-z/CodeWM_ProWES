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
   * This is a simplified implementation that increases score when enemies are hit.
   */
  public void updateScore() {
    // In a more complex game, this method would contain logic to update score
    // based on various events like destroying enemies, collecting power-ups, etc.
    // For now, we'll just increment the score for demonstration purposes.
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
}