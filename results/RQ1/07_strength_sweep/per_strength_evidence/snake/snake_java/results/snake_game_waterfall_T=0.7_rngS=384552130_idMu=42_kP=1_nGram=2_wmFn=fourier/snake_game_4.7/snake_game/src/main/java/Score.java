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
 * It handles updating and displaying the player's score.
 */
public class Score {
  private static final int UNIT_SIZE = 25;
  private int points;

  /**
   * Initializes a new score with zero points.
   */
  public Score() {
    this.points = 0;
  }

  /**
   * Increases the score by one point.
   */
  public void increase() {
    points++;
  }

  /**
   * Gets the current score.
   *
   * @return the current score
   */
  public int getPoints() {
    return points;
  }

  /**
   * Draws the current score on the game panel.
   *
   * @param g Graphics object used for drawing
   */
  public void draw(Graphics g) {
    g.setColor(Color.WHITE);
    g.setFont(new Font("Arial", Font.BOLD, 20));
    g.drawString("Score: " + points, 10, 30);
  }
}