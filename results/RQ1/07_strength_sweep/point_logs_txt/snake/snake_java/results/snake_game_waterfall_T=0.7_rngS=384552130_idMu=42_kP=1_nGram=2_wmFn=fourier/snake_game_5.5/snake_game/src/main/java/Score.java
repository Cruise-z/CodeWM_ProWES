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

import java.awt.*;

/**
 * Score represents the scoring system in the game.
 * It handles updating and displaying the current score.
 */
public class Score {
  private static final int UNIT_SIZE = 25;
  private static final int BOARD_WIDTH = 600;
  private static final int BOARD_HEIGHT = 600;
  private int value;

  /**
   * Initializes the score to zero.
   */
  public Score() {
    this.value = 0;
  }

  /**
   * Increases the score by one point.
   */
  public void increase() {
    this.value++;
  }

  /**
   * Gets the current score value.
   *
   * @return the current score
   */
  public int getValue() {
    return this.value;
  }

  /**
   * Draws the current score on the game panel.
   *
   * @param g the graphics context to draw on
   */
  public void draw(Graphics g) {
    g.setColor(Color.WHITE);
    g.setFont(new Font("Arial", Font.BOLD, 20));
    g.drawString("Score: " + value, 10, 30);
  }
}