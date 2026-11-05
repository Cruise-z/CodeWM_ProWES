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

import java.util.List;
import java.util.ArrayList;

/**
 * ScoreBoard keeps track of the game score and updates it based on collisions.
 */
public class ScoreBoard {
  // Current score of the game
  private int score;
  
  // Points awarded for different types of collisions
  private static final int POINTS_FOR_ENEMY_HIT = 10;
  private static final int POINTS_FOR_BULLET_OUT_OF_BOUNDS = 5;

  /**
   * Constructor initializes the score board with a default score of zero.
   */
  public ScoreBoard() {
    this.score = 0;
  }

  /**
   * Updates the score based on collision events.
   *
   * @param collisions list of collision events
   */
  public void updateScore(List<Object> collisions) {
    // Process each collision event to update the score
    for (Object collision : collisions) {
      if (collision instanceof Tank) {
        // A tank was hit, award points
        score += POINTS_FOR_ENEMY_HIT;
      } else if (collision instanceof Bullet) {
        // A bullet went out of bounds, award points
        score += POINTS_FOR_BULLET_OUT_OF_BOUNDS;
      }
    }
  }

  /**
   * Gets the current score.
   *
   * @return current score
   */
  public int getScore() {
    return score;
  }
}