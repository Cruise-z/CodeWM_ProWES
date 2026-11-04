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
 * @brief Manages the player's score in the Pong game
 * 
 * This class tracks and updates the player's score based on game events
 * such as brick destruction.
 */
class Score {
 public:
  /**
   * @brief Construct a new Score object with default score of 0
   * 
   * Initializes the score to zero points.
   */
  Score();

  /**
   * @brief Update the score by adding points
   * 
   * Increases the current score by the specified number of points.
   * 
   * @param points The number of points to add to the score
   */
  void update(int points);

  /**
   * @brief Get the current score
   * 
   * @return int The current score value
   */
  int get_points() const;

 private:
  int points_;  ///< Current score value
};

#endif  // INCLUDE_SCORE_H_