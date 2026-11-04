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
 * Score entity that handles scoring rules and updates.
 */
public class Score {
  private int value;

  /**
   * Default constructor for Score class.
   * Initializes score to zero.
   */
  public Score() {
    this.value = 0;
  }

  /**
   * Update the score based on the snake's current length.
   *
   * @param snakeLength the current length of the snake
   */
  public void update(int snakeLength) {
    // In a simple implementation, score could be based on snake length
    // This method can be extended for more complex scoring rules
    this.value = snakeLength;
  }

  /**
   * Increase the score by one point.
   */
  public void increase() {
    this.value++;
  }

  /**
   * Reset the score to zero.
   */
  public void reset() {
    this.value = 0;
  }

  /**
   * Get the current score value.
   *
   * @return current score
   */
  public int getValue() {
    return value;
  }
}