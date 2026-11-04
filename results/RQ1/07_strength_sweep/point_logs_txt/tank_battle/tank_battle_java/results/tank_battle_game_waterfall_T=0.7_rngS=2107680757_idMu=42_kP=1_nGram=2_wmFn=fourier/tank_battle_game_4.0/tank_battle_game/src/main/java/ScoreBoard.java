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
   * In a real implementation, this might be called when bullets hit enemies or other events occur.
   */
  public void updateScore() {
    // This is a placeholder implementation
    // In a real game, this method would contain logic to update score
    // based on game events like destroying enemies, etc.
    // For now, we simply increment the score for demonstration purposes
    this.score++;
  }

  /**
   * Gets the current score.
   *
   * @return current score
   */
  public int getScore() {
    return score;
  }

  /**
   * Resets the score to zero.
   */
  public void resetScore() {
    this.score = DEFAULT_SCORE;
  }
}