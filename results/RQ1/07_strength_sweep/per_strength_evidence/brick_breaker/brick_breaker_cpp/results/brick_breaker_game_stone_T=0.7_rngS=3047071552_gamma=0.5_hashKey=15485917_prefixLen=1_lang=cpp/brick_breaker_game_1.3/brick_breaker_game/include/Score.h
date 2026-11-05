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
 * @brief Score class manages the player's score in the game.
 * 
 * This class encapsulates the score tracking functionality for the Pong game,
 * allowing points to be added and retrieved.
 */
class Score {
 public:
  /**
   * @brief Constructs a new Score instance with initial score of zero.
   * 
   * Initializes the score to zero points.
   */
  Score();

  /**
   * @brief Updates the score by adding points.
   * 
   * Adds the specified number of points to the current score.
   * 
   * @param points The number of points to add to the score.
   * @return std::string A status message indicating the result of the update operation.
   */
  std::string update(int points);

  /**
   * @brief Gets the current score.
   * 
   * @return int The current score.
   */
  int getPoints() const;

 private:
  // Current score
  int points_;  ///< Total points accumulated by the player
};

#endif  // INCLUDE_SCORE_H_