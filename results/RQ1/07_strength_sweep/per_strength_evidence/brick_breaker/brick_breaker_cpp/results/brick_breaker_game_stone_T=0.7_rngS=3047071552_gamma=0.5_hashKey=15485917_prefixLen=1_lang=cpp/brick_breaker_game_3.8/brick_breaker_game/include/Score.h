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

#include <string>

/**
 * @brief Handles score tracking in the Pong game.
 *        Implements the rules for updating and retrieving the player's score.
 */
class Score {
 public:
  /**
   * @brief Construct a new Score object with default score of 0.
   */
  Score();

  /**
   * @brief Update the score by adding points.
   * @param points Points to add to the current score
   * @return std::string indicating update result
   */
  std::string update(int points);

  /**
   * @brief Get the current score.
   * @return int Current score
   */
  int get_points() const;

 private:
  int points_;  ///< Current score points
};

#endif  // INCLUDE_SCORE_H_