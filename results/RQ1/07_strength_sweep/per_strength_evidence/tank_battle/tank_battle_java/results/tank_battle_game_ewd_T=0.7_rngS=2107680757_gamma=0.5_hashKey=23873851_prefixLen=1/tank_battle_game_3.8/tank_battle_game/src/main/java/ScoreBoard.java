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
 * ScoreBoard keeps track of the game score and updates it based on collisions.
 */
public class ScoreBoard {
  // Current score of the game
  private int score;

  /**
   * Constructor initializes the score to zero.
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
    // For each collision, increase the score
    for (Object collision : collisions) {
      if (collision instanceof CollisionDetector.CollisionEvent) {
        CollisionDetector.CollisionEvent event = (CollisionDetector.CollisionEvent) collision;
        
        // Check if the collision involves a bullet and a tank (enemy)
        Object obj1 = event.getObject1();
        Object obj2 = event.getObject2();
        
        // If a bullet hits an enemy tank, increase score
        if (obj1 instanceof Bullet && obj2 instanceof Tank) {
          this.score += 10;
        } else if (obj1 instanceof Tank && obj2 instanceof Bullet) {
          this.score += 10;
        }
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