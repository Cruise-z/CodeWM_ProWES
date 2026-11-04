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

#ifndef INCLUDE_SCORE_H_
#define INCLUDE_SCORE_H_

/**
 * @brief Handles score tracking and updating in the game.
 * 
 * This class provides functionality to manage the player's score,
 * including initializing the score and updating it when bricks are destroyed.
 */
class Score {
 public:
  /**
   * @brief Construct a new Score object with initial score of zero.
   */
  Score();

  /**
   * @brief Update the score by adding points.
   * 
   * @param points The number of points to add to the current score.
   */
  void update(int points);

  /**
   * @brief Get the current score.
   * 
   * @return int The current score.
   */
  int getScore() const;

 private:
  int score_;  ///< Current score of the player.
};

#endif  // INCLUDE_SCORE_H_