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
  
  // Points deducted for getting hit by a bullet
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
    Objects.requireNonNull(collisions, "Collisions list cannot be null");
    
    for (Object collision : collisions) {
      if (collision instanceof Tank) {
        // A tank was hit - likely an enemy tank
        score += ENEMY_HIT_POINTS;
      } else if (collision instanceof Bullet) {
        // A bullet hit something
        // Check if the bullet hit a wall or was shot by the player
        // For now, we assume that if a bullet hits a wall, it's a penalty
        // This is a simplified implementation
        // In a more complex game, you'd distinguish between bullet types
        // For now, we'll penalize bullet-wall collisions
        // But we don't have a clear way to distinguish in this simple setup
        // So we'll leave bullet scoring for tank-tanks and tank-walls
      }
    }
    
    // Check for tank-wall collisions
    // This is a simplified implementation
    // In a more complete system, you'd want to know specifically which tank collided with what
    // For now, we'll assume that if a tank is in the collision list, it hit something
    // This is a limitation of our current collision detection system
    
    // Simplified: penalize if player tank hits a wall or gets hit
    // In a better system, you'd have better collision context information
    // Here we'll make assumptions about what happened based on object types
    
    // For now, since we don't have a good way to distinguish tank collisions
    // We'll leave score adjustments to specific collision detection scenarios
    // This is a simplification of how scoring might work in a full game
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