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
 * @brief Score tracking system
 * 
 * This class manages the player's score, providing functionality
 * to update and retrieve the current score.
 */
class Score {
 public:
  /**
   * @brief Construct a new Score object
   */
  Score();

  /**
   * @brief Destroy the Score object
   */
  ~Score();

  /**
   * @brief Update the score
   * 
   * This method adds points to the current score.
   * 
   * @param points Number of points to add
   */
  void update(int points);

  /**
   * @brief Get the current score
   * 
   * @return int Current score value
   */
  int getPoints() const;

 private:
  // Current score value
  int points_;
};

#endif  // INCLUDE_SCORE_H_