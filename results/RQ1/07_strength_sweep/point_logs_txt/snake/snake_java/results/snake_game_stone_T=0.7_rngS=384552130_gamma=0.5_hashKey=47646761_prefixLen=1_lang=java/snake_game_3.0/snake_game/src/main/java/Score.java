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
 * Score represents the scoring system in the game.
 * It handles updating and tracking the player's score.
 */
public class Score {
  private int score;

  /**
   * Constructor for Score class.
   * Initializes the score to zero.
   */
  public Score() {
    this.score = 0;
  }

  /**
   * Updates the score when the snake eats food.
   * Increments the score by 10 points.
   */
  public void update() {
    this.score += 10;
  }

  /**
   * Resets the score to zero.
   */
  public void reset() {
    this.score = 0;
  }

  /**
   * Gets the current score.
   *
   * @return The current score
   */
  public int getScore() {
    return this.score;
  }
}