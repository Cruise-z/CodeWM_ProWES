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

    // For each collision, increase the score
    for (Object collision : collisions) {
      if (collision instanceof Tank) {
        // A tank was hit, increase score
        score += 10;
      } else if (collision instanceof Bullet) {
        // A bullet was removed due to collision, increase score
        score += 5;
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