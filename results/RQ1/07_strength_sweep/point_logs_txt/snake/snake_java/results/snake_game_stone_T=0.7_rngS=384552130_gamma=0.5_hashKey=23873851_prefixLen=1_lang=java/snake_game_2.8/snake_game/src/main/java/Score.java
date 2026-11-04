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
 * Score represents the scoring system for the Snake game.
 */
public class Score {
  private int score;
  private static final int INITIAL_SCORE = 0;

  /**
   * Constructor initializes the score to zero.
   */
  public Score() {
    this.score = INITIAL_SCORE;
  }

  /**
   * Updates the score when the snake eats food.
   */
  public void update() {
    this.score++;
  }

  /**
   * Resets the score to zero.
   */
  public void reset() {
    this.score = INITIAL_SCORE;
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