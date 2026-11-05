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
import java.util.Objects;

/**
 * ScoreBoard keeps track of the game score and updates it based on collisions.
 */
public class ScoreBoard {
  // Current score of the game
  private int score;
  
  // Points awarded for hitting an enemy tank
  private static final int ENEMY_HIT_POINTS = 100;
  
  // Points deducted for hitting a wall
  private static final int WALL_HIT_PENALTY = 10;
  
  // Points deducted for being hit by a bullet
  private static final int PLAYER_HIT_PENALTY = 50;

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
    if (collisions == null) {
      return;
    }
    
    for (Object collision : collisions) {
      if (collision instanceof Bullet) {
        // A bullet has collided, award points for hitting an enemy
        // This is a simplified implementation assuming all bullets that collide
        // with tanks are from the player
        score += ENEMY_HIT_POINTS;
      } else if (collision instanceof Tank) {
        // A tank has collided with something (likely a wall or another tank)
        // For now, assume it's a wall collision and penalize
        score -= WALL_HIT_PENALTY;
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

  /**
   * Resets the score to zero.
   */
  public void resetScore() {
    this.score = 0;
  }
}