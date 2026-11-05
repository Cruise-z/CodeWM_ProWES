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
 * @brief Score management class for tracking player points
 * 
 * This class encapsulates the scoring system for the game. It maintains
 * the current score and provides methods to update and retrieve it.
 */
class Score {
 public:
  /**
   * @brief Construct a new Score object with initial score of 0
   */
  Score();

  /**
   * @brief Destroy the Score object
   */
  ~Score();

  /**
   * @brief Update the score by adding points
   * 
   * This method adds the specified number of points to the current score.
   * 
   * @param points Number of points to add
   * @return std::string Status message indicating update result
   */
  std::string update(int points);

  /**
   * @brief Get the current score
   * 
   * @return int Current score value
   */
  int get_points() const;

 private:
  // Current score
  int points_;  ///< Total accumulated points
};

#endif  // INCLUDE_SCORE_H_