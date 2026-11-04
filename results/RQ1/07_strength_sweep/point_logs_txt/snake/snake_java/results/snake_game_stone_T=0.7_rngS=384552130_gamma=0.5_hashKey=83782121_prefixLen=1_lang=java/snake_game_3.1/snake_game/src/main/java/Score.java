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
 * Score represents the scoring system in the snake game.
 * It handles score updates and tracking.
 */
public class Score {
  private int points;

  /**
   * Constructor initializes the score to zero.
   */
  public Score() {
    this.points = 0;
  }

  /**
   * Updates the score when the snake eats food.
   */
  public void update() {
    points++;
  }

  /**
   * Gets the current score.
   *
   * @return The current score
   */
  public int getPoints() {
    return points;
  }

  /**
   * Resets the score to zero.
   */
  public void reset() {
    points = 0;
  }
}