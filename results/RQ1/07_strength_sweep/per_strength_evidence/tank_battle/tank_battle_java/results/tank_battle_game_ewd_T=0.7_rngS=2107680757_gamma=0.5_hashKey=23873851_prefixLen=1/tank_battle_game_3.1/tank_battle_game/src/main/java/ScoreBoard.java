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

/**
 * ScoreBoard keeps track of the game score and updates it based on collision events.
 */
public class ScoreBoard {
  // Current score of the game
  private int score;
  
  // Points awarded for different types of collisions
  private static final int POINTS_FOR_ENEMY_DESTROYED = 100;
  private static final int POINTS_FOR_PLAYER_DESTROYED = 50;
  private static final int POINTS_FOR_BOUNDARY_COLLISION = 10;

  /**
   * Constructor initializes the score board with a starting score of zero.
   */
  public ScoreBoard() {
    this.score = 0;
  }

  /**
   * Updates the score based on collision events.
   *
   * @param collisions list of collision events that occurred in the game
   */
  public void updateScore(List<Object> collisions) {
    for (Object collision : collisions) {
      if (collision instanceof CollisionDetector.BulletTankCollisionEvent) {
        // A bullet hit a tank, award points for destroying the enemy
        score += POINTS_FOR_ENEMY_DESTROYED;
      } else if (collision instanceof CollisionDetector.BoundaryCollisionEvent) {
        // A game entity hit the boundary, award points
        score += POINTS_FOR_BOUNDARY_COLLISION;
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